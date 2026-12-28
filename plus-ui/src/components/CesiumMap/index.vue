<template>
  <div class="cesium-map-wrapper">
    <div ref="mapContainer" class="cesium-map-container"></div>
    
    <!-- Drawing Toolbar -->
    <div v-if="drawMode !== 'view'" class="map-toolbar-container">
      <div class="search-box mr-2">
        <el-input 
          v-model="searchCoords" 
          placeholder="经度,纬度" 
          size="small" 
          clearable
          style="width: 180px;"
          @keyup.enter="handleLocate"
        >
          <template #append>
            <el-button :icon="Search" @click="handleLocate" />
          </template>
        </el-input>
      </div>
      <el-button-group>
        <el-tooltip v-if="showPointBtn" content="坐标标点" placement="bottom">
          <el-button 
            size="small"
            :type="internalMode === 'point' ? 'primary' : ''"
            @click="setInternalMode('point')"
          >
            <el-icon><Location /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip v-if="showPolygonBtn" content="划分区域" placement="bottom">
          <el-button 
            size="small"
            :type="internalMode === 'polygon' ? 'primary' : ''"
            @click="setInternalMode('polygon')"
          >
            <el-icon><Crop /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip v-if="showLineBtn" content="绘制线条" placement="bottom">
          <el-button 
            size="small"
            :type="internalMode === 'line' ? 'primary' : ''"
            @click="setInternalMode('line')"
          >
            <el-icon><Promotion /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip content="拖动漫游" placement="bottom">
          <el-button 
            size="small"
            :type="internalMode === 'drag' ? 'primary' : ''"
            @click="setInternalMode('drag')"
          >
            <el-icon><Pointer /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip content="重置视口" placement="bottom">
          <el-button size="small" @click="handleFitView">
            <el-icon><FullScreen /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip content="清空绘制" placement="bottom">
          <el-button size="small" type="danger" @click="handleClear">
            <el-icon><Delete /></el-icon>
          </el-button>
        </el-tooltip>
      </el-button-group>
    </div>

    <slot></slot>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, shallowRef, onMounted, onBeforeUnmount, watch, getCurrentInstance, type ComponentInternalInstance } from 'vue';
import { Location, Crop, Delete, Search, FullScreen, Promotion, Pointer } from '@element-plus/icons-vue';
import * as Cesium from 'cesium';
import { 
  initCesiumViewer, 
  createColor, 
  parseWktToCoords,
  type CesiumRuntimeState 
} from '@/utils/cesium/viewer';
import { useUserStore } from '@/store/modules/user';
import { getAllBasicInfo } from '@/api/park/basicInfo';
import { listCompany } from '@/api/base/company';

// ======================= 边界校验相关变量与辅助函数 =======================
const boundaryGeo = ref('');

/**
 * 判断点是否在多边形内 (射线法)
 */
function isPointInPolygon(point: { lng: number; lat: number }, polygon: { lng: number; lat: number }[]): boolean {
  const x = point.lng;
  const y = point.lat;
  let inside = false;
  for (let i = 0, j = polygon.length - 1; i < polygon.length; j = i++) {
    const xi = polygon[i].lng, yi = polygon[i].lat;
    const xj = polygon[j].lng, yj = polygon[j].lat;
    
    const intersect = ((yi > y) !== (yj > y))
        && (x < (xj - xi) * (y - yi) / (yj - yi) + xi);
    if (intersect) inside = !inside;
  }
  return inside;
}

/**
 * 提取边界多边形列表
 */
const boundaryPolygons = computed(() => {
  if (!boundaryGeo.value) return [];
  const rings = parseWktToCoords(boundaryGeo.value) as number[][][];
  return rings.map(ring => {
    return ring.map(coord => ({ lng: coord[0], lat: coord[1] }));
  });
});

// ======================= 类型定义 =======================
export type DrawMode = 'view' | 'draw';

// ======================= Props & Emits =======================
const props = withDefaults(
  defineProps<{
    options?: Cesium.Viewer.ConstructorOptions;
    /** 运行模式：view 仅浏览 / draw 允许自由绘制 */
    drawMode?: DrawMode;
    /** 标点、区域边线的颜色 */
    pointColor?: string;
    /** 是否显示路网地名标注层 */
    showLabels?: boolean;
    /** [v-model] 统一地理位置数据 (支持点与面混合，以分号分隔) */
    geo?: string;
    /** 限制绘制的几何类型：all (全部) / point (点) / line (线) / polygon (面)，或以逗号分隔如 'point,line' */
    limitType?: string;
    /** 缩放灵敏度 (默认 2.0，Cesium 默认 5.0，越小越慢) */
    zoomFactor?: number;
    /** 缩放惯性 (默认 0.2，Cesium 默认 0.8，越小惯性越小) */
    inertiaZoom?: number;
    /** 双击缩放的目标范围/高度 (默认 2000.0 米，越小缩得越近/放大得越大) */
    doubleClickZoomRange?: number;
    /** 是否加载边界 */
    loadBoundary?: boolean;
  }>(),
  {
    options: () => ({}),
    drawMode: 'view',
    pointColor: '#00ffff',
    showLabels: true,
    limitType: 'all',
    zoomFactor: 2.0,
    inertiaZoom: 0.2,
    doubleClickZoomRange: 2000.0,
    loadBoundary: true
  }
);

const emit = defineEmits<{
  (e: 'ready', viewer: Cesium.Viewer): void;
  (e: 'update:geo', data: string): void;
}>();

// ======================= 绘制按钮计算控制 =======================
const limitTypeList = computed(() => {
  if (!props.limitType || props.limitType === 'all') {
    return ['point', 'polygon', 'line'];
  }
  return props.limitType.split(',').map((s: string) => s.trim().toLowerCase());
});

const showPointBtn = computed(() => limitTypeList.value.includes('point'));
const showPolygonBtn = computed(() => limitTypeList.value.includes('polygon'));
const showLineBtn = computed(() => limitTypeList.value.includes('line'));

// ======================= 内部状态 =======================
const mapContainer = ref<HTMLElement | null>(null);
const runtimeState = shallowRef<CesiumRuntimeState | null>(null);
const handler = shallowRef<Cesium.ScreenSpaceEventHandler | null>(null);
const resizeObserver = shallowRef<ResizeObserver | null>(null);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const searchCoords = ref('');

