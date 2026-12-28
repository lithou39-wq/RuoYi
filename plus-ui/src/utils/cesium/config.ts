/**
 * Cesium 运行时配置模块
 * 功能：
 * 1. 自动读取 Vite 环境变量 (VITE_APP_*)
 * 2. 动态构建天地图图层地址 (支持协议自适应)
 * 3. 封装标准 WMTS/WMS 图层生成器
 */
import * as Cesium from 'cesium';

// ======================= 内部常量 =======================
const DEFAULT_TIANDITU_TOKEN = '4a00a1dc5387b8ed8adba3374bd87e5e';
const DEFAULT_TIANDITU_SUBDOMAINS = ['0', '1', '2', '3', '4', '5', '6', '7'];
const DEFAULT_TIANDITU_TEMPLATE = 't{s}.tianditu.gov.cn/DataServer?T=img_w&x={x}&y={y}&l={z}';
const DEFAULT_CENTER_HEIGHT = 8000;

// ======================= 接口定义 =======================

/** GWC (GeoWebCache) 切片服务配置 */
export interface GwcLayerConfig {
  serviceUrl: string;   // 服务基础 URL
  layer: string;        // 图层全量名 (workspace:name)
  workspace: string;    // 工作空间名
  layerName: string;    // 图层名
}

/** 标准 WMS 服务配置 */
export interface WmsLayerConfig {
  serviceUrl: string;   // 服务基础 URL
  layerName: string;    // 需要加载的图层名
}

/** Cesium 全局运行时状态接口 */
export interface CesiumRuntimeConfig {
  tiandituToken: string;      // 天地图浏览密钥
  tiandituShow: boolean;      // 是否加载天地图影像
  tiandituUrlTemplate: string; // 天地图底图模版地址
  tiandituSubdomains: string[];// 天地图负载均衡子域
  mapCenter: [number, number] | null; // 重置视角的经纬度中心点
  mapZoom: number;            // 初始缩放高度 (单位:米)
  gwcLayers: GwcLayerConfig[];// 私有 WMTS 图层列表
  wmsLayers: WmsLayerConfig[];// 私有 WMS 图层列表
  obliqueTilesUrl: string;    // 倾斜摄影 (3D Tiles) 数据源地址
  opengisBasePath: string;    // 内部 GIS 接口根路径
}

// ======================= 辅助工具函数 =======================

/** 解析逗号分隔的环境变量字符串为数组 */
function parseList(value: string | undefined): string[] {
  return String(value || '')
    .split(',')
    .map((item) => item.trim())
    .filter(Boolean);
}

/** 解析 "经度,纬度" 格式的环境变量为数字对 */
function parseCenter(centerValue: string | undefined): [number, number] | null {
  const parts = parseList(centerValue).map((item) => Number.parseFloat(item));
  if (parts.length !== 2 || parts.some((item) => !Number.isFinite(item))) {
    return null;
  }
  return parts as [number, number];
}

/** 解析 GWC 格式配置 (例如: http://url?workspace:layer) */
function parseGwcLayer(rawValue: string): GwcLayerConfig | null {
  const [serviceUrl = '', layerInfo = ''] = rawValue.split('?');
  if (!serviceUrl || !layerInfo) return null;
  const [workspace, layerName] = layerInfo.split(':');
  if (!workspace || !layerName) return null;
  return { serviceUrl, layer: `${workspace}:${layerName}`, workspace, layerName };
}

/** 解析 WMS 格式配置 (例如: http://url?layer) */
function parseWmsLayer(rawValue: string): WmsLayerConfig | null {
  const [serviceUrl = '', layerName = ''] = rawValue.split('?');
  if (!serviceUrl || !layerName) return null;
  return { serviceUrl, layerName };
}

// ======================= 网络协议处理 =======================

/** 标准化网络协议，确保 http/https 匹配 */
function normalizeProtocol(protocol: string): string {
  return protocol === 'http:' ? 'http:' : 'https:';
}

