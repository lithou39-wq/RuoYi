/**
 * Cesium 运行引擎核心模块
 * 
 * 主要职责：
 * 1. 初始化 Viewer 实例并应用科技感皮肤。
 * 2. 建立分层数据源 (DataSource) 体系，实现业务数据的分类管控。
 * 3. 提供极简 WKT 解析工具，将地理字符串转为 Cesium 实体。
 * 4. 实现行政边界加载流程，为园区业务提供地理上下文。
 */
import * as Cesium from 'cesium';
import {
  getCesiumRuntimeConfig,
  buildTiandituProvider,
  buildWmtsProvider,
  buildWmsProvider,
  type CesiumRuntimeConfig,
} from './config';

// ======================= 类型定义 =======================

/** 组件运行时的全局状态快照 */
export interface CesiumRuntimeState {
  viewer: Cesium.Viewer;                    // 原生 Cesium 实例
  config: CesiumRuntimeConfig;              // 解析后的运行时配置
  labelLayer: Cesium.ImageryLayer | null;   // 路网标注图层 (可动态开关)
  
  // 分层数据源：通过独立的 DataSource 管理，可以实现一键清空某类数据且不互干扰
  boundaryDataSource: Cesium.CustomDataSource; // 行政/园区边界层
  drawDataSource: Cesium.CustomDataSource;     // 动态绘制/业务分区层
  markerDataSource: Cesium.CustomDataSource;   // 图标/人员点位层
  
  orgBoundaryEntities: Cesium.Entity[];        // 当前加载的园区边界实体缓存
}

// ======================= 工具方法 =======================

/** 从 CSS 字符串生成 Cesium 颜色对象并设置透明度 */
export function createColor(cssColor: string, alpha = 1): Cesium.Color {
  return Cesium.Color.fromCssColorString(cssColor).withAlpha(alpha);
}

/**
 * 极简 WKT 解析器 (核心实现)
 * 逻辑：通过正则匹配坐标对，将 POINT(x y) 或 POLYGON((...)) 转为数组
 * @returns number[][] (对于点) 或 number[][][] (对于面)
 */
export function parseWktToCoords(wkt: string): number[][] | number[][][] {
  if (!wkt || typeof wkt !== 'string') return [];
  try {
    const cleanWkt = wkt.trim().toUpperCase();
    console.log('[Cesium] Parsing WKT:', cleanWkt);
    
    // 处理点位格式
    if (cleanWkt.startsWith('POINT')) {
      const match = cleanWkt.match(/\(([^()]+)\)/);
      if (match) {
        const coords = match[1].trim().split(/\s+/).map(Number);
        console.log('[Cesium] Parsed Point:', coords);
        return [coords];
      }
    } 
    // 处理多边形格式 (POLYGON / MULTIPOLYGON)
    else if (cleanWkt.includes('POLYGON')) {
      const matches = cleanWkt.match(/\(([^()]+)\)/g);
      if (matches) {
        const result = matches.map(m => 
          m.replace(/[()]/g, '').split(',').map(pair => 
            pair.trim().split(/\s+/).map(Number)
          )
        );
        console.log('[Cesium] Parsed Polygon Rings:', result.length, 'rings');
        return result;
      }
    }
    // 处理线格式 (LINESTRING)
    else if (cleanWkt.includes('LINESTRING')) {
      const match = cleanWkt.match(/\(([^()]+)\)/);
      if (match) {
        const result = match[1].split(',').map(pair => 
          pair.trim().split(/\s+/).map(Number)
        );
        console.log('[Cesium] Parsed Line points:', result.length);
        return result;
      }
    }
  } catch (e) {
    console.error('[Cesium] WKT Parse Error:', e);
  }
  return [];
}

// ======================= 场景控制方法 =======================

/** 隐藏 Cesium 左下角的 Logo 与版权信息 */
function hideCredit(viewer: Cesium.Viewer) {
  const container = (viewer as any).cesiumWidget?.creditContainer as HTMLElement;
  if (container) container.style.display = 'none';
}

/** 应用场景皮肤：设置渐变背景色，隐藏默认的日月天体，提升大屏科技视觉 */
function applySkin(viewer: Cesium.Viewer) {
  // 设置地球未加载瓦片时的基础颜色（深蓝色）
  viewer.scene.globe.baseColor = createColor('#07111D', 1);
  // 设置画布背景颜色（纯深色，适配大屏透明样式）
  viewer.scene.backgroundColor = createColor('#040A12', 1);
  
  // 隐藏大气层、星空盒、月亮、太阳
  if (viewer.scene.skyAtmosphere) viewer.scene.skyAtmosphere.show = false;
  if (viewer.scene.skyBox) (viewer.scene.skyBox as any).show = false;
  if (viewer.scene.moon) viewer.scene.moon.show = false;
  if (viewer.scene.sun) viewer.scene.sun.show = false;

  // 强制关闭光照随时间变化，确保一直是白天模式
  viewer.scene.globe.enableLighting = false;
  // 设置一个固定光照方向（模拟白天），避免因为系统时间在晚上而导致场景变暗
  viewer.scene.light = new Cesium.DirectionalLight({
    direction: new Cesium.Cartesian3(0.35, -0.5, -0.9)
  });
}

// ======================= 初始化引擎 =======================

/**
 * 初始化 Cesium Viewer
 * 执行：读取配置 -> 创建实例 -> 分层初始化 -> 皮肤应用 -> 图层加载 -> 相机定位
 */