/** 内部辅助：平滑飞行定位 */
const internalFlyTo = (lng: number, lat: number, height = 8000) => {
  runtimeState.value?.viewer.camera.flyTo({
    destination: Cesium.Cartesian3.fromDegrees(lng, lat, height),
    duration: 1.5
  });
};

/** 内部辅助：强制将坐标高度归零，防止深度冲突导致面消失 */
const flattenCartesian = (cartesian: Cesium.Cartesian3) => {
  const carto = Cesium.Cartographic.fromCartesian(cartesian);
  return Cesium.Cartesian3.fromDegrees(
    Cesium.Math.toDegrees(carto.longitude),
    Cesium.Math.toDegrees(carto.latitude),
    0
  );
};

  /** 内部辅助：自适应缩放至所有内容 */
const handleFitView = () => {
  if (!runtimeState.value) return;
  const { viewer, drawDataSource, markerDataSource } = runtimeState.value;
  
  const hasDraw = drawDataSource.entities.values.length > 0;
  const hasMarker = markerDataSource.entities.values.length > 0;
  
  if (hasDraw || hasMarker) {
    const target = hasDraw ? drawDataSource : markerDataSource;
    viewer.zoomTo(target, new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90)));
  } else {
    // 若无数据，飞回初始配置中心
    const config = runtimeState.value.config;
    if (config.mapCenter) {
      internalFlyTo(config.mapCenter[0], config.mapCenter[1], config.mapZoom);
    }
  }
};

const handleLocate = () => {
  if (!searchCoords.value) return;
  // 支持中文逗号、各种空白分隔
  const parts = searchCoords.value.replace(/，/g, ',').split(/[\s,]+/).filter(Boolean);
  if (parts.length >= 2) {
    const lng = parseFloat(parts[0]);
    const lat = parseFloat(parts[1]);
    if (!isNaN(lng) && !isNaN(lat)) {
      if (lng < -180 || lng > 180 || lat < -90 || lat > 90) {
        proxy?.$modal.msgError('请输入合法的经纬度数值');
        return;
      }
      
      // 1. 镜头定位
      internalFlyTo(lng, lat, 2000);
      
      // 只有当前是取点模式的时候，输入经纬度搜索才需要自动标点
      if (internalMode.value === 'point') {
        // 校验边界
        if (boundaryPolygons.value.length > 0) {
          const inBoundary = boundaryPolygons.value.some(poly => isPointInPolygon({ lng, lat }, poly));
          if (!inBoundary) {
            proxy?.$modal.msgWarning('定位标点超出边界范围！');
            return;
          }
        }
        // 2. 构造 WKT
        const wkt = `POINT(${lng} ${lat})`;
        const existGeo = (props.geo || '').split(';').filter((w: string) => w.trim());
        
        // 3. 避免重复添加
        if (!existGeo.includes(wkt)) {
          // 4. 手动在地图上打点（因为 watch 会因为 lastEmittedGeo 跳过执行）
          _addMarker({ lng, lat });
          
          // 5. 同步数据到外部
          const newGeoString = [...existGeo, wkt].join(';');
          lastEmittedGeo = newGeoString;
          emit('update:geo', newGeoString);
        }
      }
    } else {
      proxy?.$modal.msgError('请输入有效的数值');
    }
  } else {
    proxy?.$modal.msgError('请输入坐标格式，例如：120.12, 30.34');
  }
};

// 绘制临时变量
let drawingPolygon: Cesium.Entity | null = null;
let drawingLine: Cesium.Entity | null = null;
let activeShapePoints: Cesium.Cartesian3[] = [];
let floatingPoint: Cesium.Entity | null = null;
let firstPointEntity: Cesium.Entity | null = null;
let otherPointEntities: Cesium.Entity[] = [];

// ======================= 业务边界加载 =======================
/**
 * 加载当前租户的行政/企业边界
 */
const loadTenantBoundary = async () => {
  const state = runtimeState.value;
  if (!state) return;
  
  const userStore = useUserStore();
  let boundaryWkt = '';
  try {
    if (userStore.tenantId === '000000') {
      const res = await getAllBasicInfo();
      boundaryWkt = res.data?.geo || '';
    } else {
      const res = await listCompany();
      boundaryWkt = res.rows?.[0]?.geo || '';
    }
  } catch (e) {
    console.error('加载租户边界失败:', e);
  }

  if (boundaryWkt) {
    boundaryGeo.value = boundaryWkt;
    
    // 1. 清空原有的边界实体
    state.boundaryDataSource.entities.removeAll();
    
    // 2. 解析并渲染半透明面与高亮外边框线
    const rings = parseWktToCoords(boundaryWkt) as number[][][];
    rings.forEach(ring => {
      const flatCoords = ring.flat();
      if (flatCoords.length < 6) return;
      
      // 半透明面
      state.boundaryDataSource.entities.add({
        polygon: {
          hierarchy: Cesium.Cartesian3.fromDegreesArray(flatCoords),
          material: createColor('#119AFF', 0.08),
          outline: false
        }
      });
      
      // 高亮边轮廓线
      state.boundaryDataSource.entities.add({
        polyline: {
          positions: Cesium.Cartesian3.fromDegreesArray(flatCoords),
          width: 2.5,
          material: createColor('#119AFF', 0.9),
          clampToGround: true
        }
      });
    });

    // 3. 若外部没有传入 geo 回显数据，为了给用户好的初始体验，自动定位并 zoom 到当前租户边界上
    if (!props.geo && rings.length > 0) {
      state.viewer.zoomTo(
        state.boundaryDataSource,
        new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
      );
    }
    
    triggerRepaint();
  }
};

