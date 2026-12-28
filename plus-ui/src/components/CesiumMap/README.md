# CesiumMap 3D 地图组件

`CesiumMap` 是基于 Cesium 封装的 Vue3 高级业务组件，专为工业园区、安全监测等 3D 可视化场景设计。它集成了分层数据管理、WKT 原生支持、表单双向绑定及行政边界自动加载等核心功能。

## 🚀 核心特性

- **分层管理**：内置 `boundary-layer`、`draw-layer`、`marker-layer` 三层独立数据源。
- **WKT 支持**：原生支持 `POINT`、`POLYGON`、`MULTIPOLYGON` 格式的解析与反显。
- **表单联动**：支持 `v-model:point` 和 `v-model:polygon`，无缝接入 Element Plus 等表单框架。
- **自动回显**：改变绑定值时，地图自动重绘并飞行定位至目标点位。
- **科技感皮肤**：预设深色工业风场景配置，屏蔽杂乱大气层元素。

---

## 🛠️ 属性 (Props)

| 参数 | 说明 | 类型 | 默认值 |
| --- | --- | --- | --- |
| `drawMode` | 交互模式：`view` (浏览), `point` (画点), `polygon` (划区) | `string` | `'view'` |
| `pointColor` | 标绘内容的颜色（支持 CSS 颜色字符串） | `string` | `'#00ffff'` |
| `showLabels` | 是否显示路网、地名等标注图层 | `boolean` | `true` |
| `v-model:point` | 绑定已选点的 WKT 字符串 | `string` | `''` |
| `v-model:polygon` | 绑定已选区域的 WKT 字符串 | `string` | `''` |
| `options` | 透传给 Cesium 原生的构造参数 | `object` | `{}` |

---

## 📅 事件 (Emits)

| 事件名 | 说明 | 回调参数 |
| --- | --- | --- |
| `@ready` | 地图初始化完成 | `(viewer: Cesium.Viewer) => void` |
| `@draw-point` | 手动选点完成 | `(data: PointResult) => void` |
| `@draw-polygon` | 手动划区完成 | `(data: PolygonResult) => void` |

---

## 🔧 暴露方法 (Exposed)

通过 `ref` 调用：

| 方法名 | 说明 | 参数 |
| --- | --- | --- |
| `setMarkers` | **批量覆盖**点位层 | `(list: Array<{lng, lat, height?}>) => void` |
| `setWktPolygons` | **批量覆盖**区域层 | `(wkts: string[]) => void` |
| `addMarker` | 追加单个点位 | `(pos: {lng, lat, height?}) => void` |
| `addWktPolygon` | 追加单个 WKT 区域 | `(wkt: string, options?: any) => void` |
| `flyTo` | 相机定位 | `(lng, lat, height?) => void` |
| `clearAll` | 清理手动标绘的内容 | `() => void` |
| `getViewer` | 获取原始 Cesium Viewer 实例 | `() => Cesium.Viewer` |

---

## 💡 代码示例

### 1. 基础展示与批量标点
```vue
<CesiumMap ref="mapRef" />

<script setup>
const mapRef = ref();
const loadData = () => {
  const points = [{ lng: 116.3, lat: 39.9 }, { lng: 116.4, lat: 39.9 }];
  mapRef.value.setMarkers(points);
};
</script>
```

### 2. 表单中的选点与回显
```vue
<template>
  <el-form :model="form">
    <el-form-item label="坐标位置">
      <CesiumMap 
        drawMode="point" 
        v-model:point="form.locationWkt" 
      />
    </el-form-item>
  </el-form>
</template>

<script setup>
const form = reactive({
  locationWkt: 'POINT(117.5 38.3)' // 组件挂载后会自动定位到这里
});
</script>
```

### 3. 加载多个不连续区域
```ts
const wkts = [
  "POLYGON((117.5 38.3, 117.6 38.3, 117.6 38.4, 117.5 38.4, 117.5 38.3))",
  "MULTIPOLYGON(((...)))"
];
mapRef.value.setWktPolygons(wkts);
```

---

## 🌍 环境变量配置
组件会优先从 `.env` 文件读取以下配置：
- `VITE_APP_GIS_TOKEN_TIANDITU`: 天地图秘钥
- `VITE_APP_GIS_MAP_CENTER`: 初始中心点如 `117.5,38.3`
- `VITE_APP_GIS_MAP_ZOOM`: 初始缩放高度如 `8000`
- `VITE_APP_API_OPENGIS_PATH`: 边界数据 API 基础路径