export function initCesiumViewer(
  container: HTMLElement,
  extraOptions: Cesium.Viewer.ConstructorOptions = {}
): CesiumRuntimeState {
  const config = getCesiumRuntimeConfig();

  // 1. 创建原生 Viewer 实例并禁用不必要的 Cesium 控件，默认支持全帧率运行以保大屏特效，挂机节能依靠组件层按需重绘参数实现
  const viewer = new Cesium.Viewer(container, {
    animation: false, baseLayerPicker: false, fullscreenButton: false,
    geocoder: false, homeButton: false, infoBox: false,
    sceneModePicker: false, selectionIndicator: false, timeline: false,
    navigationHelpButton: false, shouldAnimate: false,
    // @ts-ignore
    imageryProvider: false, baseLayer: false,
    ...extraOptions,
  });

  // 限制三维影像瓦片在显存中的最大 LRU 缓存块数，严防挂机时间推移导致显存滚雪球式泄露
  viewer.scene.globe.tileCacheSize = 100;

  // 固定时间为白天（例如北京时间 12:00），防止随当前系统时间进入黑夜模式
  viewer.clock.currentTime = Cesium.JulianDate.fromIso8601("2024-01-01T04:00:00Z");
  viewer.clock.shouldAnimate = false;

  // 2. 场景美化
  viewer.imageryLayers.removeAll();
  applySkin(viewer);
  hideCredit(viewer);

  // 3. 构建数据源分层体系 (DataSources)
  const boundaryDS = new Cesium.CustomDataSource('boundary-layer');
  const drawDS = new Cesium.CustomDataSource('draw-layer');
  const markerDS = new Cesium.CustomDataSource('marker-layer');
  
  viewer.dataSources.add(boundaryDS);
  viewer.dataSources.add(drawDS);
  viewer.dataSources.add(markerDS);

  // 4. 构建并加载影像图层 (无条件先叠加全球高精度、无脱敏、无水印的 ArcGIS 卫星图层作为大底图，防范无痕模式混合拦截)
  let labelLayer: Cesium.ImageryLayer | null = null;
  
  viewer.imageryLayers.addImageryProvider(new Cesium.UrlTemplateImageryProvider({
    url: 'https://services.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/{z}/{y}/{x}',
    maximumLevel: 18 // 限制最大加载层级为 18 级，超高级别下自动插值拉伸，且 ArcGIS 绝对不会返回任何“无卫星图”水印
  }));

  const tianditu = buildTiandituProvider(config);
  if (tianditu) {
    viewer.imageryLayers.addImageryProvider(tianditu);
  }
  
  // 私有图层叠加 - 取消互斥逻辑，支持 WMTS 与 WMS 图层共存叠加
  console.log('[Cesium] 🌐 开始叠加私有图层流程...', {
    gwcLayersCount: config.gwcLayers.length,
    wmsLayersCount: config.wmsLayers.length,
    gwcLayers: config.gwcLayers,
    wmsLayers: config.wmsLayers
  });

  if (config.gwcLayers.length) {
    config.gwcLayers.forEach(l => {
      try {
        console.log(`[Cesium] 🗺️ 叠加私有 WMTS 切片图层: ${l.layer}`, l);
        viewer.imageryLayers.addImageryProvider(buildWmtsProvider(l));
      } catch (e) {
        console.error(`[Cesium] ❌ WMTS 图层 ${l.layer} 叠加失败:`, e);
      }
    });
  }
  
  if (config.wmsLayers.length) {
    config.wmsLayers.forEach(l => {
      try {
        console.log(`[Cesium] 🗺️ 叠加私有 WMS 动态图层: ${l.layerName}`, l);
        viewer.imageryLayers.addImageryProvider(buildWmsProvider(l));
      } catch (e) {
        console.error(`[Cesium] ❌ WMS 图层 ${l.layerName} 叠加失败:`, e);
      }
    });
  }

  // 5. 统一加载路网标注层 (地名、道路名) 并保留引用供外部控制显隐
  // 使用天地图官方 WGS-84 影像注记层（T=cia_w），彻底杜绝火星坐标系（GCJ-02）高德路网带来的数百米定位偏差
  const labelSubdomains = config.tiandituSubdomains.length ? config.tiandituSubdomains : ['0', '1', '2', '3', '4', '5', '6', '7'];
  const labelUrl = `https://t{s}.tianditu.gov.cn/DataServer?T=cia_w&x={x}&y={y}&l={z}&tk=${config.tiandituToken}`;
  labelLayer = viewer.imageryLayers.addImageryProvider(new Cesium.UrlTemplateImageryProvider({
    url: labelUrl,
    subdomains: labelSubdomains,
    maximumLevel: 18 // 限制路网文字最大为 18 级，超高级别下自动拉伸防错
  }));

  // 6. 处理初始视角：飞到配置中指定的中心点
  if (config.mapCenter) {
    viewer.camera.setView({
      destination: Cesium.Cartesian3.fromDegrees(config.mapCenter[0], config.mapCenter[1], config.mapZoom),
      orientation: { heading: 0, pitch: Cesium.Math.toRadians(-90), roll: 0 }
    });
  }

  return {
    viewer,
    config,
    labelLayer,
    boundaryDataSource: boundaryDS,
    drawDataSource: drawDS,
    markerDataSource: markerDS,
    orgBoundaryEntities: []
  };
}