// ======================= 生命周期 =======================
onMounted(async () => {
  if (!mapContainer.value) return;

  // 这里的异常通常是因为容器还未进入 DOM 或 display: none (width/height 为 0)
  // 如果在 Dialog 中，建议使用 v-if 延迟挂载，或者在 nextTick 中初始化
  if (mapContainer.value.clientWidth === 0 || mapContainer.value.clientHeight === 0) {
    await new Promise(resolve => setTimeout(resolve, 100)); // 等待 100ms 布局完成
  }

  // 初始化 Viewer 及分层引擎，公共地图组件中显式开启“按需重绘节能模式”，实现长周期原地挂机绝对不崩
  const state = initCesiumViewer(mapContainer.value, {
    requestRenderMode: true,
    maximumRenderTimeChange: Infinity,
    ...props.options
  });
  runtimeState.value = state;

  // 调整缩放灵敏度与惯性，防止滚轮缩放过快/过度敏感
  if (state.viewer.scene?.screenSpaceCameraController) {
    state.viewer.scene.screenSpaceCameraController.zoomFactor = props.zoomFactor;
    state.viewer.scene.screenSpaceCameraController.inertiaZoom = props.inertiaZoom;
  }

  // 禁用默认的双击跟踪选中实体行为，防止因自动贴近导致放大倍数过大
  state.viewer.screenSpaceEventHandler.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_DOUBLE_CLICK);

  // 根据现有数据判定初始工具模式，必须受到 limitTypeList 几何限制的约束
  const allowedTypes = limitTypeList.value;
  const hasPolygons = (props.geo || '').toUpperCase().includes('POLYGON');
  const hasLines = (props.geo || '').toUpperCase().includes('LINESTRING');
  
  let defaultMode: 'point' | 'polygon' | 'line' | 'drag' = 'point';
  if (hasPolygons && allowedTypes.includes('polygon')) {
    defaultMode = 'polygon';
  } else if (hasLines && allowedTypes.includes('line')) {
    defaultMode = 'line';
  } else {
    // 默认选择第一个允许的模式
    defaultMode = (allowedTypes[0] || 'point') as 'point' | 'polygon' | 'line';
  }
  
  internalMode.value = defaultMode;

  if (state.labelLayer) {
    state.labelLayer.show = props.showLabels;
  }

  handler.value = new Cesium.ScreenSpaceEventHandler(state.viewer.scene.canvas);

  // 绑定自定义的双击事件，进行朝向双击点的等比温和缩放
  handler.value.setInputAction((movement: any) => {
    // 仅在非绘制模式或处于拖动漫游模式下响应双击缩放，避免干扰其他绘制模式
    if (props.drawMode !== 'view' && internalMode.value !== 'drag') return;

    const { viewer } = state;

    // 1. 获取双击位置在三维空间中的精确坐标点（兼容地形、实体及模型表面）
    const ray = viewer.camera.getPickRay(movement.position);
    let cartesian = viewer.scene.pickPositionSupported
      ? viewer.scene.pickPosition(movement.position)
      : null;

    if (!Cesium.defined(cartesian)) {
      cartesian = viewer.scene.globe.pick(ray!, viewer.scene);
    }

    // 2. 如果成功拾取到了三维空间点，则将相机位置向目标点推进 50% 距离，实现无限平滑且保持角度的等比放大
    if (cartesian) {
      const cameraPos = viewer.camera.position;
      const destination = Cesium.Cartesian3.lerp(cameraPos, cartesian, 0.5, new Cesium.Cartesian3());
      viewer.camera.flyTo({
        destination: destination,
        orientation: {
          heading: viewer.camera.heading,
          pitch: viewer.camera.pitch,
          roll: viewer.camera.roll
        },
        duration: 0.5
      });
    }
  }, Cesium.ScreenSpaceEventType.LEFT_DOUBLE_CLICK);
  emit('ready', state.viewer);

  // 根据当前租户加载边界数据并渲染到地图上
  if (props.loadBoundary) {
    loadTenantBoundary();
  }

  // 加载初始回显数据
  if (props.geo) {
    _distributeWkts(props.geo);
  }

  if (props.drawMode === 'draw') {
    enableDrawMode(internalMode.value);
  }

  // 🔮 开启高精度容器尺寸变化侦听（防 Element Dialog/Drawer 动效拉伸导致的画布画面畸形拉伸失真）
  if (typeof ResizeObserver !== 'undefined' && mapContainer.value) {
    resizeObserver.value = new ResizeObserver(() => {
      if (state && state.viewer && !state.viewer.isDestroyed()) {
        state.viewer.resize();
      }
    });
    resizeObserver.value.observe(mapContainer.value);
  }
});

onBeforeUnmount(() => {
  console.log('🧼 [CesiumMap] 开始深度销毁地图组件显存与垃圾回收...');
  
  // 卸载并重置尺寸监听器，释放引用
  if (resizeObserver.value) {
    resizeObserver.value.disconnect();
    resizeObserver.value = null;
  }

  if (handler.value) {
    try {
      handler.value.destroy();
    } catch (e) {
      console.error('ScreenSpaceEventHandler 销毁失败:', e);
    }
    handler.value = null;
  }
  
  if (runtimeState.value) {
    const v = runtimeState.value.viewer;
    try {
      // 1. 彻底清空所有默认实体层和几何材质，杜绝显存残留
      v.entities.removeAll();
      // 2. 清空所有独立数据源，释放业务图层
      v.dataSources.removeAll();
      // 3. 清理自定义基底图层
      v.imageryLayers.removeAll();
      // 4. 清理三维几何图元，释放三维显卡缓存与 Texture 材质
      v.scene.primitives.removeAll();
      // 5. 倾倒全部显存并正式关闭 WebGL 上下文，彻底自毁
      v.destroy();
      console.log('✅ [CesiumMap] WebGL 显存与 3D Viewer 实例彻底倾倒清空！');
    } catch (e) {
      console.error('Cesium Viewer 销毁失败:', e);
    }
    runtimeState.value = null;
  }

  // 6. 原地重置闭包强引用变量，撕开 GC 闭包引用环，让 V8 垃圾回收在 0.1 毫秒内干净回收
  drawingPolygon = null;
  drawingLine = null;
  floatingPoint = null;
  firstPointEntity = null;
  otherPointEntities = [];
  activeShapePoints = [];
});

// ======================= 内部状态 (用于防止回显循环) =======================
// ======================= 内部绘制工具状态 =======================
const internalMode = ref<'point' | 'polygon' | 'line' | 'drag'>('point');

watch(() => props.drawMode, (mode) => {
  if (mode === 'draw') {
    enableDrawMode(internalMode.value);
  } else {
    disableInteractions();
  }
});

const setInternalMode = (mode: 'point' | 'polygon' | 'line' | 'drag') => {
  internalMode.value = mode;
  enableDrawMode(mode);
};

/** 内部辅助：在按需重绘节能模式下，强行调度下一帧进行 WebGL 视图刷新以更新所有图元变更 */
const triggerRepaint = () => {
  if (runtimeState.value?.viewer && !runtimeState.value.viewer.isDestroyed()) {
    runtimeState.value.viewer.scene.requestRender();
  }
};