/** 确保 URL 带有正确的协议头 */
function ensureProtocol(url: string, protocol: string): string {
  if (!url) return '';
  if (/^https?:\/\//i.test(url)) return url;
  return `${protocol}//${url.replace(/^\/+/, '')}`;
}

/**
 * 解析天地图配置地址
 * 功能：将环境变量中可能存在的缩写或代理地址转换为 Cesium 可用的 UrlTemplate
 */
export function resolveTiandituImageryConfig(
  configuredAddress = '',
  pageProtocol = ''
): { urlTemplate: string; subdomains: string[] } {
  const protocol = normalizeProtocol(pageProtocol);
  const rawAddress = String(configuredAddress || '').trim().replace(/\/+$/, '');

  // 若未配置，走默认官方地址
  if (!rawAddress) {
    return {
      urlTemplate: `${protocol}//${DEFAULT_TIANDITU_TEMPLATE}`,
      subdomains: DEFAULT_TIANDITU_SUBDOMAINS,
    };
  }

  const normalizedAddress = ensureProtocol(rawAddress, protocol);
  // 如果已经是完整的数据源地址格式，直接返回
  if (/[?&](x|X)=\{x\}/.test(normalizedAddress) || normalizedAddress.includes('DataServer')) {
    return {
      urlTemplate: normalizedAddress,
      subdomains: normalizedAddress.includes('{s}') ? DEFAULT_TIANDITU_SUBDOMAINS : [],
    };
  }

  // 否则补全代理前缀
  const normalizedBase = normalizedAddress.replace(/\/+$/, '');
  return {
    urlTemplate: `${normalizedBase}/DataServer?T=img_w&x={x}&y={y}&l={z}`,
    subdomains: normalizedBase.includes('{s}') ? DEFAULT_TIANDITU_SUBDOMAINS : [],
  };
}

// ======================= 核心导出：获取全局配置 =======================

/**
 * 获取 Cesium 运行时配置
 * 逻辑：读取 Vite 环境变量，若不存在则回退至默认值。
 */
export function getCesiumRuntimeConfig(): CesiumRuntimeConfig {
  const pageProtocol = window.location?.protocol || '';
  
  // 代理地址解析
  const tiandituConfig = resolveTiandituImageryConfig(
    import.meta.env.VITE_APP_GIS_TIANDITU_PROXY_ADDRESS as string,
    pageProtocol
  );

  return {
    // 直接访问具体的 import.meta.env 属性，绕过整个对象的注入，防止潜在的递归替换
    tiandituToken: (import.meta.env.VITE_APP_GIS_TOKEN_TIANDITU as string) || DEFAULT_TIANDITU_TOKEN,
    tiandituShow: import.meta.env.VITE_APP_GIS_TIANDITU_SHOW !== 'false',
    tiandituUrlTemplate: tiandituConfig.urlTemplate,
    tiandituSubdomains: tiandituConfig.subdomains,
    mapCenter: parseCenter(import.meta.env.VITE_APP_GIS_MAP_CENTER as string),
    mapZoom: Number.parseFloat(import.meta.env.VITE_APP_GIS_MAP_ZOOM as string || '') || DEFAULT_CENTER_HEIGHT,
    gwcLayers: parseList(import.meta.env.VITE_APP_GIS_GWC_WMTS as string).map(parseGwcLayer).filter(Boolean) as GwcLayerConfig[],
    wmsLayers: parseList(import.meta.env.VITE_APP_GIS_IMAGE_URLS as string).map(parseWmsLayer).filter(Boolean) as WmsLayerConfig[],
    obliqueTilesUrl: String(import.meta.env.VITE_APP_GIS_OBLIQUE_IMAGE_URL || '').trim(),
    opengisBasePath: String(import.meta.env.VITE_APP_API_OPENGIS_PATH || '').trim(),
  };
}

// ======================= 图层构建工具 =======================

/** 为 URL 自动追加天地图 Token 参数 */
function appendTiandituToken(urlTemplate: string, token: string): string {
  if (!urlTemplate || !token || /[?&]tk=/.test(urlTemplate)) return urlTemplate;
  const separator = urlTemplate.includes('?') ? '&' : '?';
  return `${urlTemplate}${separator}tk=${token}`;
}

/** 构建天地图影像图层提供者 */
export function buildTiandituProvider(config: CesiumRuntimeConfig): Cesium.UrlTemplateImageryProvider | null {
  if (!config.tiandituShow || !config.tiandituUrlTemplate) return null;
  return new Cesium.UrlTemplateImageryProvider({
    url: appendTiandituToken(config.tiandituUrlTemplate, config.tiandituToken),
    subdomains: config.tiandituSubdomains,
    maximumLevel: 14, // 限制天地图影像最大只加载到 14 级。15 级以上完全交给高德卫星底图，防止天地图数据空缺产生“此区域无卫星图”的灰色水印盖住底层高德高清卫星底图
    credit: '',
  });
}

/** 构建标准化 WMTS 图层提供者 (适配国测局/GWC 标准) */
export function buildWmtsProvider(layerConfig: GwcLayerConfig): Cesium.WebMapTileServiceImageryProvider {
  return new Cesium.WebMapTileServiceImageryProvider({
    url: layerConfig.serviceUrl,
    layer: layerConfig.layer,
    style: '',
    format: 'image/png',
    tileMatrixSetID: 'EPSG:4326',
    // 生成标准的 0-18 级矩阵标签
    tileMatrixLabels: Array.from({ length: 19 }, (_, index) => `EPSG:4326:${index}`),
    tilingScheme: new Cesium.GeographicTilingScheme(),
    maximumLevel: 18,
    credit: '',
  });
}

/** 构建标准 WMS 图层提供者 */
export function buildWmsProvider(layerConfig: WmsLayerConfig): Cesium.WebMapServiceImageryProvider {
  console.log(`[Cesium] 🚀 正在构建 WMS 图层提供者, 图层名: ${layerConfig.layerName}, URL: ${layerConfig.serviceUrl}`);
  
  // 智能坐标系匹配：绝大部分国内以 GeoServer 发布的局部高精地图影像服务，
  // 其 Web 端默认的最佳切片和展示方案都是 EPSG:3857 (Web 墨卡托投影)。
  // 如果采用默认的 EPSG:4326 (Geographic Tiling)，极易由于服务端不支持重投影或坐标转换变形而导致加载空白。
  // 我们默认将 tilingScheme 配置为 WebMercatorTilingScheme 以达到最佳的加载性能和兼容性。
  const useWebMercator = true; 

  return new Cesium.WebMapServiceImageryProvider({
    url: layerConfig.serviceUrl,
    layers: layerConfig.layerName,
    parameters: {
      service: 'WMS',
      version: '1.1.1',
      request: 'GetMap',
      transparent: 'true',
      format: 'image/png',
      styles: ''
    },
    tilingScheme: useWebMercator 
      ? new Cesium.WebMercatorTilingScheme() 
      : new Cesium.GeographicTilingScheme(),
    credit: '',
  });
}