/** 清空内部绘制状态与回显 */
const handleClear = () => {
  clearMarkerLayer();
  clearDrawLayer();
  clearTemporaryDrawings();
  lastEmittedGeo = null;
  emit('update:geo', '');
  triggerRepaint(); // ⚡ 清空后瞬间强刷下一帧 WebGL，彻底斩断旧图形视觉残留
};

let lastEmittedGeo: string | null = null;

/** 内部辅助：将混合 WKT 分发到不同图层 */
const _distributeWkts = (wkts: string, fly = true) => {
  if (!runtimeState.value) return;
  // 必须先清理所有图层，否则混合 WKT 更新时（例如从有点+面变为只有点）旧数据会残留
  clearMarkerLayer();
  clearDrawLayer();
  if (!wkts) {
    // 🔮 外部回显空数据时，无条件将绘制工具初始化为 limitTypeList 的第一个可用模式，保持严格绑定
    const allowedTypes = limitTypeList.value;
    const defaultMode = (allowedTypes[0] || 'point') as 'point' | 'polygon' | 'line';
    internalMode.value = defaultMode;
    if (props.drawMode === 'draw') {
      enableDrawMode(defaultMode);
    }
    triggerRepaint(); // ⚡ 瞬间强刷重绘
    return;
  }
  const list = wkts.split(';').filter(w => w.trim());
  
  const points = list.filter(w => w.toUpperCase().includes('POINT')).join(';');
  const polygons = list.filter(w => w.toUpperCase().includes('POLYGON')).join(';');
  const lines = list.filter(w => w.toUpperCase().includes('LINESTRING')).join(';');
  
  if (points) _addMarkerFromWkt(points, false);
  if (polygons) _addPolygonFromWkt(polygons, false);
  if (lines) _addLineFromWkt(lines, false);

  // 🔮 几何限制与回显自适应对齐：确保异步获取数据后，内部绘制工具（internalMode）与数据类型及 limitType 绝对对齐契合！
  const allowedTypes = limitTypeList.value;
  let detectMode: 'point' | 'polygon' | 'line' | 'drag' = (allowedTypes[0] || 'point') as any;

  if (polygons && allowedTypes.includes('polygon')) {
    detectMode = 'polygon';
  } else if (lines && allowedTypes.includes('line')) {
    detectMode = 'line';
  } else if (points && allowedTypes.includes('point')) {
    detectMode = 'point';
  }

  internalMode.value = detectMode;

  // 激活底层对应的鼠标交互监听器
  if (props.drawMode === 'draw') {
    enableDrawMode(detectMode);
  }
  
  if (fly && list.length > 0) {
    runtimeState.value.viewer.zoomTo(
      runtimeState.value.drawDataSource.entities.values.length > 0 ? runtimeState.value.drawDataSource : runtimeState.value.markerDataSource,
      new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
    );
  }
  
  triggerRepaint(); // ⚡ 加载后强刷一次视图
};

watch(() => props.geo, (newVal) => {
  if (newVal === lastEmittedGeo) return;
  if (!newVal) {
    // 外部清空
    clearMarkerLayer();
    clearDrawLayer();
    clearTemporaryDrawings();
    lastEmittedGeo = null;
    triggerRepaint(); // ⚡ 外部清空时强刷下一帧 WebGL
    return;
  }
  _distributeWkts(newVal, true);
});

watch(() => props.showLabels, (val) => {
  if (runtimeState.value?.labelLayer) runtimeState.value.labelLayer.show = val;
});

watch(() => props.zoomFactor, (val) => {
  if (runtimeState.value?.viewer.scene?.screenSpaceCameraController) {
    runtimeState.value.viewer.scene.screenSpaceCameraController.zoomFactor = val;
  }
});

watch(() => props.inertiaZoom, (val) => {
  if (runtimeState.value?.viewer.scene?.screenSpaceCameraController) {
    runtimeState.value.viewer.scene.screenSpaceCameraController.inertiaZoom = val;
  }
});

/** 内部辅助：加载点位并逻辑转换 */
const _addMarkerFromWkt = (wkts: string, fly = false) => {
  if (!runtimeState.value || !wkts) return;
  
  const state = runtimeState.value;
  
  const wktList = wkts.split(';').filter(w => w.trim());
  let lastPos = null;
  
  wktList.forEach(wkt => {
    const coords = parseWktToCoords(wkt) as number[][];
    if (coords.length > 0 && coords[0].length >= 2) {
      const [lng, lat] = coords[0];
      _addMarker({ lng, lat });
      lastPos = { lng, lat };
    }
  });

  if (fly && lastPos) {
    state.viewer.camera.flyTo({
      destination: Cesium.Cartesian3.fromDegrees(lastPos.lng, lastPos.lat, 2000)
    });
  }
};

/** 内部辅助：加载区域并逻辑转换 */
const _addPolygonFromWkt = (wkts: string, fly = false) => {
  if (!runtimeState.value || !wkts) return;
  const wktList = wkts.split(';').filter(w => w.trim());
  wktList.forEach(wkt => _addWktPolygon(wkt, {}, false));
  
  if (fly && wktList.length > 0) {
    runtimeState.value.viewer.zoomTo(
      runtimeState.value.drawDataSource,
      new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
    );
  }
};

/** 内部辅助：加载线条并逻辑转换 */
const _addLineFromWkt = (wkts: string, fly = false) => {
  if (!runtimeState.value || !wkts) return;
  const wktList = wkts.split(';').filter(w => w.trim());
  wktList.forEach(wkt => _addWktLine(wkt, {}, false));
  
  if (fly && wktList.length > 0) {
    runtimeState.value.viewer.zoomTo(
      runtimeState.value.drawDataSource,
      new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
    );
  }
};



// ======================= 绘制模式控制 =======================
const disableInteractions = () => {
  if (!handler.value) return;
  handler.value.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_CLICK);
  handler.value.removeInputAction(Cesium.ScreenSpaceEventType.MOUSE_MOVE);
  handler.value.removeInputAction(Cesium.ScreenSpaceEventType.RIGHT_CLICK);
  clearTemporaryDrawings();
};

const enableDrawMode = (tool: 'point' | 'polygon' | 'line' | 'drag') => {
  if (!handler.value) return;
  disableInteractions();

  console.log('[CesiumMap] enableDrawMode', tool);

  if (tool === 'point') {
    startDrawPoint();
  } else if (tool === 'polygon') {
    startDrawPolygon();
  } else if (tool === 'line') {
    startDrawLine();
  } else if (tool === 'drag') {
    // 拖拽漫游模式无需注册任何额外的鼠标点击/移动标绘事件
  }
};

const startDrawPoint = () => {
  const state = runtimeState.value;
  if (!handler.value || !state) return;

  handler.value.setInputAction((event: any) => {
    // 🔮 1. 智能捡拾删除拦截：如果点击了已绘制的要素实体，直接从地图 and WKT 字段中擦除，支持极致精准的手动微调！
    const pickedObject = state.viewer.scene.pick(event.position);
    if (Cesium.defined(pickedObject) && pickedObject.id instanceof Cesium.Entity) {
      const entity = pickedObject.id;
      const wkt = (entity as any).wktString;
      if (wkt) {
        // 从数据源中精准移除
        state.markerDataSource.entities.remove(entity);
        state.drawDataSource.entities.remove(entity);
        if ((entity as any).relatedEntity) {
          state.drawDataSource.entities.remove((entity as any).relatedEntity);
        }
        
        // 从表单 geo 中精准剥离该 WKT 子项
        const existWkts = (props.geo || '').split(';').filter((w: string) => w.trim());
        const newWkts = existWkts.filter(w => w !== wkt);
        const newGeoString = newWkts.join(';');
        
        lastEmittedGeo = newGeoString;
        emit('update:geo', newGeoString);
        
        proxy?.$modal.msgSuccess('已删除选中的地图要素！');
        triggerRepaint(); // ⚡ 擦除后瞬时强刷下一帧 WebGL
        return; // 拦截成功，直接退出，不再在该位置新建点
      }
    }

    const ray = state.viewer.camera.getPickRay(event.position);
    const cartesian = state.viewer.scene.globe.pick(ray!, state.viewer.scene);
    if (!cartesian) return;

    const cartographic = Cesium.Cartographic.fromCartesian(cartesian);
    const lng = Cesium.Math.toDegrees(cartographic.longitude);
    const lat = Cesium.Math.toDegrees(cartographic.latitude);

    // 校验边界
    if (boundaryPolygons.value.length > 0) {
      const inBoundary = boundaryPolygons.value.some(poly => isPointInPolygon({ lng, lat }, poly));
      if (!inBoundary) {
        proxy?.$modal.msgWarning('标注位置不能超出边界范围！');
        return;
      }
    }

    const wkt = `POINT(${lng} ${lat})`;

    const entity = state.markerDataSource.entities.add({
      position: cartesian,
      point: {
        color: createColor(props.pointColor),
        pixelSize: 10,
        outlineColor: Cesium.Color.WHITE,
        outlineWidth: 2,
        disableDepthTestDistance: Number.POSITIVE_INFINITY,
      },
    });
    if (entity) {
      (entity as any).wktString = wkt;
    }
 
    // 支持无限标多个点，回传 WKT 列表以分号分隔
    const newGeoString = [...(props.geo || '').split(';').filter((w: string) => w.trim()), wkt].join(';');

    lastEmittedGeo = newGeoString;
    emit('update:geo', newGeoString);
    triggerRepaint(); // ⚡ 新增标点后强刷
  }, Cesium.ScreenSpaceEventType.LEFT_CLICK);
};

const startDrawPolygon = () => {
  const state = runtimeState.value;
  if (!handler.value || !state) return;

  activeShapePoints = [];

  handler.value.setInputAction((event: any) => {
    // 🔮 智能捡拾删除拦截：如果目前还没有开始画多边形，且点击了已绘制的要素实体，直接从地图和 WKT 字段中擦除！
    if (activeShapePoints.length === 0) {
      const pickedObject = state.viewer.scene.pick(event.position);
      if (Cesium.defined(pickedObject) && pickedObject.id instanceof Cesium.Entity) {
        const entity = pickedObject.id;
        const wkt = (entity as any).wktString;
        if (wkt) {
          // 从数据源中移除
          state.markerDataSource.entities.remove(entity);
          state.drawDataSource.entities.remove(entity);
          if ((entity as any).relatedEntity) {
            state.drawDataSource.entities.remove((entity as any).relatedEntity);
          }
          
          // 从表单 geo 中精准删除 WKT
          const existWkts = (props.geo || '').split(';').filter((w: string) => w.trim());
          const newWkts = existWkts.filter(w => w !== wkt);
          const newGeoString = newWkts.join(';');
          
          lastEmittedGeo = newGeoString;
          emit('update:geo', newGeoString);
          
          proxy?.$modal.msgSuccess('已删除选中的地图要素！');
          triggerRepaint(); // ⚡ 擦除后顺时强刷下一帧 WebGL
          return; // 拦截成功，不再开启新一轮的绘制
        }
      }
    }

    const ray = state.viewer.camera.getPickRay(event.position);
    const cartesian = state.viewer.scene.globe.pick(ray!, state.viewer.scene);
    if (!cartesian) return;

    const cartographic = Cesium.Cartographic.fromCartesian(cartesian);
    const lng = Cesium.Math.toDegrees(cartographic.longitude);
    const lat = Cesium.Math.toDegrees(cartographic.latitude);

    // 校验边界
    if (boundaryPolygons.value.length > 0) {
      const inBoundary = boundaryPolygons.value.some(poly => isPointInPolygon({ lng, lat }, poly));
      if (!inBoundary) {
        proxy?.$modal.msgWarning('绘制区域顶点不能超出边界范围！');
        return;
      }
    }

    // 检查是否点击了起始点以完成自动闭合，或者点击了上一个点完成绘制
    if (activeShapePoints.length >= 3) {
      const picked = state.viewer.scene.pick(event.position);
      if (picked && picked.id === firstPointEntity) {
        finishCurrentPolygon();
        return;
      }

      const lastPoint = activeShapePoints[activeShapePoints.length - 2];
      const distance = Cesium.Cartesian3.distance(lastPoint, cartesian);
      if (distance < 0.1) {
        finishCurrentPolygon();
        return;
      }
    }

    if (activeShapePoints.length === 0) {
      // 第一点：创建一个固点的起始点（用于自动闭合点击判定）和两个位置点（一个固定，一个跟随鼠标）
      firstPointEntity = state.drawDataSource.entities.add({
        position: cartesian,
        point: { color: Cesium.Color.WHITE, pixelSize: 8, disableDepthTestDistance: Number.POSITIVE_INFINITY }
      });
      activeShapePoints.push(cartesian.clone()); // 固定起始点
      activeShapePoints.push(cartesian.clone()); // 初始跟随点

      // 拆分：一个实体只做预览填充
      drawingPolygon = state.drawDataSource.entities.add({
        polygon: {
          hierarchy: new Cesium.CallbackProperty(() => {
            if (activeShapePoints.length < 3) return null;
            return new Cesium.PolygonHierarchy(activeShapePoints.map(p => flattenCartesian(p)));
          }, false) as any,
          material: createColor(props.pointColor, 0.2),
          fill: true
        }
      });
      // 拆分：一个实体只做预览线条
      drawingLine = state.drawDataSource.entities.add({
        polyline: {
          positions: new Cesium.CallbackProperty(() => {
            if (activeShapePoints.length < 2) return [];
            return [...activeShapePoints, activeShapePoints[0]].map(p => flattenCartesian(p));
          }, false) as any,
          material: createColor(props.pointColor, 1.0),
          width: 3,
          clampToGround: true,
        }
      });
      
      floatingPoint = state.drawDataSource.entities.add({
        position: new Cesium.ConstantPositionProperty(cartesian),
        point: { color: Cesium.Color.WHITE, pixelSize: 5 }
      });
    } else {
      // 后续点：将当前跟随点固定，并压入一个新的点作为跟随点
      const dot = state.drawDataSource.entities.add({
        position: cartesian,
        point: { color: Cesium.Color.WHITE, pixelSize: 5 }
      });
      otherPointEntities.push(dot);
      activeShapePoints.push(cartesian.clone());
    }
  }, Cesium.ScreenSpaceEventType.LEFT_CLICK);

  handler.value.setInputAction((event: any) => {
    if (!floatingPoint || activeShapePoints.length < 2) return;
    const ray = state.viewer.camera.getPickRay(event.endPosition);
    // 兼容高精地形、倾斜摄影与3D管线模型的深度表面拾取，避免下陷穿孔
    const newPos = state.viewer.scene.pickPositionSupported
      ? state.viewer.scene.pickPosition(event.endPosition)
      : state.viewer.scene.globe.pick(ray!, state.viewer.scene);
      
    if (newPos) {
      // 轻量级原地 setValue 原地更新属性，彻底切断 MOUSE_MOVE 中高频实例化临时 Property 产生的 JS 堆垃圾
      (floatingPoint.position as Cesium.ConstantPositionProperty).setValue(newPos);
      // 更新数组中的最后一个点（当前活跃点）
      activeShapePoints[activeShapePoints.length - 1] = newPos;
    }
  }, Cesium.ScreenSpaceEventType.MOUSE_MOVE);

  const finishCurrentPolygon = () => {
    if (activeShapePoints.length < 3) {
      proxy?.$modal.msgWarning('划分区域至少需要3个顶点！请继续点击绘制。');
      return;
    }
    // 弹出跟随点，保留固定点
    activeShapePoints.pop();
    if (activeShapePoints.length >= 3) {
      const coords = activeShapePoints.map(p => {
        const c = Cesium.Cartographic.fromCartesian(p);
        return { 
          lng: Cesium.Math.toDegrees(c.longitude), 
          lat: Cesium.Math.toDegrees(c.latitude) 
        };
      });

      const wkt = `POLYGON((${coords.map(c => `${c.lng} ${c.lat}`).join(',')},${coords[0].lng} ${coords[0].lat}))`;

      // 正式保存时：分拆面和线
      const polygonEntity = state.drawDataSource.entities.add({
        polygon: {
          hierarchy: new Cesium.PolygonHierarchy(activeShapePoints.map(p => flattenCartesian(p))),
          material: createColor(props.pointColor, 0.4),
          fill: true
        }
      });
      const polylineEntity = state.drawDataSource.entities.add({
        polyline: {
          positions: [...activeShapePoints, activeShapePoints[0]].map(p => flattenCartesian(p)),
          material: createColor(props.pointColor, 1.0),
          width: 3,
          clampToGround: true,
        }
      });

      // 🔮 级联挂载 WKT 字符串和关联引用，实现对点删除
      if (polygonEntity) {
        (polygonEntity as any).wktString = wkt;
        (polygonEntity as any).relatedEntity = polylineEntity;
      }
      if (polylineEntity) {
        (polylineEntity as any).wktString = wkt;
        (polylineEntity as any).relatedEntity = polygonEntity;
      }

      // 总是进行追加，保障无线面绘制的多样性
      const newGeoString = [...(props.geo || '').split(';').filter((w: string) => w.trim()), wkt].join(';');

      lastEmittedGeo = newGeoString;
      emit('update:geo', newGeoString);
      clearTemporaryDrawings();
      triggerRepaint(); // ⚡ 保存完成面后，强刷视图清除临时辅助线并渲染正式多边形面
    }
  };

  handler.value.setInputAction(() => {
    finishCurrentPolygon();
  }, Cesium.ScreenSpaceEventType.RIGHT_CLICK);
};

const clearTemporaryDrawings = () => {
  const state = runtimeState.value;
  if (!state) return;
  if (drawingPolygon) state.drawDataSource.entities.remove(drawingPolygon);
  if (drawingLine) state.drawDataSource.entities.remove(drawingLine);
  if (floatingPoint) state.drawDataSource.entities.remove(floatingPoint);
  if (firstPointEntity) state.drawDataSource.entities.remove(firstPointEntity);
  otherPointEntities.forEach(e => state.drawDataSource.entities.remove(e));
  
  drawingPolygon = drawingLine = floatingPoint = firstPointEntity = null;
  otherPointEntities = [];
  activeShapePoints = [];
};

const startDrawLine = () => {
  const state = runtimeState.value;
  if (!handler.value || !state) return;

  activeShapePoints = [];

  handler.value.setInputAction((event: any) => {
    // 🔮 智能捡拾删除拦截：如果目前还没有开始画线条，且点击了已绘制的要素实体，直接从地图和 WKT 字段中擦除！
    if (activeShapePoints.length === 0) {
      const pickedObject = state.viewer.scene.pick(event.position);
      if (Cesium.defined(pickedObject) && pickedObject.id instanceof Cesium.Entity) {
        const entity = pickedObject.id;
        const wkt = (entity as any).wktString;
        if (wkt) {
          // 从数据源中移除
          state.markerDataSource.entities.remove(entity);
          state.drawDataSource.entities.remove(entity);
          if ((entity as any).relatedEntity) {
            state.drawDataSource.entities.remove((entity as any).relatedEntity);
          }
          
          // 从表单 geo 中精准删除 WKT
          const existWkts = (props.geo || '').split(';').filter((w: string) => w.trim());
          const newWkts = existWkts.filter(w => w !== wkt);
          const newGeoString = newWkts.join(';');
          
          lastEmittedGeo = newGeoString;
          emit('update:geo', newGeoString);
          
          proxy?.$modal.msgSuccess('已删除选中的地图要素！');
          triggerRepaint(); // ⚡ 擦除后顺时强刷下一帧 WebGL
          return; // 拦截成功，不再开启新一轮的绘制
        }
      }
    }

    const ray = state.viewer.camera.getPickRay(event.position);
    const cartesian = state.viewer.scene.globe.pick(ray!, state.viewer.scene);
    if (!cartesian) return;

    const cartographic = Cesium.Cartographic.fromCartesian(cartesian);
    const lng = Cesium.Math.toDegrees(cartographic.longitude);
    const lat = Cesium.Math.toDegrees(cartographic.latitude);

    // 校验边界
    if (boundaryPolygons.value.length > 0) {
      const inBoundary = boundaryPolygons.value.some(poly => isPointInPolygon({ lng, lat }, poly));
      if (!inBoundary) {
        proxy?.$modal.msgWarning('绘制线条折点不能超出边界范围！');
        return;
      }
    }

    if (activeShapePoints.length >= 2) {
      const lastPoint = activeShapePoints[activeShapePoints.length - 2];
      const distance = Cesium.Cartesian3.distance(lastPoint, cartesian);
      // 如果点击位置与上一个点距离极近(约10cm)，视为“在原点点击”，完成绘制
      if (distance < 0.1) {
        finishCurrentLine();
        return;
      }
    }

    if (activeShapePoints.length === 0) {
      firstPointEntity = state.drawDataSource.entities.add({
        position: cartesian,
        point: { color: Cesium.Color.WHITE, pixelSize: 8, disableDepthTestDistance: Number.POSITIVE_INFINITY }
      });
      activeShapePoints.push(cartesian.clone());
      activeShapePoints.push(cartesian.clone());

      drawingLine = state.drawDataSource.entities.add({
        polyline: {
          positions: new Cesium.CallbackProperty(() => activeShapePoints, false) as any,
          material: createColor(props.pointColor),
          width: 4,
          clampToGround: true,
        }
      });
      
      floatingPoint = state.drawDataSource.entities.add({
        position: new Cesium.ConstantPositionProperty(cartesian),
        point: { color: Cesium.Color.WHITE, pixelSize: 5 }
      });
    } else {
      const dot = state.drawDataSource.entities.add({
        position: cartesian,
        point: { color: Cesium.Color.WHITE, pixelSize: 5 }
      });
      otherPointEntities.push(dot);
      activeShapePoints.push(cartesian.clone());
    }
  }, Cesium.ScreenSpaceEventType.LEFT_CLICK);

  handler.value.setInputAction((event: any) => {
    if (!floatingPoint || activeShapePoints.length < 2) return;
    const ray = state.viewer.camera.getPickRay(event.endPosition);
    const newPos = state.viewer.scene.pickPositionSupported
      ? state.viewer.scene.pickPosition(event.endPosition)
      : state.viewer.scene.globe.pick(ray!, state.viewer.scene);
      
    if (newPos) {
      (floatingPoint.position as Cesium.ConstantPositionProperty).setValue(newPos);
      activeShapePoints[activeShapePoints.length - 1] = newPos;
    }
  }, Cesium.ScreenSpaceEventType.MOUSE_MOVE);

  const finishCurrentLine = () => {
    if (activeShapePoints.length < 2) {
      proxy?.$modal.msgWarning('绘制线条至少需要2个顶点！请继续点击绘制。');
      return;
    }
    activeShapePoints.pop();
    if (activeShapePoints.length >= 2) {
      const coords = activeShapePoints.map(p => {
        const c = Cesium.Cartographic.fromCartesian(p);
        return { 
          lng: Cesium.Math.toDegrees(c.longitude), 
          lat: Cesium.Math.toDegrees(c.latitude) 
        };
      });

      const wkt = `LINESTRING(${coords.map(c => `${c.lng} ${c.lat}`).join(',')})`;

      const polylineEntity = state.drawDataSource.entities.add({
        polyline: {
          positions: [...activeShapePoints],
          material: createColor(props.pointColor),
          width: 4,
          clampToGround: true,
        }
      });

      // 🔮 绑定 WKT 属性，支持点击精确级联移除
      if (polylineEntity) {
        (polylineEntity as any).wktString = wkt;
      }

      // 总是进行以分号追加模式，满足无限条折线的多样标绘需求
      const newGeoString = [...(props.geo || '').split(';').filter((w: string) => w.trim()), wkt].join(';');

      lastEmittedGeo = newGeoString;
      emit('update:geo', newGeoString);
      clearTemporaryDrawings();
      triggerRepaint(); // ⚡ 保存完成线后，强刷视图清除临时辅助线并渲染正式折线
    }
  };

  handler.value.setInputAction(() => {
    finishCurrentLine();
  }, Cesium.ScreenSpaceEventType.RIGHT_CLICK);
};

/** 清除标注层的所有实体 (业务点) */
const clearMarkerLayer = () => {
  runtimeState.value?.markerDataSource.entities.removeAll();
};

/** 清除手动绘制层的所有实体 (业务区) */
const clearDrawLayer = () => {
  runtimeState.value?.drawDataSource.entities.removeAll();
};

/** 内部辅助：添加单个点 */
const _addMarker = (pos: { lng: number; lat: number; height?: number }, options?: any) => {
  const entity = runtimeState.value?.markerDataSource.entities.add({
    position: Cesium.Cartesian3.fromDegrees(pos.lng, pos.lat, pos.height || 0),
    point: { 
      color: createColor(props.pointColor), 
      pixelSize: 10, 
      outlineColor: Cesium.Color.WHITE,
      outlineWidth: 2,
      disableDepthTestDistance: Number.POSITIVE_INFINITY,
      ...options 
    }
  });
  if (entity) {
    (entity as any).wktString = `POINT(${pos.lng} ${pos.lat})`;
  }
  return entity;
};

/** 内部辅助：解析并添加 WKT 多边形 */
const _addWktPolygon = (wkt: string, options?: any, fly = true) => {
  if (!runtimeState.value) return;
  const rings = parseWktToCoords(wkt) as number[][][];
  console.log('[CesiumMap] Adding WKT Polygon, rings count:', rings.length);
  
  rings.forEach((ring, index) => {
    const flatCoords = ring.flat();
    if (flatCoords.length < 6) return;
    
    console.log(`[CesiumMap] Ring ${index} points:`, flatCoords.length / 2);
    
    const polylineEntity = runtimeState.value!.drawDataSource.entities.add({
      polyline: {
        positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]), // 闭合线
        width: 4,
        material: createColor(props.pointColor, 1.0),
        clampToGround: true,
      }
    });

    const polygonEntity = runtimeState.value!.drawDataSource.entities.add({
      polygon: {
        hierarchy: Cesium.Cartesian3.fromDegreesArray(flatCoords), // fromDegreesArray 默认高度为 0，最稳定
        material: new Cesium.ColorMaterialProperty(createColor(props.pointColor, 0.4)),
        ...options
      }
    });

    // 🔮 绑定 WKT 字符串和级联删除实体，支持极致精准的点击删除
    if (polygonEntity) {
      (polygonEntity as any).wktString = wkt;
      (polygonEntity as any).relatedEntity = polylineEntity;
    }
    if (polylineEntity) {
      (polylineEntity as any).wktString = wkt;
      (polylineEntity as any).relatedEntity = polygonEntity;
    }
  });
  
  // 批量设置后，自动缩放至图层全貌 (垂直俯视)
  if (fly && runtimeState.value) {
    const v = runtimeState.value.viewer;
    console.log('[CesiumMap] Zooming to drawDataSource');
    v.zoomTo(
      runtimeState.value.drawDataSource,
      new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
    ).then((success) => {
      console.log('[CesiumMap] Zoom finished, success:', success);
      if (success) {
        // 俯冲
        v.camera.zoomIn(v.camera.positionCartographic.height * 0.5);
      }
    });
  }
};



/** 内部辅助：解析并添加 WKT 线条 */
const _addWktLine = (wkt: string, options?: any, fly = true) => {
  if (!runtimeState.value) return;
  const coords = parseWktToCoords(wkt) as number[][];
  if (coords.length < 2) return;

  const flatCoords = coords.flat();
  const entity = runtimeState.value!.drawDataSource.entities.add({
    polyline: {
      positions: Cesium.Cartesian3.fromDegreesArray(flatCoords),
      width: 4,
      material: createColor(props.pointColor, 1.0),
      clampToGround: true,
      ...options
    }
  });
  if (entity) {
    (entity as any).wktString = wkt;
  }

  if (fly && runtimeState.value) {
    runtimeState.value.viewer.zoomTo(
      runtimeState.value.drawDataSource,
      new Cesium.HeadingPitchRange(0, Cesium.Math.toRadians(-90))
    );
  }
};

defineExpose({
  getViewer: () => runtimeState.value?.viewer,
  
  /** 批量设置标点（会清空之前的所有业务标点） */
  setMarkers: (list: { lng: number; lat: number; height?: number }[]) => {
    clearMarkerLayer();
    list.forEach(item => _addMarker(item));
  },

  /** 批量设置 WKT 区域（会清空之前手动绘制的所有区域） */
  setWktPolygons: (wkts: string[]) => {
    clearDrawLayer();
    wkts.forEach(wkt => _addWktPolygon(wkt));
  },

  /** 批量设置 WKT 线条 */
  setWktLines: (wkts: string[]) => {
    clearDrawLayer();
    wkts.forEach(wkt => _addWktLine(wkt));
  },

  /** 添加单个标点 (不清理原有) */
  addMarker: _addMarker,

  /** 添加单个 WKT (不清理原有) */
  addWktPolygon: _addWktPolygon,

  /** 添加单个 WKT 线条 (不清理原有) */
  addWktLine: _addWktLine,

  flyTo: internalFlyTo,
  
  /** 完全清理地图上除了底图和行政边界外的所有内容 */
  clearAll: () => {
    clearMarkerLayer();
    clearDrawLayer();
    clearTemporaryDrawings();
    triggerRepaint();
  },

  clearMarkerLayer,
  clearDrawLayer,
  clearTemporaryDrawings
});
</script>

<style scoped lang="scss">
.cesium-map-wrapper {
  width: 100%;
  height: 100%;
  position: relative;
  overflow: hidden;
  background: linear-gradient(180deg, #0f2340 0%, #08111f 100%);
}
.cesium-map-container {
  width: 100%;
  height: 100%;
}

.map-toolbar-container {
  position: absolute;
  top: 20px;
  right: 20px;
  z-index: 100;
  height: 36px;
  background: rgba(15, 35, 64, 0.65);
  backdrop-filter: blur(10px);
  border: 1px solid rgba(0, 255, 255, 0.25);
  border-radius: 6px;
  padding: 0 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.5);

  .mr-2 {
    margin-right: 10px;
  }

  // 统一垂直居中方案
  :deep(.el-input),
  :deep(.el-button-group) {
    display: flex;
    align-items: center;
    justify-content: center;
    height: 26px;
  }

  :deep(.el-input) {
    .el-input__wrapper {
      height: 26px;
      padding: 0 8px;
      line-height: normal;
      box-shadow: 0 0 0 1px rgba(0, 255, 255, 0.2) inset;
      background: rgba(15, 35, 64, 0.4);
      border-radius: 4px 0 0 4px;
      .el-input__inner {
        color: #fff;
        height: 26px;
        line-height: 26px;
        font-size: 13px;
        &::placeholder {
          color: rgba(255, 255, 255, 0.3);
        }
      }
    }

    .el-input-group__append {
      background: rgba(0, 255, 255, 0.1);
      box-shadow: 0 0 0 1px rgba(0, 255, 255, 0.2) inset;
      border: none;
      padding: 0 10px;
      height: 26px;
      min-width: 32px;
      display: flex;
      align-items: center;
      justify-content: center;
      border-radius: 0 4px 4px 0;
      
      .el-button {
        border: none;
        background: transparent !important;
        margin: 0;
        padding: 0;
        height: 100%;
        width: 100%;
        display: flex;
        align-items: center;
        justify-content: center;
        color: #00ffff;
        
        .el-icon {
          font-size: 16px;
        }
      }
    }
  }

  :deep(.el-button) {
    height: 26px;
    border: none;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 0 10px;
    
    .el-icon {
      font-size: 15px;
      margin: 0;
    }
  }
}
</style>
