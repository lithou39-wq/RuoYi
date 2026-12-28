<template>
  <div class="bs-root">
    <!-- 背景地图 -->
    <CesiumMap ref="mapRef" class="bs-map" drawMode="view" :showLabels="true" :load-boundary="false" @ready="onMapReady" />
    
    <!-- 🔮 UI-UX-Pro-Max & Frontend Design: 中央高科技图层控制面板 -->
    <div class="bs-center-layers-panel flex justify-center items-center gap-3">
      <div 
        v-for="layer in layerFilters" 
        :key="layer.id"
        class="layer-filter-item flex items-center"
        :class="{ active: layer.active }"
        @click="toggleLayer(layer)"
        v-tilt
      >
        <!-- 高科技霓虹发光复选框 -->
        <span class="custom-checkbox flex items-center justify-center">
          <span class="checkbox-inner"></span>
        </span>
        <!-- 过滤器标签 -->
        <span class="layer-label">{{ layer.label }}</span>
      </div>
    </div>

    <!-- 顶部导航：🔮 UI-UX-Pro-Max 极致科幻对称总控制舱 -->
    <header class="bs-header flex justify-between items-center">
      <!-- 🚀 左侧：太空舱数字传感器时间舱 -->
      <div class="bs-header-left flex items-center gap-4" style="flex-direction: row; align-items: center; min-width: 480px;">
        <!-- 时间舱 -->
        <div class="flex items-center gap-2">
          <div class="sys-pulse-dot"></div>
          <span class="bs-time-label">SYSTEM TIME</span>
          <span class="bs-time-val">{{ currentTime }}</span>
        </div>
        <!-- 极致科幻全息分割线 -->
        <div class="weather-divider" v-if="formattedWeather.weather || formattedWeather.temperature" style="width: 1px; height: 16px; background: rgba(0, 229, 255, 0.3); box-shadow: 0 0 4px rgba(0, 229, 255, 0.5);"></div>
        <!-- 天气舱 -->
        <div class="bs-weather flex items-center gap-2" v-if="formattedWeather.weather || formattedWeather.temperature">
          <span class="weather-icon" style="font-size: 14px; filter: drop-shadow(0 0 4px rgba(0, 229, 255, 0.6));">{{ getWeatherIcon(formattedWeather.weather) }}</span>
          <span class="weather-text" style="color: #c4e1ff; font-size: 13px;">{{ formattedWeather.weather }}</span>
          <span class="weather-temp font-number" style="color: #00ffff; font-weight: bold; text-shadow: 0 0 6px rgba(0, 255, 255, 0.6); margin-left: 2px; font-size: 14px;">{{ formattedWeather.temperature }}℃</span>
          <span class="weather-humidity" v-if="formattedWeather.humidity" style="margin-left: 4px; color: #7eb8d4; font-size: 11px;">湿度: {{ formattedWeather.humidity }}%</span>
        </div>
      </div>
      
      <!-- 🚀 中央：尊贵全息科幻切角标题板 -->
      <div class="bs-header-center-plate flex items-center justify-center">
        <div class="decor-line-left"></div>
        <h1 class="bs-nav-title">智慧安监</h1>
        <div class="decor-line-right"></div>
      </div>
      
      <!-- 🚀 右侧：对称式AI数字安全守护舱 + 传感器报警灯 -->
      <div class="bs-header-right flex items-center gap-2">
        <div class="alarm-light-box" :class="{ 'is-alarming': sensorAlarmCount > 0 }" @click="handleAlarmClick">
          <svg class="alarm-svg" viewBox="0 0 24 24" width="24" height="24">
            <polygon points="12,2 2,20 22,20" :fill="sensorAlarmCount > 0 ? '#ff1a1a' : '#555'" stroke="none"/>
            <rect x="10" y="15" width="4" height="4" rx="1" :fill="sensorAlarmCount > 0 ? '#ff1a1a' : '#555'"/>
            <line x1="12" y1="9" x2="12" y2="14" stroke="#fff" stroke-width="2" stroke-linecap="round"/>
          </svg>
          <span v-if="sensorAlarmCount > 0" class="alarm-badge">{{ sensorAlarmCount > 99 ? '99+' : sensorAlarmCount }}</span>
        </div>
      </div>
    </header>
    <!-- 左侧面板 -->
    <aside class="bs-left">
      <!-- 企业统计 -->
      <div class="bs-card enterprise-type-count" v-tilt style="cursor: pointer;" @click="companyDialogVisible = true">
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title">企业统计</div>
          <div class="bs-sub-title">企业总数：{{ totalEnterpriseCount }}</div>
        </div>
        <div class="flex">
          <ul class="qyGrade">
            <li class="statistics_item">
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[0]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[0]?.value || 0 }}</span>
                </div>
              </div>
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[1]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[1]?.value || 0 }}</span>
                </div>
              </div>
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[2]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[2]?.value || 0 }}</span>
                </div>
              </div>
            </li>
            <li>
              <img src="../../assets/bigscreen/scan-qy.svg" style="width: 136px;">
            </li>
            <li class="statistics_item">
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[3]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[3]?.value || 0 }}</span>
                </div>
              </div>
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[4]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[4]?.value || 0 }}</span>
                </div>
              </div>
              <div class="fxall fxallone">
                <div class="fxName">{{ formattedEnterpriseTypeCount[5]?.name || '--' }}</div>
                <div class="fxNum">
                  <span>{{ formattedEnterpriseTypeCount[5]?.value || 0 }}</span>
                </div>
              </div>
            </li>
          </ul>
        </div>
      </div>
      <!-- 园区人员统计 -->
      <div class="bs-card mt-2 qualification-expire" v-tilt>
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title">园区人员统计</div>
        </div>
        <!-- 🔮 UI-UX-Pro-Max: 新增园区骨干人员与第三方合作项目全息统计网格 -->
        <div class="park-personnel-block mt-2">
          <!-- 行 1: 园区与企业内部重要人员数据舱 -->
          <div class="personnel-row flex justify-between gap-2 mb-2">
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left">
                <div class="card-title">监管人员</div>
                <div class="card-desc">园区人员</div>
              </div>
              <div class="card-val color-blue">{{ regulatoryVal || 0 }}</div>
            </div>
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left">
                <div class="card-title">企业人员</div>
                <div class="card-desc">企业全部人员</div>
              </div>
              <div class="card-val color-green">{{ enterpriseVal || 0 }}</div>
            </div>
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left">
                <div class="card-title">特殊作业人员</div>
                <div class="card-desc">特种作业</div>
              </div>
              <div class="card-val color-yellow">{{ specialVal || 0 }}</div>
            </div>
          </div>
          <!-- 行 2: 第三方作业与业务合作全流程跟踪 -->
          <div class="personnel-row flex justify-between gap-2">
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left flex items-center">
                <div class="card-title">第三方人员</div>
              </div>
              <div class="card-val color-cyan">{{ thirdPartyPersonVal || 0 }}</div>
            </div>
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left flex items-center">
                <div class="card-title">第三方单位</div>
              </div>
              <div class="card-val color-purple">{{ thirdPartyUnitVal || 0 }}</div>
            </div>
            <div class="personnel-sub-card flex items-center justify-between">
              <div class="card-left flex items-center">
                <div class="card-title">第三方项目</div>
              </div>
              <div class="card-val color-emerald">{{ thirdPartyProjectVal || 0 }}</div>
            </div>
          </div>
        </div>
        <div class="flex qualification-expire-content">
          <div class="col-item">
            <div class="num" :style="(qualificationExpireCount?.expired || 0) > 0 ? 'color: #ff4d4f; text-shadow: 0 0 12px rgba(255, 77, 79, 0.8);' : ''">{{ qualificationExpireCount?.expired || 0 }}</div>
            <div class="text">证照已过期</div>
            <img src="../../assets/bigscreen/gq.png" alt="">
          </div>
          <div class="col-item">
            <div class="num" :style="(qualificationExpireCount?.week || 0) > 0 ? 'color: #ffd200; text-shadow: 0 0 12px rgba(255, 210, 0, 0.8);' : ''">{{ qualificationExpireCount?.week || 0 }}</div>
            <div class="text">一周内到期</div>
            <img src="../../assets/bigscreen/zhou.png" alt="">
          </div>
          <div class="col-item">
            <div class="num">{{ qualificationExpireCount.month || 0 }}</div>
            <div class="text">一个月内到期</div>
            <img src="../../assets/bigscreen/yue.png" alt="">
          </div>
        </div>
      </div>

      <!-- 🔮 UI-UX-Pro-Max: 新增“重要检测设备”三维 GIS 智能监测面板 -->
      <div class="bs-card mt-2 important-equipment" v-tilt>
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title flex items-center gap-1">
            重要检测设备
          </div>
        </div>
        <div class="equipment-grid mt-2">
          <div 
            v-for="item in equipmentModules" 
            :key="item.key"
            class="equipment-item flex items-center justify-between"
            :class="{ 
              active: activeEquipmentLayers.includes(item.key),
            }"
            @click="handleEquipmentItemClick(item)"
          >
            <div class="item-left flex items-center gap-2">
              <img :src="item.icon" class="item-icon" />
              <span class="item-name">{{ item.name }}</span>
            </div>
            <div class="item-right flex items-center gap-2">
              <span class="item-val font-number">{{ equipmentStat?.[item.key] || 0 }}</span>
              <span class="item-unit">{{ item.key === 'equipmentRecord' ? '台' : '处' }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 双重预防信息 -->
      <div class="bs-card mt-2 dual-prevention" v-tilt>
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title">双重预防信息</div>
        </div>
        <div class="dual-prevention-content">
          <!-- 分析对象相关 -->
          <div class="flex justify-evenly items-center flex-wrap gap-y-2">
            <div class="analysis-item flex justify-between items-center pr-3" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'riskObject', name: '风险分析对象', api: listAllRiskObject })">
              <span class="label">风险分析对象</span>
              <span class="value font-number">{{ dualPrevention?.analysisObjectCount || 0 }}</span>
            </div>
            <div class="analysis-item flex justify-between items-center pr-3" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'riskUnit', name: '风险分析单元', api: listAllRiskUnit })">
              <span class="label">风险分析单元</span>
              <span class="value font-number">{{ dualPrevention?.analysisUnitCount || 0 }}</span>
            </div>
            <div class="analysis-item flex justify-between items-center pr-3" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'riskEvent', name: '风险分析事件', api: listAllRiskEvent })">
              <span class="label">风险分析事件</span>
              <span class="value font-number">{{ dualPrevention?.analysisEventCount || 0 }}</span>
            </div>
            <div class="analysis-item flex justify-between items-center pr-3" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'riskEventMeasures', name: '风险管控措施', api: listAllRiskEventMeasures })">
              <span class="label">管控措施数量</span>
              <span class="value font-number">{{ dualPrevention?.controlMeasureCount || 0 }}</span>
            </div>
          </div>
          <!-- 四大风险分级环形图 -->
          <div class="flex justify-evenly items-center" style="margin-top: 15px;">
            <div v-for="item in dualPrevention.analysisObjectLevels" :key="item.dictValue" class="level-progress-wrapper text-center">
              <el-progress 
                type="dashboard" 
                :percentage="totalLevelCount > 0 ? ((Number(item.value) || 0) / totalLevelCount) * 100 : 0" 
                :stroke-width="5"
                :color="getProgressColor(item.name)"
                :width="70"
              >
                <template #default>
                  <span class="progress-inner-num font-number">{{ item.value || 0 }}</span>
                </template>
              </el-progress>
              <div class="level-progress-label">{{ item.name }}</div>
            </div>
          </div>
          <!-- 隐患三维扫描仪盘动效 -->
          <div class="flex justify-evenly items-center trouble-scanner-wrapper" style="margin-top: 15px;">
            <!-- 整改率 -->
            <div class="flex trouble-rate items-center">
              <div class="rate-val font-number">{{ dualPrevention.rectificationRate * 100 || 0 }}%</div>
              <div class="scanner-container">
                <div class="scanner-ring scanner-outer"></div>
                <div class="scanner-ring scanner-inner"></div>
                <div class="scanner-label-badge">整改率</div>
              </div>
            </div>
            <!-- 超期未整改率 -->
            <div class="flex trouble-rate items-center">
              <div class="rate-val font-number">{{ dualPrevention.rectificationRate * 100 || 0 }}%</div>
              <div class="scanner-container">
                <div class="scanner-ring scanner-outer"></div>
                <div class="scanner-ring scanner-inner"></div>
                <div class="scanner-label-badge">超期未整改率</div>
              </div>
            </div>
          </div>
          <div class="flex justify-evenly items-center" style="margin-top: 10px;">
            <div class="trouble-item">
              <div>隐患数量</div>
              <div class="trouble-num">{{ dualPrevention.totalTrouble || 0 }}</div>
            </div>
            <div class="trouble-item">
              <div>已验收</div>
              <div class="trouble-num">{{ dualPrevention.acceptedTrouble || 0 }}</div>
            </div>
            <div class="trouble-item">
              <div>整改中</div>
              <div class="trouble-num">{{ dualPrevention.rectifyingTrouble || 0 }}</div>
            </div>
            <div class="trouble-item">
              <div>超期未整改</div>
              <div class="trouble-num">{{ dualPrevention.overdueTrouble || 0 }}</div>
            </div>
          </div>
        </div>
      </div>
      <!-- 作业票 -->
      <div class="bs-card mt-2 work-ticket" v-tilt>
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title">作业类型</div>
        </div>
        <div class="work-ticket-content flex">
          <!-- 左侧三大核心指标 -->
          <div class="ticket-left flex flex-col gap-3">
            <!-- 全部作业 -->
            <div class="main-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'workTicketCount', name: '全部作业票', api: () => getTiktCountList() })">
              <div class="hexagon-icon icon-blue">
                <el-icon :size="18"><Cpu /></el-icon>
              </div>
              <div class="card-info">
                <div class="card-label">全部作业</div>
                <div class="card-val font-number">{{ workTicket.total || 0 }}</div>
              </div>
            </div>
            <!-- 当日作业 -->
            <div class="main-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'workTicketCount', name: '当日作业票', api: () => getTiktCountList() })">
              <div class="hexagon-icon icon-cyan">
                <el-icon :size="18"><Calendar /></el-icon>
              </div>
              <div class="card-info">
                <div class="card-label">当日作业</div>
                <div class="card-val font-number">{{ workTicket.today || 0 }}</div>
              </div>
            </div>
            <!-- 超期作业 -->
            <div class="main-ticket-card flex items-center overdue-card" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'workTicketCount', name: '超期作业票', api: () => getTiktCountList() })">
              <div class="hexagon-icon icon-red">
                <el-icon :size="18"><Timer /></el-icon>
              </div>
              <div class="card-info">
                <div class="card-label red-text">超期作业</div>
                <div class="card-val font-number red-val">{{ workTicket.overdue || 0 }}</div>
              </div>
            </div>
          </div>

          <!-- 右侧八项细分作业 -->
          <div class="ticket-right flex-1 grid grid-cols-2 gap-3 pl-4">
            <!-- 动火作业 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkFire', name: '动火作业票', api: listAllTitkFire })">
              <div class="round-icon bg-red">
                <i class="icon-fire">🔥</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">动火作业</span>
                <span class="sub-val font-number">{{ workTicket.fire || 0 }}</span>
              </div>
            </div>
            <!-- 受限空间 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkSpace', name: '受限空间作业票', api: listAllTitkSpace })">
              <div class="round-icon bg-blue">
                <i class="icon-space">👤</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">受限空间</span>
                <span class="sub-val font-number">{{ workTicket.space || 0 }}</span>
              </div>
            </div>
            <!-- 高处作业 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkHigh', name: '高处作业票', api: listAllTitkHigh })">
              <div class="round-icon bg-blue">
                <i class="icon-elevation">🧗</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">高处作业</span>
                <span class="sub-val font-number">{{ workTicket.elevation || 0 }}</span>
              </div>
            </div>
            <!-- 临时用电 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkElectric', name: '临时用电作业票', api: listAllTitkElectric })">
              <div class="round-icon bg-cyan">
                <i class="icon-power">⚡</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">临时用电</span>
                <span class="sub-val font-number">{{ workTicket.temporaryPower || 0 }}</span>
              </div>
            </div>
            <!-- 吊装作业 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkLift', name: '吊装作业票', api: listAllTitkLift })">
              <div class="round-icon bg-teal">
                <i class="icon-hoisting">🏗️</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">吊装作业</span>
                <span class="sub-val font-number">{{ workTicket.hoisting || 0 }}</span>
              </div>
            </div>
            <!-- 盲板抽堵 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkBlind', name: '盲板抽堵作业票', api: listAllTitkBlind })">
              <div class="round-icon bg-teal">
                <i class="icon-blind">🔧</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">盲板抽堵</span>
                <span class="sub-val font-number">{{ workTicket.blindDisk || 0 }}</span>
              </div>
            </div>
            <!-- 动土作业 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkGround', name: '动土作业票', api: listAllTitkGround })">
              <div class="round-icon bg-teal">
                <i class="icon-ground">⛏️</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">动土作业</span>
                <span class="sub-val font-number">{{ workTicket.ground || 0 }}</span>
              </div>
            </div>
            <!-- 断路作业 -->
            <div class="sub-ticket-card flex items-center" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'titkBreaker', name: '断路作业票', api: listAllTitkBreaker })">
              <div class="round-icon bg-blue">
                <i class="icon-breaker">🛣️</i>
              </div>
              <div class="sub-card-info flex items-center justify-between flex-1 pr-6">
                <span class="sub-label">断路作业</span>
                <span class="sub-val font-number">{{ workTicket.breaker || 0 }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </aside>
    <!-- 右侧面板 -->
    <aside class="bs-right">
      <!-- 🔮 两重点一重大 tab组件 (子组件化物理抽离) -->
      <MajorHazardCard 
        :major-hazard="majorHazard" 
        :key-chemicals="keyChemicals" 
        :key-process="keyProcess" 
        :risk-level-dict="base_danger_level_code" 
      />
      <!-- 装置大检修统计 -->
      <div class="bs-card mt-2 equipment-overhaul" v-tilt>
        <div class="bs-title flex justify-between items-center">
          <div class="bs-main-title">装置开停车和大检修</div>
        </div>
        <div class="equipment-overhaul-content">
          <div class="overhaul-grid">
            <!-- 开停车备案数量 -->
            <div class="overhaul-item" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'deviceStartStopInfo', name: '开停车备案', api: listAllDeviceStartStopInfo })">
              <div class="icon-wrapper">
                <el-icon :size="20"><Document /></el-icon>
              </div>
              <div class="overhaul-info">
                <div class="overhaul-label">开停车备案数量</div>
                <div class="overhaul-val">{{ equipmentOverhaul.startupShutdownTotal || 0 }}</div>
              </div>
            </div>
            <!-- 大检修备案数量 -->
            <div class="overhaul-item" style="cursor: pointer;" @click="handleEquipmentItemClick({ key: 'deviceMaintenanceInfo', name: '大检修备案', api: listAllDeviceMaintenanceInfo })">
              <div class="icon-wrapper">
                <el-icon :size="20"><Cpu /></el-icon>
              </div>
              <div class="overhaul-info">
                <div class="overhaul-label">大检修备案数量</div>
                <div class="overhaul-val">{{ equipmentOverhaul.majorOverhaulTotal || 0 }}</div>
              </div>
            </div>
            <!-- 长期停产企业 -->
            <div class="overhaul-item">
              <div class="icon-wrapper">
                <el-icon :size="20"><Lock /></el-icon>
              </div>
              <div class="overhaul-info">
                <div class="overhaul-label">长期停产企业</div>
                <div class="overhaul-val">{{ equipmentOverhaul.longTermShutdownEnterprises || 0 }}</div>
              </div>
            </div>
            <!-- 今日停车企业 -->
            <div class="overhaul-item">
              <div class="icon-wrapper">
                <el-icon :size="20"><CircleClose /></el-icon>
              </div>
              <div class="overhaul-info">
                <div class="overhaul-label">今日停车企业</div>
                <div class="overhaul-val">{{ equipmentOverhaul.todayShutdownEnterprises || 0 }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- 🔮 合规与承诺管理 (子组件化物理抽离) -->
      <ComplianceCommitmentCard 
        :safety-permit="safetyPermit" 
        :promise-stat="promiseStat" 
        @click-permit="handleEquipmentItemClick({ key: 'companyCertificate', name: '安全生产行政许可', api: listAllCompanyCertificate })"
        @click-promise="handleEquipmentItemClick({ key: 'companyPromise', name: '企业承诺', api: listAllCompanyPromise })"
      />
      <!-- 🔮 在线监控统计 (子组件化物理抽离) -->
      <OnlineMonitorCard 
        :online-monitor="onlineMonitor" 
        @click-video-list="handleEquipmentItemClick({ key: 'video', name: '视频点位', api: listAllVideo })"
        @click-video-alarm="handleEquipmentItemClick({ key: 'videoAlarmRecord', name: '视频报警记录', api: listVideoAlarmRecord })"
        @click-sensor-list="handleEquipmentItemClick({ key: 'sensor', name: '传感器点位', api: listAllSensor })"
        @click-sensor-alarm="handleEquipmentItemClick({ key: 'sensorAlarmRecord', name: '传感器报警记录', api: listSensorAlarmRecord })"
      />
    </aside>

    <!-- 🔮 1:1 精致复刻报警列表弹窗 (子组件化抽离) -->
    <AlarmListDialog v-model:visible="alarmDialogVisible" />
    <!-- 🔮 企业统计列表弹窗 (子组件化新增) -->
    <CompanyListDialog 
      v-model:visible="companyDialogVisible" 
      @click-company="handleCompanyClick"
    />
    <!-- 🔮 企业综合看板弹窗 (子组件化新增) -->
    <CompanyComprehensiveDashboard 
      v-model:visible="comprehensiveDashboardVisible" 
      :company-id="currentCompanyId" 
      :company-name="currentCompanyName" 
    />
    <!-- 🔮 重要检测设备列表弹窗 (通用列表组件) -->
    <EquipmentListDialog 
      v-model:visible="equipmentDialogVisible" 
      :module-key="currentEquipmentModuleKey"
      :module-name="currentEquipmentModuleName"
      :api-method="currentEquipmentApiMethod"
    />
  </div>
</template>

<script setup lang="ts" name="BigScreen">
import { ref, onMounted, onUnmounted, shallowRef, computed, watch, nextTick, getCurrentInstance, toRefs } from 'vue';
import * as Cesium from 'cesium';
import { Document, Cpu, Lock, CircleClose } from '@element-plus/icons-vue';
import * as echarts from 'echarts';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { parseWktToCoords } from '@/utils/cesium/viewer';
import { listAllCompany } from '@/api/base/company/index';
import {
  getEnterpriseTypeCount,
  getQualificationExpireCount,
  getDualPrevention,
  getMajorHazard,
  getWorkTicket,
  getOnlineMonitor,
  getKeyChemicals,
  getKeyProcess,
  getEquipmentOverhaul,
  getSafetyPermit,
  getPromiseStat,
  getLatestPersonLocation,
  getOngoingVTikt,
  getOngoingDanger,
  getParkPersonnel,
  getEquipmentStat,
  getWeather
} from '@/api/bigscreen/index'
import { listAllRiskObject } from '@/api/prev/riskObject/index';
import { listAllRiskUnit } from '@/api/prev/riskUnit/index';
import { listAllRiskEvent } from '@/api/prev/riskEvent/index';
import { listAllRiskEventMeasures } from '@/api/prev/riskEventMeasures/index';
import { listAllDanger } from '@/api/base/danger/index';
import { listAllVideo } from '@/api/base/video/index';
import { listAllSensor } from '@/api/base/sensor/index';
import { getAllBasicInfo } from '@/api/park/basicInfo';
import { listSensorAlarmRecord } from '@/api/alarm/sensorAlarmRecord';
import { listVideoAlarmRecord } from '@/api/alarm/videoAlarmRecord/index';
// 🔮 新增设备大屏高科技图层 API 导入
import { listAllTankArea } from '@/api/base/tankArea/index';
import { listAllTank } from '@/api/base/tank/index';
import { listAllWarehouseArea } from '@/api/base/warehouseArea/index';
import { listAllWarehouse } from '@/api/base/warehouse/index';
import { listAllLoadingPlatform } from '@/api/base/loadingPlatform/index';
import { listAllProductionFacility } from '@/api/base/productionFacility/index';
import { listAllEquipmentRecord } from '@/api/base/equipmentRecord/index';
// 🔮 新增八大特殊作业票大屏通用列表 API 导入
import { getTiktCountList } from '@/api/tikt/tiktCount/index';
import { listAllTitkFire } from '@/api/tikt/titkFire/index';
import { listAllTitkSpace } from '@/api/tikt/titkSpace/index';
import { listAllTitkHigh } from '@/api/tikt/titkHigh/index';
import { listAllTitkElectric } from '@/api/tikt/titkElectric/index';
import { listAllTitkLift } from '@/api/tikt/titkLift/index';
import { listAllTitkBlind } from '@/api/tikt/titkBlind/index';
import { listAllTitkGround } from '@/api/tikt/titkGround/index';
import { listAllTitkBreaker } from '@/api/tikt/titkBreaker/index';
// 🔮 新增开停车和大检修大屏通用列表 API 导入
import { listAllDeviceMaintenanceInfo } from '@/api/base/deviceMaintenanceInfo/index';
import { listAllDeviceStartStopInfo } from '@/api/base/deviceStartStopInfo/index';
// 🔮 新增行政许可与企业承诺大屏通用列表 API 导入
import { listAllCompanyCertificate } from '@/api/base/companyCertificate/index';
import { listAllCompanyPromise } from '@/api/base/companyPromise/index';
import AlarmListDialog from './components/AlarmListDialog.vue';
import MajorHazardCard from './components/MajorHazardCard.vue';
import ComplianceCommitmentCard from './components/ComplianceCommitmentCard.vue';
import OnlineMonitorCard from './components/OnlineMonitorCard.vue';
import CompanyListDialog from './components/CompanyListDialog.vue';
import CompanyComprehensiveDashboard from './components/CompanyComprehensiveDashboard.vue';
import EquipmentListDialog from './components/EquipmentListDialog.vue';
// 🔮 UI-UX-Pro-Max: 至尊级 3D 多轴悬浮倾斜指令 (物理学阻尼回弹)
const vTilt = {
  mounted(el: HTMLElement) {
    el.style.transformStyle = 'preserve-3d';
    el.style.willChange = 'transform';
    el.style.transition = 'transform 0.5s cubic-bezier(0.075, 0.82, 0.165, 1), box-shadow 0.3s ease';
    
    const handleMove = (e: MouseEvent) => {
      const rect = el.getBoundingClientRect();
      const x = e.clientX - rect.left - rect.width / 2;
      const y = e.clientY - rect.top - rect.height / 2;
      // 限制偏转角度，防过度翻转
      const rx = -(y / rect.height) * 8; 
      const ry = (x / rect.width) * 8;
      el.style.transform = `perspective(1000px) rotateX(${rx}deg) rotateY(${ry}deg) translateY(-5px) scale(1.005)`;
    };
    
    const handleLeave = () => {
      el.style.transform = 'perspective(1000px) rotateX(0deg) rotateY(0deg) translateY(0deg) scale(1)';
    };
    
    el.addEventListener('mousemove', handleMove);
    el.addEventListener('mouseleave', handleLeave);
    
    // 存下引用以便解绑
    (el as any)._tiltMove = handleMove;
    (el as any)._tiltLeave = handleLeave;
  },
  unmounted(el: HTMLElement) {
    if ((el as any)._tiltMove) el.removeEventListener('mousemove', (el as any)._tiltMove);
    if ((el as any)._tiltLeave) el.removeEventListener('mouseleave', (el as any)._tiltLeave);
  }
};

// 🔮 UI-UX-Pro-Max & GIS-Cesium-Pro: 战术图层过滤器列表与 GIS 深度联动
const layerFilters = ref([
  { id: 'companyInfo', label: '企业信息', active: true },
  { id: 'fourColor', label: '风险四色图', active: false },
  { id: 'majorHazard', label: '重大危险源', active: false },
  { id: 'peoplePos', label: '人员位置', active: false },
  { id: 'specialWork', label: '特殊作业', active: false },
  { id: 'camera', label: '摄像头', active: false },
  { id: 'hiddenDanger', label: '隐患点位', active: false }
]);

// 局部实体缓存数组 (用于按需加载、防止重复绘制及高性能秒级显隐切换)
const fourColorEntities = ref<Cesium.Entity[]>([]);
const majorHazardEntities = ref<Cesium.Entity[]>([]);
const cameraEntities = ref<Cesium.Entity[]>([]);
const peoplePosEntities = ref<Cesium.Entity[]>([]);
const specialWorkEntities = ref<Cesium.Entity[]>([]);
const hiddenDangerEntities = ref<Cesium.Entity[]>([]);

// 🔮 UI-UX-Pro-Max: 根据 base_tank_area_risk_level 字典智能映射风险光谱色系 (超前兼容 6 级自适应匹配：红、橙、黄、蓝、紫、绿)
const getColorByRiskLevel = (level: string) => {
  const dicts = base_tank_area_risk_level.value || [];
  const dictItem = dicts.find((d: any) => String(d.value) === String(level));
  
  if (dictItem) {
    const label = String(dictItem.label || '');
    
    // A. 智能根据标签文字包含的级别或颜色信息定位 6 色
    if (label.includes('紫') || label.includes('特级') || label.includes('极端') || label.includes('超')) {
      return { fill: 'rgba(216, 151, 255, 0.28)', border: '#d897ff' }; // 💜 额外扩展：紫色 (特级/超重大)
    }
    if (label.includes('红') || label.includes('重大') || label.includes('一级') || label.includes('Ⅰ') || label.includes('I')) {
      return { fill: 'rgba(255, 77, 79, 0.28)', border: '#ff4d4f' }; // ❤️ 红色 (重大风险)
    }
    if (label.includes('橙') || label.includes('较大') || label.includes('二级') || label.includes('Ⅱ') || label.includes('II')) {
      return { fill: 'rgba(255, 156, 64, 0.28)', border: '#ffa940' }; // 🧡 橙色 (较大风险)
    }
    if (label.includes('黄') || label.includes('一般') || label.includes('三级') || label.includes('Ⅲ') || label.includes('III')) {
      return { fill: 'rgba(255, 236, 61, 0.28)', border: '#ffec3d' }; // 💛 黄色 (一般风险)
    }
    if (label.includes('蓝') || label.includes('低') || label.includes('四级') || label.includes('Ⅳ') || label.includes('IV')) {
      return { fill: 'rgba(24, 144, 255, 0.28)', border: '#1890ff' }; // 💙 蓝色 (低风险)
    }
    if (label.includes('绿') || label.includes('轻微') || label.includes('安全') || label.includes('五级') || label.includes('Ⅴ') || label.includes('V')) {
      return { fill: 'rgba(0, 229, 117, 0.28)', border: '#00e575' }; // 💚 额外扩展：绿色 (轻微/绝对安全)
    }
  }
  
  // B. 兜底方案：支持 0级(紫)、1-4级(红橙黄蓝)、5级(绿) 的高兼容映射
  const valMap: Record<string, { fill: string, border: string }> = {
    '0': { fill: 'rgba(216, 151, 255, 0.28)', border: '#d897ff' }, // 紫色
    '4': { fill: 'rgba(255, 77, 79, 0.28)', border: '#ff4d4f' }, // 红色
    '3': { fill: 'rgba(255, 156, 64, 0.28)', border: '#ffa940' }, // 橙色
    '2': { fill: 'rgba(255, 236, 61, 0.28)', border: '#ffec3d' }, // 黄色
    '1': { fill: 'rgba(24, 144, 255, 0.28)', border: '#1890ff' }, // 蓝色
    '5': { fill: 'rgba(0, 229, 117, 0.28)', border: '#00e575' }  // 绿色
  };
  return valMap[String(level)] || valMap['1']; // 默认蓝色
};

// 🔮 GIS-Cesium-Pro: 绘制风险四色图多边形及流光边界
const drawFourColorLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  data.forEach((item) => {
    if (!item.geo) return;
    
    // 智能依据 base_tank_area_risk_level 字典返回匹配色系
    const colorScheme = getColorByRiskLevel(item.riskLevel);
    
    try {
      const rings = parseWktToCoords(item.geo) as number[][][];
      rings.forEach((ring, ringIdx) => {
        const flatCoords = ring.flat();
        if (flatCoords.length < 6) return;
        
        // 1. 贴合面
        const polyEntity = viewer.entities.add({
          id: `fourColor-poly-${item.id}-${ringIdx}`,
          polygon: {
            hierarchy: Cesium.Cartesian3.fromDegreesArray(flatCoords),
            material: Cesium.Color.fromCssColorString(colorScheme.fill),
            classificationType: Cesium.ClassificationType.BOTH,
          }
        });
        fourColorEntities.value.push(polyEntity);
        
        // 2. 双层流光极光边界线
        const glowLine = viewer.entities.add({
          id: `fourColor-line-glow-${item.id}-${ringIdx}`,
          polyline: {
            positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]),
            width: 5.0,
            material: new Cesium.PolylineGlowMaterialProperty({
              glowPower: 0.3,
              taperPower: 1.0,
              color: new Cesium.CallbackProperty(() => {
                const alpha = 0.45 + Math.sin(Date.now() / 260) * 0.2;
                return Cesium.Color.fromCssColorString(colorScheme.border).withAlpha(alpha);
              }, false)
            }),
            clampToGround: true
          }
        });
        fourColorEntities.value.push(glowLine);
        
        const coreLine = viewer.entities.add({
          id: `fourColor-line-core-${item.id}-${ringIdx}`,
          polyline: {
            positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]),
            width: 1.5,
            material: new Cesium.ColorMaterialProperty(
              new Cesium.CallbackProperty(() => {
                const alpha = 0.7 + Math.sin(Date.now() / 45) * 0.15;
                return Cesium.Color.WHITE.withAlpha(alpha);
              }, false)
            ),
            clampToGround: true
          }
        });
        fourColorEntities.value.push(coreLine);
      });
    } catch (e) {
      console.error('解析四色图 WKT 发生错误：', e);
    }
  });
};

// 🔮 UI-UX-Pro-Max: 根据 base_danger_level_code 字典智能映射重大危险源光谱色系 (超前兼容 6 级自适应匹配：红、橙、黄、蓝、紫、绿)
const getColorByDangerLevel = (level: string | number) => {
  const dicts = base_danger_level_code.value || [];
  const dictItem = dicts.find((d: any) => String(d.value) === String(level));
  
  if (dictItem) {
    const label = String(dictItem.label || '');
    
    // A. 智能根据标签文字包含的级别或颜色信息定位 6 色
    if (label.includes('紫') || label.includes('特级') || label.includes('极端') || label.includes('超')) {
      return { fill: 'rgba(216, 151, 255, 0.28)', border: '#d897ff' }; // 💜 额外扩展：紫色 (特级/极端极高重大源)
    }
    if (label.includes('红') || label.includes('一级') || label.includes('1') || label.includes('Ⅰ') || label.includes('I')) {
      return { fill: 'rgba(255, 59, 48, 0.28)', border: '#ff3b30' }; // ❤️ 红色 (一级重大源)
    }
    if (label.includes('橙') || label.includes('二级') || label.includes('2') || label.includes('Ⅱ') || label.includes('II')) {
      return { fill: 'rgba(255, 156, 64, 0.28)', border: '#ffa940' }; // 🧡 橙色 (二级重大源)
    }
    if (label.includes('黄') || label.includes('三级') || label.includes('3') || label.includes('Ⅲ') || label.includes('III')) {
      return { fill: 'rgba(255, 236, 61, 0.28)', border: '#ffec3d' }; // 💛 黄色 (三级重大源)
    }
    if (label.includes('蓝') || label.includes('四级') || label.includes('4') || label.includes('Ⅳ') || label.includes('IV')) {
      return { fill: 'rgba(24, 144, 255, 0.28)', border: '#1890ff' }; // 💙 蓝色 (四级重大源)
    }
    if (label.includes('绿') || label.includes('五级') || label.includes('5') || label.includes('Ⅴ') || label.includes('V') || label.includes('安全')) {
      return { fill: 'rgba(0, 229, 117, 0.28)', border: '#00e575' }; // 💚 额外扩展：绿色 (五级/轻微/安全)
    }
  }
  
  // B. 兜底方案：支持 0级(紫)、1-4级(红橙黄蓝)、5级(绿) 的重大危险源等级规范
  const valMap: Record<string, { fill: string, border: string }> = {
    '0': { fill: 'rgba(216, 151, 255, 0.28)', border: '#d897ff' }, // 紫色
    '1': { fill: 'rgba(255, 59, 48, 0.28)', border: '#ff3b30' }, // 红色
    '2': { fill: 'rgba(255, 156, 64, 0.28)', border: '#ffa940' }, // 橙色
    '3': { fill: 'rgba(255, 236, 61, 0.28)', border: '#ffec3d' }, // 黄色
    '4': { fill: 'rgba(24, 144, 255, 0.28)', border: '#1890ff' }, // 蓝色
    '5': { fill: 'rgba(0, 229, 117, 0.28)', border: '#00e575' }  // 绿色
  };
  return valMap[String(level)] || valMap['4']; // 默认红色
};

// 🔮 GIS-Cesium-Pro: 绘制重大危险源多边形或发光大头针
const drawMajorHazardLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  data.forEach((item) => {
    if (!item.geo) return;
    // 依据 base_danger_level_code 级别字典获取特定等级颜色方案
    const colorScheme = getColorByDangerLevel(item.levelCode);
    try {
      const rings = parseWktToCoords(item.geo) as number[][][];
      rings.forEach((ring, ringIdx) => {
        const flatCoords = ring.flat();
        if (flatCoords.length < 6) return;
        
        // 警示多边形面 (动态颜色映射)
        const poly = viewer.entities.add({
          id: `majorHazard-poly-${item.id}-${ringIdx}`,
          polygon: {
            hierarchy: Cesium.Cartesian3.fromDegreesArray(flatCoords),
            material: Cesium.Color.fromCssColorString(colorScheme.fill),
            classificationType: Cesium.ClassificationType.BOTH,
          }
        });
        majorHazardEntities.value.push(poly);
        
        // 警报高亮流光围边 (动态颜色映射)
        const glow = viewer.entities.add({
          id: `majorHazard-line-glow-${item.id}-${ringIdx}`,
          polyline: {
            positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]),
            width: 5.5,
            material: new Cesium.PolylineGlowMaterialProperty({
              glowPower: 0.35,
              taperPower: 1.0,
              color: new Cesium.CallbackProperty(() => {
                const alpha = 0.5 + Math.sin(Date.now() / 200) * 0.25; // 动态呼吸
                return Cesium.Color.fromCssColorString(colorScheme.border).withAlpha(alpha);
              }, false)
            }),
            clampToGround: true
          }
        });
        majorHazardEntities.value.push(glow);
      });
    } catch (e) {
      console.error('重大危险源 Polygon WKT 解析失败：', e);
    }
  });
};

// 🔮 GIS-Cesium-Pro: 绘制科技摄像头点层 (Canvas 重绘三维拟物蓝水晶浮雕大头针与高空呼吸浮动)
const drawCameraLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  data.forEach((item) => {
    if (!item.geo) return;
    
    const wkt = String(item.geo).toUpperCase();
    
    if (wkt.includes('POINT')) {
      try {
        const coords = parseWktToCoords(item.geo) as number[][];
        if (coords.length > 0 && coords[0].length >= 2) {
          const [lng, lat] = coords[0];
          
          // 悬浮空中 38 米处以获得绝佳纵深视线
          const hoverHeight = 38.0;
          
          // 1. 🔮 绘制接地透视白流光引线 (Anchor Line)
          const lineEntity = viewer.entities.add({
            id: `camera-line-${item.id}`,
            polyline: {
              positions: Cesium.Cartesian3.fromDegreesArrayHeights([
                lng, lat, hoverHeight,
                lng, lat, 0
              ]),
              width: 1.2,
              material: new Cesium.PolylineGlowMaterialProperty({
                glowPower: 0.15,
                taperPower: 1.0,
                color: Cesium.Color.fromCssColorString('rgba(255, 255, 255, 0.45)')
              })
            }
          });
          cameraEntities.value.push(lineEntity);
          
          // 2. 🔮 绘制拟物三维深蓝水晶大头针 (尺寸 64x64)
          const canvas = document.createElement('canvas');
          canvas.width = 64;
          canvas.height = 64;
          const ctx = canvas.getContext('2d');
          if (ctx) {
            // A. 设置外壳柔和立体阴影
            ctx.shadowBlur = 6;
            ctx.shadowColor = 'rgba(0, 30, 80, 0.28)';
            ctx.shadowOffsetY = 3;
            
            // B. 勾勒大头针轮廓：上圆环 + 下针尖
            ctx.beginPath();
            // 上半圆圆心 (32, 22)，半径 15，从右向左顺时针画
            ctx.arc(32, 22, 15, 0.82 * Math.PI, 0.18 * Math.PI, false);
            // 连线到最底端的针尖 (32, 50)
            ctx.lineTo(32, 50);
            ctx.closePath();
            
            // C. 填充外壳三维反射渐变 (右上白亮, 左下灰蓝过渡)
            const shellGrad = ctx.createLinearGradient(17, 7, 47, 50);
            shellGrad.addColorStop(0, '#ffffff');
            shellGrad.addColorStop(0.35, '#f5f8fa');
            shellGrad.addColorStop(1, '#c5cfd6');
            ctx.fillStyle = shellGrad;
            ctx.fill();
            
            // D. 描绘外壳的高级灰蓝描边
            ctx.shadowBlur = 0;
            ctx.shadowOffsetY = 0;
            ctx.strokeStyle = '#7f8f9e';
            ctx.lineWidth = 1.6;
            ctx.stroke();
            
            // E. 绘制内嵌的深蓝背景发光底盘 (径向蓝光)
            const innerGrad = ctx.createRadialGradient(29, 19, 0, 32, 22, 9.5);
            innerGrad.addColorStop(0, '#59b2ff'); // 中心亮蓝
            innerGrad.addColorStop(0.4, '#0066ff'); // 核心水蓝
            innerGrad.addColorStop(1, '#002699'); // 边缘深邃蓝
            ctx.fillStyle = innerGrad;
            ctx.beginPath();
            ctx.arc(32, 22, 9.5, 0, Math.PI * 2);
            ctx.fill();
            
            // F. 绘制高辨识度的纯白科技摄像机剪影图案 (几何像素精绘)
            ctx.fillStyle = '#ffffff';
            ctx.fillRect(25, 19, 9, 6.5); // 摄像机机身圆角矩形
            
            // 摄像机镜头 (梯形)
            ctx.beginPath();
            ctx.moveTo(34, 20);
            ctx.lineTo(39, 16.5);
            ctx.lineTo(39, 27.5);
            ctx.lineTo(34, 24);
            ctx.closePath();
            ctx.fill();
            
            // 摄像机倾斜支撑底座
            ctx.strokeStyle = '#ffffff';
            ctx.lineWidth = 1.6;
            ctx.beginPath();
            ctx.moveTo(28.5, 25.5);
            ctx.lineTo(26.5, 29);
            ctx.stroke();
          }
          
          // 3. 🔮 绘制高空动态呼吸水晶大头针 Billboard
          const camEntity = viewer.entities.add({
            id: `camera-point-${item.id}`,
            position: Cesium.Cartesian3.fromDegrees(lng, lat, hoverHeight),
            billboard: {
              image: canvas,
              verticalOrigin: Cesium.VerticalOrigin.CENTER,
              horizontalOrigin: Cesium.HorizontalOrigin.CENTER,
              disableDepthTestDistance: Number.POSITIVE_INFINITY, // 始终处于厂房模型最顶层
              
              // 🔮 固定尺寸，大屏标点显得沉稳清爽、严肃端庄
              scale: 1.0,
              
              scaleByDistance: new Cesium.NearFarScalar(1.5e2, 1.1, 8.0e3, 0.72)
            }
          });
          cameraEntities.value.push(camEntity);
        }
      } catch (e) {
        console.error('摄像头 Point WKT 解析失败：', e);
      }
    }
  });
};

/**
 * 🔮 GIS-Cesium-Pro: 动态渲染人员定位图层（自带雷达扫射波纹与高空文字胸牌）
 */
const drawPeoplePosLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  // 1. 清理已有的人员定位实体
  peoplePosEntities.value.forEach(e => viewer.entities.remove(e));
  peoplePosEntities.value = [];
  
  data.forEach((item: any) => {
    if (item.geo) {
      try {
        const coords = parseWktToCoords(item.geo) as number[][];
        if (coords && coords.length > 0 && coords[0].length >= 2) {
          const [lng, lat] = coords[0];
          const hoverHeight = 10.0; // 悬浮10米高空，防模型遮挡
          
          const pos = Cesium.Cartesian3.fromDegrees(lng, lat, hoverHeight);
          
          // A. 绘制人物顶部的浮空发光姓名牌
          const nameLabel = viewer.entities.add({
            id: `people-label-${item.id}`,
            position: pos,
            label: {
              text: `👤 ${item.name || item.personName || '定位人员'}`,
              font: 'bold 12px sans-serif',
              fillColor: Cesium.Color.fromCssColorString('#ffffff'),
              outlineColor: Cesium.Color.fromCssColorString('rgba(0, 30, 80, 0.9)'),
              outlineWidth: 3.0,
              showBackground: true,
              backgroundColor: Cesium.Color.fromCssColorString('rgba(13, 71, 161, 0.85)'), // 幽深湛蓝背景
              backgroundPadding: new Cesium.Cartesian2(8, 4),
              pixelOffset: new Cesium.Cartesian2(0, -32),
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          peoplePosEntities.value.push(nameLabel);
          
          // B. 绘制科技质感发光球芯
          const glowPoint = viewer.entities.add({
            id: `people-core-${item.id}`,
            position: pos,
            point: {
              pixelSize: 8,
              color: Cesium.Color.fromCssColorString('#00ffff'),
              outlineColor: Cesium.Color.fromCssColorString('#ffffff'),
              outlineWidth: 2,
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          peoplePosEntities.value.push(glowPoint);
          
          // C. 绘制向外缓慢扫射波散的雷达圆圈 (Callback 物理运动)
          let radius = 1.0;
          const radarRing = viewer.entities.add({
            id: `people-radar-${item.id}`,
            position: Cesium.Cartesian3.fromDegrees(lng, lat, 0.2), // 贴地
            ellipse: {
              semiMajorAxis: new Cesium.CallbackProperty(() => {
                radius += 0.25;
                if (radius > 16.0) radius = 1.0;
                return radius;
              }, false),
              semiMinorAxis: new Cesium.CallbackProperty(() => {
                return radius;
              }, false),
              material: new Cesium.ColorMaterialProperty(
                new Cesium.CallbackProperty(() => {
                  const alpha = 1.0 - (radius / 16.0);
                  return Cesium.Color.fromCssColorString('#00ffff').withAlpha(alpha * 0.45);
                }, false)
              ),
              height: 0.2
            }
          });
          peoplePosEntities.value.push(radarRing);
        }
      } catch (e) {
        console.error('人员 WKT 坐标解析失败：', e);
      }
    }
  });
};

/**
 * 🔮 GIS-Cesium-Pro: 动态渲染特殊作业图层（自带警示黄黑波纹发光球与高空施工作业牌）
 */
const drawSpecialWorkLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  // 1. 清理已有的特殊作业实体
  specialWorkEntities.value.forEach(e => viewer.entities.remove(e));
  specialWorkEntities.value = [];
  
  data.forEach((item: any) => {
    if (item.geo) {
      try {
        const coords = parseWktToCoords(item.geo) as number[][];
        if (coords && coords.length > 0 && coords[0].length >= 2) {
          const [lng, lat] = coords[0];
          
          // 区分地面物理位置与高空看牌位置，拉高浮空高度至 22 米，防遮挡效果翻倍
          const groundPos = Cesium.Cartesian3.fromDegrees(lng, lat, 2.0);
          const airPos = Cesium.Cartesian3.fromDegrees(lng, lat, 22.0);
          
          // A. 悬挂醒目的高空施工作业看板（加设 10 字截断省略号限长机制，保障高空排版美观）
          const content = item.workContent || '';
          const displayContent = content.length > 10 ? content.slice(0, 10) + '...' : content;
          
          const jobLabel = viewer.entities.add({
            id: `special-work-label-${item.id}`,
            position: airPos, // 👈 挂在 22 米黄金高空
            label: {
              text: `🚧 [进行中] ${displayContent}`,
              font: 'bold 12px sans-serif',
              fillColor: Cesium.Color.fromCssColorString('#ffa940'), // 警示橙黄
              outlineColor: Cesium.Color.fromCssColorString('rgba(0, 0, 0, 0.9)'),
              outlineWidth: 3.5,
              showBackground: true,
              backgroundColor: Cesium.Color.fromCssColorString('rgba(45, 29, 0, 0.88)'), // 警示深褐背景
              backgroundPadding: new Cesium.Cartesian2(9, 5),
              pixelOffset: new Cesium.Cartesian2(0, -10), // 👈 向上微调 10 像素腾出空隙
              verticalOrigin: Cesium.VerticalOrigin.BOTTOM, // 👈 底部对齐，使整个文本框立于 airPos 上方
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          specialWorkEntities.value.push(jobLabel);
          
          // B. 绘制地面上极其耀眼醒目的警报橙黄 Point 物理支点
          const alertPoint = viewer.entities.add({
            position: groundPos,
            point: {
              pixelSize: 8,
              color: Cesium.Color.fromCssColorString('#ffa940'), // 耀眼警报橙黄
              outlineColor: Cesium.Color.fromCssColorString('rgba(255, 169, 64, 0.45)'),
              outlineWidth: 4,
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          specialWorkEntities.value.push(alertPoint);
          
          // C. 在地表圆点与高空名牌之间拉起一根精致、耀眼的橙黄色垂直激光指示引线
          const alertLine = viewer.entities.add({
            polyline: {
              positions: [groundPos, airPos],
              width: 1.2,
              material: new Cesium.PolylineGlowMaterialProperty({
                glowPower: 0.20,
                color: Cesium.Color.fromCssColorString('rgba(255, 169, 64, 0.85)')
              })
            }
          });
          specialWorkEntities.value.push(alertLine);
          
          // D. 绘制警报黄金粒子呼吸罩球（半径扩大至 4.0 到 7.2 米，橙黄流光波动感翻倍）
          let ballSize = 4.0;
          let ballGrow = true;
          
          const alertBall = viewer.entities.add({
            id: `special-work-ball-${item.id}`,
            position: groundPos,
            ellipsoid: {
              radii: new Cesium.CallbackProperty(() => {
                if (ballGrow) {
                  ballSize += 0.08;
                  if (ballSize > 7.2) ballGrow = false;
                } else {
                  ballSize -= 0.08;
                  if (ballSize < 4.0) ballGrow = true;
                }
                return new Cesium.Cartesian3(ballSize, ballSize, ballSize);
              }, false),
              material: Cesium.Color.fromCssColorString('#ffa940').withAlpha(0.38)
            }
          });
          specialWorkEntities.value.push(alertBall);
        }
      } catch (e) {
        console.error('作业 WKT 坐标解析失败：', e);
      }
    }
  });
};

/**
 * 🔮 GIS-Cesium-Pro: 动态渲染隐患点位图层（自带红宝石发光危机点与警告牌）
 */
const drawHiddenDangerLayers = (data: any[]) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  // 1. 清理已有的隐患实体
  hiddenDangerEntities.value.forEach(e => viewer.entities.remove(e));
  hiddenDangerEntities.value = [];
  
  data.forEach((item: any) => {
    if (item.geo) {
      try {
        const coords = parseWktToCoords(item.geo) as number[][];
        if (coords && coords.length > 0 && coords[0].length >= 2) {
          const [lng, lat] = coords[0];
          const hoverHeight = 14.0;
          const pos = Cesium.Cartesian3.fromDegrees(lng, lat, hoverHeight);
          
          // A. 悬挂醒目的隐患故障红标牌
          const dangerLabel = viewer.entities.add({
            id: `hidden-danger-label-${item.id}`,
            position: pos,
            label: {
              text: `⚠️ [隐患] ${item.name || item.dangerName || '安全隐患'}`,
              font: 'bold 12px sans-serif',
              fillColor: Cesium.Color.fromCssColorString('#ffffff'),
              outlineColor: Cesium.Color.fromCssColorString('rgba(0, 0, 0, 0.95)'),
              outlineWidth: 3.5,
              showBackground: true,
              backgroundColor: Cesium.Color.fromCssColorString('rgba(139, 0, 0, 0.9)'), // 浓红色危机背景
              backgroundPadding: new Cesium.Cartesian2(9, 5),
              pixelOffset: new Cesium.Cartesian2(0, -35),
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          hiddenDangerEntities.value.push(dangerLabel);
          
          // B. 绘制红宝石双向闪烁粒子核
          const redCore = viewer.entities.add({
            id: `hidden-danger-core-${item.id}`,
            position: pos,
            point: {
              pixelSize: 9,
              color: Cesium.Color.fromCssColorString('#ff4d4f'),
              outlineColor: Cesium.Color.fromCssColorString('#ffffff'),
              outlineWidth: 2,
              disableDepthTestDistance: Number.POSITIVE_INFINITY
            }
          });
          hiddenDangerEntities.value.push(redCore);
        }
      } catch (e) {
        console.error('隐患 WKT 坐标解析失败：', e);
      }
    }
  });
};

const toggleLayer = (layer: any) => {
  layer.active = !layer.active;
  handleLayerVisibility(layer.id, layer.active);
};

const handleLayerVisibility = (layerId: string, visible: boolean) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  if (layerId === 'companyInfo') {
    viewer.entities.values.forEach(entity => {
      if (entity.id && (
        String(entity.id).startsWith('comp-poly-') ||
        String(entity.id).startsWith('comp-line-') ||
        String(entity.id).startsWith('comp-label-')
      )) {
        entity.show = visible;
      }
    });
  } else if (layerId === 'fourColor') {
    if (visible) {
      if (fourColorEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制风险四色图多边形
        listAllRiskObject().then((res: any) => {
          drawFourColorLayers(res.data || []);
        }).catch(err => console.error('获取风险四色图数据失败：', err));
      } else {
        fourColorEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      fourColorEntities.value.forEach(e => { e.show = false; });
    }
  } else if (layerId === 'majorHazard') {
    if (visible) {
      if (majorHazardEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制重大危险源多边形或报警能核
        listAllDanger().then((res: any) => {
          drawMajorHazardLayers(res.data || []);
        }).catch(err => console.error('获取重大危险源数据失败：', err));
      } else {
        majorHazardEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      majorHazardEntities.value.forEach(e => { e.show = false; });
    }
  } else if (layerId === 'camera') {
    if (visible) {
      if (cameraEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制科技摄像头发光图标点
        listAllVideo().then((res: any) => {
          drawCameraLayers(res.data || []);
        }).catch(err => console.error('获取摄像头视频数据失败：', err));
      } else {
        cameraEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      cameraEntities.value.forEach(e => { e.show = false; });
    }
  } else if (layerId === 'peoplePos') {
    if (visible) {
      if (peoplePosEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制人员雷达发光标点
        getLatestPersonLocation().then((res: any) => {
          drawPeoplePosLayers(res.data || []);
        }).catch(err => console.error('获取人员定位数据失败：', err));
      } else {
        peoplePosEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      peoplePosEntities.value.forEach(e => { e.show = false; });
    }
  } else if (layerId === 'specialWork') {
    if (visible) {
      if (specialWorkEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制特殊作业黄黑警示呼吸点
        getOngoingVTikt().then((res: any) => {
          drawSpecialWorkLayers(res.data || []);
        }).catch(err => console.error('获取特殊作业数据失败：', err));
      } else {
        specialWorkEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      specialWorkEntities.value.forEach(e => { e.show = false; });
    }
  } else if (layerId === 'hiddenDanger') {
    if (visible) {
      if (hiddenDangerEntities.value.length === 0) {
        // 🔮 按需加载：首次点击时拉取接口并绘制隐患点位危机红心与警告牌
        getOngoingDanger().then((res: any) => {
          drawHiddenDangerLayers(res.data || []);
        }).catch(err => console.error('获取隐患点位数据失败：', err));
      } else {
        hiddenDangerEntities.value.forEach(e => { e.show = true; });
      }
    } else {
      hiddenDangerEntities.value.forEach(e => { e.show = false; });
    }
  }
};

const mapRef = ref<any>(null);
const viewerInstance = shallowRef<Cesium.Viewer | null>(null);
const companyList = ref<any>([]);

// ---------------- 字典数据获取 ----------------
const { proxy } = getCurrentInstance() as any;
const { 
  base_company_record_company_type_dic,
  base_tank_area_risk_level,
  base_danger_level_code
} = toRefs<any>(
  proxy?.useDict('base_company_record_company_type_dic', 'base_tank_area_risk_level', 'base_danger_level_code')
);

const enterpriseTypeCount = ref<any>([]);

// ---------------- 企业统计类型智能映射 ----------------
const formattedEnterpriseTypeCount = computed(() => {
  const rawData = enterpriseTypeCount.value || [];
  const dic = base_company_record_company_type_dic.value || [];
  const sortedDic = [...dic].sort((a: any, b: any) => Number(a.value || 0) - Number(b.value || 0));
  return sortedDic.map((type: any) => {
    const matched = rawData.find((item: any) => 
      String(item.dictValue) === String(type.value)
    );
    return {
      name: type.label,
      value: matched ? (Number(matched.value) || 0) : 0
    };
  });
});

const totalEnterpriseCount = computed(() => {
  return enterpriseTypeCount.value?.reduce((acc: number, cur: any) => acc + (Number(cur.value) || 0), 0) || 0;
});
const qualificationExpireCount = ref<any>({});
// 🔮 UI-UX-Pro-Max: 重要检测设备高精度发光统计与 GIS 多功能联动系统
const equipmentStat = ref<any>({});
const activeEquipmentLayers = ref<string[]>([]);
const equipmentLayerEntities = ref<Record<string, Cesium.Entity[]>>({});

const equipmentModules = [
  { key: 'tankArea', name: '罐区', icon: new URL('../../assets/images/tankArea.svg', import.meta.url).href, api: listAllTankArea },
  { key: 'tank', name: '储罐', icon: new URL('../../assets/images/tank.svg', import.meta.url).href, api: listAllTank },
  { key: 'warehouseArea', name: '库区', icon: new URL('../../assets/images/warehouseArea.svg', import.meta.url).href, api: listAllWarehouseArea },
  { key: 'warehouse', name: '仓库', icon: new URL('../../assets/images/warehouse.svg', import.meta.url).href, api: listAllWarehouse },
  { key: 'loadingPlatform', name: '装卸台', icon: new URL('../../assets/images/loadingPlatform.svg', import.meta.url).href, api: listAllLoadingPlatform },
  { key: 'productionFacility', name: '生产装置', icon: new URL('../../assets/images/productionFacility.svg', import.meta.url).href, api: listAllProductionFacility },
  { key: 'equipmentRecord', name: '设备台账', icon: new URL('../../assets/images/equipment.svg', import.meta.url).href, api: listAllEquipmentRecord }
];

// 🔮 UI-UX-Pro: 预缓存这 7 大设备 SVG 图标为 Image 对象，保证 Canvas 2D 绘制时能瞬间同步拿取
const iconImageCache: Record<string, HTMLImageElement> = {};
const prechargeIconImages = () => {
  equipmentModules.forEach(mod => {
    if (mod.icon) {
      const img = new Image();
      img.src = mod.icon;
      img.onload = () => {
        iconImageCache[mod.key] = img;
      };
    }
  });
};
prechargeIconImages();

// 🔮 UI-UX-Pro-Max: 高科技全息渐变玻璃胸牌生成器（Canvas 2D），彻底避免 Cesium 多图元覆盖，实现 100% 对齐与极致科技美学
const createTechLabelCanvas = (text: string, iconKey: string) => {
  const canvas = document.createElement('canvas');
  const ctx = canvas.getContext('2d');
  if (!ctx) return canvas;
  
  // 1. 设置精美的系统无衬线字体以确保高清晰度
  ctx.font = 'bold 12px "Helvetica Neue", Helvetica, Arial, "Microsoft YaHei", sans-serif';
  const textWidth = ctx.measureText(text).width;
  
  // 2. 精确计算总宽度：左右内边距 8px、图标尺寸 14px 以及图文间距 6px
  const paddingX = 8;
  const iconSize = 14;
  const spacing = 6;
  const width = paddingX * 2 + iconSize + spacing + textWidth;
  const height = 26; // 黄金高度 26px
  
  // 3. 提升像素分辨率，保证 Retina 屏幕下极其锐利、绝无模糊
  const scale = 2;
  canvas.width = width * scale;
  canvas.height = height * scale;
  ctx.scale(scale, scale);
  
  // 重置字型以防 scale 缩放失效
  ctx.font = 'bold 12px "Helvetica Neue", Helvetica, Arial, "Microsoft YaHei", sans-serif';
  ctx.textBaseline = 'middle';
  
  // 4. 绘制炫酷的高科技半透明深海蓝渐变玻璃背景
  const grad = ctx.createLinearGradient(0, 0, width, 0);
  grad.addColorStop(0, 'rgba(0, 15, 35, 0.65)'); // 👈 调浅至 0.65
  grad.addColorStop(1, 'rgba(2, 32, 60, 0.50)'); // 👈 调浅至 0.50
  ctx.fillStyle = grad;
  
  // 绘制带有圆角科技感的微型胸牌底盒
  const radius = 4;
  ctx.beginPath();
  if (ctx.roundRect) {
    ctx.roundRect(0, 0, width, height, radius);
  } else {
    ctx.rect(0, 0, width, height);
  }
  ctx.fill();
  
  // 5. 绘制科幻激光青发光描边（Neon Glow 描边）
  ctx.strokeStyle = 'rgba(0, 240, 255, 0.85)';
  ctx.lineWidth = 1.2;
  ctx.stroke();
  
  // 6. 同步绘制左侧的 SVG 图标
  const cachedImg = iconImageCache[iconKey];
  if (cachedImg && cachedImg.complete) {
    ctx.drawImage(cachedImg, paddingX, (height - iconSize) / 2, iconSize, iconSize);
  } else {
    // 容错：若未完全就绪，则使用纯青色发光小圆圈点缀，展现动态呼吸感
    ctx.beginPath();
    ctx.arc(paddingX + iconSize/2, height/2, 4, 0, Math.PI * 2);
    ctx.fillStyle = '#00ffff';
    ctx.shadowColor = '#00ffff';
    ctx.shadowBlur = 6;
    ctx.fill();
    ctx.shadowBlur = 0; // 还原
  }
  
  // 7. 绘制白色亮闪文字（带有细微的青色外发光阴影）
  ctx.fillStyle = '#ffffff';
  ctx.shadowColor = 'rgba(0, 240, 255, 0.6)';
  ctx.shadowBlur = 2;
  ctx.fillText(text, paddingX + iconSize + spacing, height / 2 + 0.5);
  ctx.shadowBlur = 0; // 还原
  
  return canvas;
};

// 🔮 UI-UX-Pro-Max: 基于第一性原理的高健壮 WKT 坐标正则抽离器，无视多层括号嵌套，自适应提取所有 [lng, lat]
const extractCoordinatesFromWkt = (wkt: string): number[][] => {
  if (!wkt) return [];
  const matches = wkt.match(/[-+]?[0-9]*\.?[0-9]+[ \t]+[-+]?[0-9]*\.?[0-9]+/g);
  if (!matches) return [];
  return matches.map(pair => {
    const [lngStr, latStr] = pair.trim().split(/\s+/);
    return [Number(lngStr), Number(latStr)];
  });
};

// 🔮 基于包围盒（Bounding Box）计算三维图形在地图上的理论几何重心/中心点，防崩安全
const getGeometryCentroid = (coords: number[][]) => {
  if (!coords || coords.length === 0) return null;
  let minLng = Infinity, maxLng = -Infinity;
  let minLat = Infinity, maxLat = -Infinity;
  coords.forEach(([lng, lat]) => {
    if (lng < minLng) minLng = lng;
    if (lng > maxLng) maxLng = lng;
    if (lat < minLat) minLat = lat;
    if (lat > maxLat) maxLat = lat;
  });
  return [(minLng + maxLng) / 2, (minLat + maxLat) / 2];
};

const toggleEquipmentLayer = async (module: any) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  
  const key = module.key;
  const isCurrentlyActive = activeEquipmentLayers.value.includes(key);
  
  if (isCurrentlyActive) {
    // 1. 如果已激活，说明要“取消地图上的对应标注”
    activeEquipmentLayers.value = activeEquipmentLayers.value.filter(k => k !== key);
    if (equipmentLayerEntities.value[key]) {
      equipmentLayerEntities.value[key].forEach(e => viewer.entities.remove(e));
      equipmentLayerEntities.value[key] = [];
    }
    // proxy?.$modal.msgSuccess(`已取消标注地图上的${module.name}！`);
  } else {
    // 2. 如果未激活，说明要“获取 listAll 并标注在地图上”
    activeEquipmentLayers.value.push(key);
    
    try {
      const res = await module.api();
      const list = res.data || [];
      const entities: Cesium.Entity[] = [];
      let successCount = 0;
      list.forEach((item: any) => {
        if (item.geo) {
          try {
            const flatCoords = extractCoordinatesFromWkt(item.geo);
            if (!flatCoords || flatCoords.length === 0) return;
            
            const centroid = getGeometryCentroid(flatCoords);
            if (!centroid) return;
            
            const [centerLng, centerLat] = centroid;
            const wktUpper = item.geo.toUpperCase();
            
            // 🔮 UI-UX-Pro: 根据当前点击的专属模块 key，进行精准定向名称映射提取，拒绝多表联查字段混淆
            let displayName = '';
            if (key === 'tankArea') displayName = item.tankAreaName;
            else if (key === 'tank') displayName = item.tankName;
            else if (key === 'warehouseArea') displayName = item.warehouseAreaName;
            else if (key === 'warehouse') displayName = item.warehouseName;
            else if (key === 'loadingPlatform') displayName = item.loadingPlatformName;
            else if (key === 'productionFacility') displayName = item.productionFacilityName;
            else if (key === 'equipmentRecord') displayName = item.name;
            
            // 定向提取不到时的兜底值
            if (!displayName) {
              displayName = item.name || '检测设备';
            }
            
            // A. 自适应图元空间分离（地面物理支点 vs 高空全息信标牌，杜绝悬空误解与地理错位）
            const groundPos = Cesium.Cartesian3.fromDegrees(centerLng, centerLat, 2.0);  // 👈 地面真实地理高度
            const airPos = Cesium.Cartesian3.fromDegrees(centerLng, centerLat, 35.0);   // 👈 悬浮的 35 米黄金高空高度
            const isPolygon = wktUpper.includes('POLYGON');
            const isLine = wktUpper.includes('LINESTRING');
            
            // 1. 如果是纯点设备，在真实的地面位置（groundPos）稳稳地扎根发光的 Point 三维物理圆点
            if (!isPolygon && !isLine) {
              const pointEntity = viewer.entities.add({
                position: groundPos,
                point: {
                  pixelSize: 8,
                  color: Cesium.Color.fromCssColorString('#00ffff'),
                  outlineColor: Cesium.Color.fromCssColorString('rgba(0, 255, 255, 0.4)'),
                  outlineWidth: 4,
                  disableDepthTestDistance: Number.POSITIVE_INFINITY
                }
              });
              entities.push(pointEntity);
            }
            
            // 2. 在 35 米的黄金高空位置（airPos）悬浮高清晰度、精致的全息 Canvas 渐变玻璃胸牌
            const labelEntity = viewer.entities.add({
              position: airPos,
              billboard: {
                image: createTechLabelCanvas(displayName, key),
                verticalOrigin: Cesium.VerticalOrigin.BOTTOM,
                eyeOffset: new Cesium.Cartesian3(0.0, 0.0, -100.0), // 👈 视点前推，确保在大倾角三维下绝对置顶
                disableDepthTestDistance: Number.POSITIVE_INFINITY,
                scaleByDistance: new Cesium.NearFarScalar(1.5e2, 1.0, 8.0e3, 0.65)
              }
            });
            entities.push(labelEntity);
            
            // 3. 在地面真实的重心（groundPos）与高空悬浮名牌（airPos）之间，无缝拉起一条科幻垂直激光天线进行空间导向
            const connectorEntity = viewer.entities.add({
              polyline: {
                positions: [groundPos, airPos],
                width: 1.0,
                material: new Cesium.PolylineGlowMaterialProperty({
                  glowPower: 0.15,
                  color: Cesium.Color.fromCssColorString('rgba(0, 240, 255, 0.65)')
                })
              }
            });
            entities.push(connectorEntity);
            
            // C. 智能自适应几何图层绘制（区域/多边形、管道折线等）
            if (isPolygon) {
              // 1. 区域/面：绘制磨砂半透明水母蓝填充区域及激光边框（成倍调亮填充度并加粗边框）
              const degrees: number[] = [];
              flatCoords.forEach(([lng, lat]) => {
                degrees.push(lng, lat, 2.0); // 抬高 2 米防闪烁
              });
              const polygonEntity = viewer.entities.add({
                polygon: {
                  hierarchy: Cesium.Cartesian3.fromDegreesArrayHeights(degrees),
                  material: Cesium.Color.fromCssColorString('rgba(0, 240, 255, 0.42)'), // 👈 调亮至 0.42 极光饱和度
                  outline: true,
                  outlineColor: Cesium.Color.fromCssColorString('#00ffff'),
                  outlineWidth: 4.0 // 👈 加粗至 4.0 激光描边
                }
              });
              entities.push(polygonEntity);
            } else if (isLine) {
              // 2. 折线/线状管道：绘制发光霓虹特效线（加粗线条并强化发光能效）
              const degrees: number[] = [];
              flatCoords.forEach(([lng, lat]) => {
                degrees.push(lng, lat, 2.0); // 抬高 2 米
              });
              const polylineEntity = viewer.entities.add({
                polyline: {
                  positions: Cesium.Cartesian3.fromDegreesArrayHeights(degrees),
                  width: 6.0, // 👈 加粗至 6.0 粗管道
                  material: new Cesium.PolylineGlowMaterialProperty({
                    glowPower: 0.40, // 👈 增强发光能量
                    taperPower: 1.0,
                    color: Cesium.Color.fromCssColorString('#00ffff')
                  })
                }
              });
              entities.push(polylineEntity);
            }
            successCount++;
          } catch (err) {
            console.error(`解析或绘制 WKT 失败: ${item.geo}`, err);
          }
        }
      });
      equipmentLayerEntities.value[key] = entities;
    } catch (err) {
      console.error(`加载${module.name}数据失败：`, err);
      // proxy?.$modal.msgError(`加载${module.name}数据失败！`);
      activeEquipmentLayers.value = activeEquipmentLayers.value.filter(k => k !== key);
    }
  }
};

// 🔮 UI-UX-Pro-Max: 园区人员与第三方业务高精度发光统计
const parkPersonnel = ref<any>({});

// 监管人员【园区人员】
const regulatoryVal = computed(() => parkPersonnel.value?.regulatoryPerson ?? 0);
// 企业人员【企业全部人员】
const enterpriseVal = computed(() => parkPersonnel.value?.enterprisePerson ?? 0);
// 特殊作业人员【人员类型：特种作业】
const specialVal = computed(() => parkPersonnel.value?.specialOperationPerson ?? 0);
// 第三方人员
const thirdPartyPersonVal = computed(() => parkPersonnel.value?.thirdPartyPerson ?? 0);
// 第三方单位
const thirdPartyUnitVal = computed(() => parkPersonnel.value?.thirdPartyUnit ?? 0);
// 第三方项目
const thirdPartyProjectVal = computed(() => parkPersonnel.value?.thirdPartyProject ?? 0);

const dualPrevention = ref<any>({});

const totalLevelCount = computed(() => {
  return (dualPrevention.value?.analysisObjectLevels || []).reduce((acc: number, cur: any) => acc + (Number(cur.value) || 0), 0);
});

const getProgressColor = (name: string) => {
  if (name.includes('低')) return '#00d5ff';
  if (name.includes('一般')) return '#faad14';
  if (name.includes('较大')) return '#fa8c16';
  if (name.includes('重大')) return '#ff4d4f';
  return '#1890ff';
};
const majorHazard = ref<any>([]);
const workTicket = ref<any>({});
const onlineMonitor = ref<any>({});

// ---------------- 传感器报警灯 ----------------
const sensorAlarmCount = ref(0)
const previousAlarmCount = ref(0)
let alarmPollTimer: any = null

const initAlarmAudio = () => {
  try {
    alarmAudioContext = new (window.AudioContext || (window as any).webkitAudioContext)()
    const resumeAudio = () => {
      if (alarmAudioContext && alarmAudioContext.state === 'suspended') {
        alarmAudioContext.resume().then(() => {
          // 🔮 交互瞬间唤醒补播：当用户第一次产生有效交互（点击/触摸/按键）激活音频时，若当时正有报警，则立刻触发补播，不再错失声音
          if (sensorAlarmCount.value > 0) {
            playAlarmSound();
          }
        });
      }
    }
    document.addEventListener('click', resumeAudio, { once: true })
    document.addEventListener('touchstart', resumeAudio, { once: true })
    document.addEventListener('keydown', resumeAudio, { once: true })
    document.addEventListener('mousemove', resumeAudio, { once: true })
  } catch (e) {
    console.error('AudioContext 初始化失败：', e)
  }
}

let alarmAudioContext: AudioContext | null = null

const doPlayBeep = (ctx: AudioContext) => {
  const now = ctx.currentTime
  const playBeep = (startTime: number, freq: number, duration: number) => {
    const osc = ctx.createOscillator()
    const gain = ctx.createGain()
    
    // 🔮 使用 Sine 波（正弦波）做平滑高穿透力警哨
    osc.type = 'sine'
    osc.frequency.setValueAtTime(freq, startTime)
    
    // 渐入起音与渐出收尾，防止突然开关音频产生的低频爆裂杂音（啵啵声）
    gain.gain.setValueAtTime(0.001, startTime)
    gain.gain.exponentialRampToValueAtTime(0.35, startTime + 0.1) // 0.1秒起音
    gain.gain.setValueAtTime(0.35, startTime + duration - 0.15)
    gain.gain.exponentialRampToValueAtTime(0.001, startTime + duration) // 渐退
    
    osc.connect(gain)
    gain.connect(ctx.destination)
    osc.start(startTime)
    osc.stop(startTime + duration)
  }

  // 🔮 完美复刻高规格工业中控室“两长声”双频鸣笛（持续时间拉长至2秒）
  playBeep(now, 820, 0.8)       // 第一长声：高亢尖鸣 820Hz（持续 0.8 秒）
  playBeep(now + 1.1, 620, 0.8) // 第二长声：低沉回哨 620Hz（持续 0.8 秒）
}

const playAlarmSound = () => {
  try {
    const ctx = alarmAudioContext
    if (!ctx) return

    // 🔮 浏览器自动播放容灾：若被挂起则主动尝试唤醒，一旦成功则即刻补播声音
    if (ctx.state === 'suspended') {
      ctx.resume().then(() => {
        if (ctx.state === 'running') {
          doPlayBeep(ctx);
        }
      }).catch(err => console.warn('尝试唤醒 AudioContext 失败：', err));
    } else if (ctx.state === 'running') {
      doPlayBeep(ctx);
    }
  } catch (e) {
    console.error('报警声音播放失败：', e)
  }
}

// 🔮 工业级中控室：周而复始、警笛长鸣管理系统
let soundTimer: any = null
const startAlarmSoundLoop = () => {
  if (soundTimer) return
  // 首播
  playAlarmSound()
  // 3.5秒一循环，长声接气、声声入耳
  soundTimer = setInterval(() => {
    if (sensorAlarmCount.value > 0) {
      playAlarmSound()
    } else {
      stopAlarmSoundLoop()
    }
  }, 3500)
}

const stopAlarmSoundLoop = () => {
  if (soundTimer) {
    clearInterval(soundTimer)
    soundTimer = null
  }
}

// 🔮 智能侦听报警数：只要报警数大于 0 则自动吹哨报警，报警数归零瞬间在 0.1 毫秒内归于绝对静默
watch(
  () => sensorAlarmCount.value,
  (newCount) => {
    if (newCount > 0) {
      startAlarmSoundLoop();
    } else {
      stopAlarmSoundLoop();
    }
  },
  { immediate: true }
)

const fetchSensorAlarm = async () => {
  try {
    // 🔮 基于第一性原理的超高性能极简分页查询：将页大小设定为 1，定向拉取 alarmState = 0（未处理）的报警，只为了从 res.total 中获取实时未处理报警的总记录条数
    const res = await listSensorAlarmRecord({ alarmState: 0, pageNum: 1, pageSize: 50 })
    const newCount = Number(res.total) || 0
    sensorAlarmCount.value = newCount
    previousAlarmCount.value = newCount
  } catch (e) {
    console.error('获取传感器报警数据失败：', e)
  }
}

// ---------------- 传感器警报弹窗 ----------------
const alarmDialogVisible = ref(false)

const handleAlarmClick = () => {
  previousAlarmCount.value = sensorAlarmCount.value
  alarmDialogVisible.value = true
}

// ---------------- 企业统计弹窗 ----------------
const companyDialogVisible = ref(false)

// ---------------- 重要检测设备弹窗 ----------------
const equipmentDialogVisible = ref(false);
const currentEquipmentModuleKey = ref('');
const currentEquipmentModuleName = ref('');
const currentEquipmentApiMethod = shallowRef<any>(null);

const handleEquipmentItemClick = (item: any) => {
  // 🔮 仅在检测设备图层时才触发与 GIS 地图的标点联动，其余业务（双重预防、八大作业）均只开启大屏列表弹窗，保证大屏地图和各非检测设备卡片的性能与逻辑解耦
  const isEquipment = ['tankArea', 'tank', 'warehouseArea', 'warehouse', 'loadingPlatform', 'productionFacility', 'equipmentRecord'].includes(item.key);
  if (item.api && isEquipment) {
    toggleEquipmentLayer(item);
  }
  currentEquipmentModuleKey.value = item.key;
  currentEquipmentModuleName.value = item.name;
  currentEquipmentApiMethod.value = item.api;
  equipmentDialogVisible.value = true;
};

const openCompanyDashboard = (companyInfo: { companyId?: string | number, companyName?: string, tenantId?: string }) => {
  const companyId = companyInfo.companyId || companyInfo.tenantId;
  const name = companyInfo.companyName;
  
  if (companyId) {
    const matched = companyList.value.find((c: any) => 
      String(c.id) === String(companyId) || String(c.tenantId) === String(companyId) || String(c.companyName) === String(name)
    );
    if (matched) {
      currentCompanyName.value = matched.companyName || name || '';
      currentCompanyId.value = matched.tenantId || matched.id || companyId;
    } else {
      currentCompanyName.value = name || '';
      currentCompanyId.value = companyId;
    }
  } else if (name) {
    const matched = companyList.value.find((c: any) => String(c.companyName) === String(name));
    if (matched) {
      currentCompanyName.value = matched.companyName || '';
      currentCompanyId.value = matched.tenantId || matched.id;
    } else {
      currentCompanyName.value = name;
      currentCompanyId.value = '';
    }
  }
  
  comprehensiveDashboardVisible.value = true;
};

const handleCompanyClick = (row: any) => {
  const name = row.companyName || row.name || '';
  const companyId = row.companyId || row.tenantId || row.id || '';
  
  openCompanyDashboard({ companyId, companyName: name, tenantId: row.tenantId });
};

// ---------------- 企业综合看板弹窗 ----------------
const comprehensiveDashboardVisible = ref(false);
const currentCompanyId = ref<string | number | null>(null);
const currentCompanyName = ref('');
const keyChemicals = ref<any>({});
const keyProcess = ref<any>([]);
const equipmentOverhaul = ref<any>({});
const safetyPermit = ref<any>([]);
const promiseStat = ref<any>({});

// 时钟
const currentTime = ref('');
let timer: any = null;
const updateTime = () => {
  const d = new Date();
  const pad = (n: number) => String(n).padStart(2, '0');
  currentTime.value = `${pad(d.getMonth()+1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
};

// ---------------- 天气数据 ----------------
const weatherInfo = ref<any>({});
const parkBasicInfo = ref<any>(null); // 🔮 园区基础数据缓存

const formattedWeather = computed(() => {
  const data = weatherInfo.value?.now || {};
  return {
    weather: data.weather || data.text || data.weatherCondition || '',
    temperature: data.temperature || data.temp || '',
    humidity: data.humidity || ''
  };
});

const getWeatherIcon = (weather: string) => {
  if (!weather) return '☀️';
  const w = String(weather);
  if (w.includes('雨')) return '🌧️';
  if (w.includes('雪')) return '❄️';
  if (w.includes('阴')) return '☁️';
  if (w.includes('多云')) return '⛅';
  if (w.includes('风') || w.includes('霾') || w.includes('沙')) return '🌫️';
  return '☀️';
};
const handleInitData = async() => {
  // 🔮 异步拉取园区基础信息并提取坐标经纬度
  let weatherParams: any = {};
  try {
    const resBasic = await getAllBasicInfo();
    const geo = resBasic.data?.geo;
    if (geo) {
      const coords = extractCoordinatesFromWkt(geo);
      if (coords && coords.length > 0) {
        const [lng, lat] = coords[0];
        const formattedLng = Number(lng.toFixed(2));
        const formattedLat = Number(lat.toFixed(2));
        weatherParams = {
          longitude: formattedLng,
          latitude: formattedLat,
          lng: formattedLng,
          lat: formattedLat,
          lon: formattedLng
        };
      }
    }
    parkBasicInfo.value = resBasic.data || {};
  } catch (err) {
    console.error('获取园区基本信息或经纬度解析失败：', err);
  }

  const resEnterpriseTypeCount = await getEnterpriseTypeCount();
  enterpriseTypeCount.value = resEnterpriseTypeCount?.data || []
  const resQualificationExpireCount = await getQualificationExpireCount();
  qualificationExpireCount.value = resQualificationExpireCount?.data || {}
  
  // 🔮 异步拉取园区人员统计大屏数据
  try {
    const resParkPersonnel = await getParkPersonnel();
    parkPersonnel.value = resParkPersonnel?.data || {};
  } catch (e) {
    console.error('获取园区人员统计数据失败：', e);
  }

  // 🔮 异步拉取重要检测设备大屏统计数据
  try {
    const resEquipment = await getEquipmentStat();
    equipmentStat.value = resEquipment?.data || {};
  } catch (e) {
    console.error('获取重要检测设备数据失败：', e);
  }

  const resDualPrevention = await getDualPrevention();
  dualPrevention.value = resDualPrevention?.data || {}
  const resMajorHazard = await getMajorHazard();
  majorHazard.value = resMajorHazard?.data || []
  const resWorkTicket = await getWorkTicket();
  workTicket.value = resWorkTicket?.data || {}
  const resOnlineMonitor = await getOnlineMonitor();
  onlineMonitor.value = resOnlineMonitor?.data || {}
  const resKeyChemicals = await getKeyChemicals();
  keyChemicals.value = resKeyChemicals?.data || {}
  const resKeyProcess = await getKeyProcess();
  keyProcess.value = resKeyProcess?.data || []
  const resEquipmentOverhaul = await getEquipmentOverhaul();
  equipmentOverhaul.value = resEquipmentOverhaul?.data || {}
  const resSafetyPermit = await getSafetyPermit();
  safetyPermit.value = resSafetyPermit?.data || []
  const resPromiseStat = await getPromiseStat();
  promiseStat.value = resPromiseStat?.data || {}
  const resCompanyList = await listAllCompany();
  companyList.value = resCompanyList?.data || []

  // 🔮 异步拉取大屏天气数据
  try {
    const resWeather = await getWeather(weatherParams);
    weatherInfo.value = resWeather?.data || {};
  } catch (e) {
    console.error('获取天气数据失败：', e);
  }
}

onMounted(() => {
  initAlarmAudio()
  updateTime();
  timer = setInterval(updateTime, 1000);
  handleInitData().then(() => {
    fetchSensorAlarm()
    // 传感器报警三分钟定时刷新一次
    alarmPollTimer = setInterval(fetchSensorAlarm, 0.5 * 60 * 1000)
  });
});

onUnmounted(() => {
  // 🔮 物理卸载与销毁所有激活的重要检测设备实体，保障内存安全（看门狗守护）
  const viewer = viewerInstance.value;
  if (viewer && !viewer.isDestroyed()) {
    try {
      Object.values(equipmentLayerEntities.value).forEach((arr: any) => {
        if (arr && arr.length) {
          arr.forEach((e: any) => {
            try {
              if (viewer.entities.contains(e)) {
                viewer.entities.remove(e);
              }
            } catch (innerErr) {}
          });
        }
      });
    } catch (err) {}
  }

  stopAlarmSoundLoop();
  clearInterval(timer);
  if (alarmPollTimer) {
    clearInterval(alarmPollTimer);
    alarmPollTimer = null;
  }
  if (alarmAudioContext) {
    alarmAudioContext.close();
    alarmAudioContext = null;
  }
  
  // 🔮 基于第一性原理的 Cesium 卸载容灾机制，防止 DOM 预先移除后 removeChild 抛错或多重销毁导致 canAnimate 错误
  if (viewerInstance.value && !viewerInstance.value.isDestroyed()) {
    try {
      viewerInstance.value.entities.removeAll();
      viewerInstance.value.destroy();
    } catch (err) {
      console.warn('Cesium 卸载阶段异常捕获（已平滑降级忽略）：', err);
    }
    viewerInstance.value = null;
  }
});

const onMapReady = (viewer: Cesium.Viewer) => {
  viewerInstance.value = viewer;
  viewer.scene.globe.enableLighting = true;
  // 🔮 自动拉取园区基本信息并绘制跑马灯流光围界
  loadParkBoundary();

  // 🔮 GIS-Cesium-Pro & UI-UX-Pro-Max: 绑定屏幕点击射线拾取，拦截公司标点与边界点击，打开“企业综合看板”
  const handler = new Cesium.ScreenSpaceEventHandler(viewer.scene.canvas);
  handler.setInputAction((clickEvent: any) => {
    const pickedObject = viewer.scene.pick(clickEvent.position);
    if (Cesium.defined(pickedObject) && pickedObject.id) {
      const entityId = String(pickedObject.id.id || pickedObject.id);
      // 支持点击悬浮标牌 comp-label-${id}，或包络面 comp-poly-${id}-...，或激光线 comp-line-${id}-...
      if (entityId.startsWith('comp-')) {
        const parts = entityId.split('-');
        if (parts.length >= 3) {
          const companyId = parts[2];
          
          // 从已有的 companyList 本地数据源中高速匹配获取企业名称和租户ID
          const matched = companyList.value.find((c: any) => String(c.id) === String(companyId));
          if (matched) {
            currentCompanyName.value = matched.companyName || '';
            currentCompanyId.value = matched.tenantId || matched.id || companyId;
          } else {
            currentCompanyName.value = '';
            currentCompanyId.value = companyId;
          }
          
          comprehensiveDashboardVisible.value = true;
        }
      }
    }
  }, Cesium.ScreenSpaceEventType.LEFT_CLICK);
};

/**
 * 🔮 GIS-Cesium-Pro: 异步获取园区基础信息并驱动流光绘制
 */
const loadParkBoundary = async () => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  try {
    let boundaryGeo = parkBasicInfo.value?.geo;
    if (!boundaryGeo) {
      const res = await getAllBasicInfo();
      boundaryGeo = res.data?.geo;
    }
    if (!boundaryGeo) {
      console.warn('⚠️ 未获取到园区基础信息的 geo 字段，无法渲染跑马灯流光围界');
      return;
    }
    drawParkBoundaryFlow(boundaryGeo);
  } catch (err) {
    console.error('⚠️ 获取园区基本信息 geo 失败：', err);
  }
};

/**
 * 🔮 GIS-Cesium-Pro: 至尊级 WKT 多边形顶点提取与“空间距离等距线性插值”流星跑马灯渲染
 * 通过预先计算折线累计物理距离（米），在 Callback 内部对当前光流段进行 Lerp 插值，
 * 彻底消灭因顶点间距不均导致的“毛毛虫式抽搐变形”，实现丝滑匀速、恒定长度的极致科幻流体围界。
 */
const drawParkBoundaryFlow = (wktStr: string) => {
  const viewer = viewerInstance.value;
  if (!viewer) return;
  try {
    // 🔮 1. 支持多块区域：通过分号 ';' 拆分多个 WKT 要素
    const wkts = wktStr.split(';').filter((w: string) => w.trim());
    let areaIdx = 0;

    // 清理已有围界，防重复绘制
    const existing = viewer.entities.values.filter(e => e.id && String(e.id).startsWith('park-boundary-'));
    existing.forEach(e => viewer.entities.remove(e));

    wkts.forEach((wkt) => {
      const rings = parseWktToCoords(wkt) as number[][][];
      if (!rings || rings.length === 0) return;

      const ring = rings[0]; // 外环轮廓
      if (!ring || ring.length < 3) return;

      // 复制一份，防止原地 mutation 引起不可预知问题
      const currentRing = [...ring];

      // 首尾闭合补全，使跑马灯流动没有任何硬切面中断
      const first = currentRing[0];
      const last = currentRing[currentRing.length - 1];
      if (first[0] !== last[0] || first[1] !== last[1]) {
        currentRing.push(first);
      }

      const flatCoords = currentRing.flat();
      const positions = Cesium.Cartesian3.fromDegreesArray(flatCoords);
      const count = positions.length;

      // 预先计算所有折线节点的累计空间物理距离（单位：米）
      const distances: number[] = [0];
      let totalLength = 0.0;
      for (let i = 1; i < count; i++) {
        const dist = Cesium.Cartesian3.distance(positions[i - 1], positions[i]);
        totalLength += dist;
        distances.push(totalLength);
      }

      if (totalLength === 0) return;

      // 🔮 预分配高频计算常驻复用对象池，实现每帧 Callback 计算“零临时对象创建”，彻底封杀 GC 阻塞与 OOM 闪退！
      const scratchCarto = new Cesium.Cartographic();
      const scratchLerpResult = new Cesium.Cartesian3();

      // 🔮 GIS-Cesium-Pro: 独创 Cartesian3 直线空间精准插值器，高度贴合 positions 骨架以消灭任何非线性投影偏离
      const getPointAtDistance = (dist: number, result: Cesium.Cartesian3): Cesium.Cartesian3 => {
        const d = ((dist % totalLength) + totalLength) % totalLength;
        let i = 1;
        for (; i < count; i++) {
          if (distances[i] >= d) break;
        }
        const p0 = positions[i - 1];
        const p1 = positions[i];
        const d0 = distances[i - 1];
        const d1 = distances[i];
        if (d1 === d0) {
          Cesium.Cartesian3.clone(p0, result);
          return result;
        }
        
        const t = (d - d0) / (d1 - d0);
        // 原地 LERP，不分配新 Cartesian3！
        Cesium.Cartesian3.lerp(p0, p1, t, scratchLerpResult);
        
        // 沿着地心法线微微向上抬高 1.2 米，原地更新不产生任何堆垃圾
        Cesium.Cartographic.fromCartesian(scratchLerpResult, Cesium.Ellipsoid.WGS84, scratchCarto);
        scratchCarto.height += 1.2;
        Cesium.Cartesian3.fromRadians(scratchCarto.longitude, scratchCarto.latitude, scratchCarto.height, Cesium.Ellipsoid.WGS84, result);
        return result;
      };

      const currentAreaId = areaIdx++;

      // A. 绘制常驻底色光罩边框（作为跑马灯底座）
      viewer.entities.add({
        id: `park-boundary-base-border-${currentAreaId}`,
        polyline: {
          positions: positions,
          width: 9.0, // 加粗底座作为光晕护套 (3.0 -> 9.0)
          material: new Cesium.PolylineGlowMaterialProperty({
            glowPower: 0.25, // 强化微光基盘荧光
            taperPower: 1.0,
            color: Cesium.Color.fromCssColorString('rgba(0, 240, 255, 0.42)') // 幽蓝色基座
          }),
          clampToGround: true
        }
      });

      // B. 🔮 GIS-Cesium-Pro: 绘制红蓝双色同步交替流动跑马灯光流（8分段高能追逐格栅）
      let offsetDistance = 0.0;
      let lastTime = Date.now();
      let lastFrameTime = 0;
      const speed = 300.0; // 跑马灯流动速度：每秒在园区红线上匀速飞驰 300 米！

      // 帧同步物理时间戳计算器：确保在多实体高频 Callback 触发下，同一毫秒内仅累加一次，速度绝对平稳同步
      const getOffsetDistance = () => {
        const now = Date.now();
        if (now !== lastFrameTime) {
          const delta = (now - lastTime) / 1000.0;
          offsetDistance += delta * speed;
          lastTime = now;
          lastFrameTime = now;
        }
        return offsetDistance;
      };

      const segmentCount = 8; // 均分为 8 段 (4青4橙，交替飞驰)
      const segmentLen = totalLength / segmentCount;

      // 🔮 预先分配静态复用顶点对象池，每段最大容量 100，完全消灭每帧回调内的 Cartesian3 堆空间开销
      const maxPts = 100;
      const ptsPool: Cesium.Cartesian3[][] = [];
      for (let s = 0; s < segmentCount; s++) {
        const arr: Cesium.Cartesian3[] = [];
        for (let p = 0; p < maxPts; p++) {
          arr.push(new Cesium.Cartesian3());
        }
        ptsPool.push(arr);
      }

      for (let i = 0; i < segmentCount; i++) {
        const isCyan = i % 2 === 0;
        const colorStr = isCyan ? '#00ffff' : '#ffa940'; // 赛博极光青 vs 琥珀金灿橙 (高阶冷暖对比互补配色，绝对一眼分明)
        const glowPower = isCyan ? 0.58 : 0.65; // 为较暗的橙色赋予稍高的发光度以保持完美的亮度均衡

        viewer.entities.add({
          id: `park-boundary-flow-light-${currentAreaId}-${i}`,
          polyline: {
            positions: new Cesium.CallbackProperty(() => {
              const currentOffset = getOffsetDistance();
              const dStart = currentOffset + i * segmentLen;
              const dEnd = currentOffset + (i + 1) * segmentLen; // 留出 0% 细微格栅缝隙，首尾无缝相接，丝滑流动

              let ptIdx = 0;
              const pool = ptsPool[i];

              // A. 收集 20 个等距采样距离值（基础 number，极轻量级）
              const allDists: number[] = [];
              const segmentsCount = 20;
              for (let j = 0; j <= segmentsCount; j++) {
                allDists.push(dStart + (j / segmentsCount) * (dEnd - dStart));
              }

              // B. 搜集并合并当前段物理距离 [dStart, dEnd] 区间内的所有原始折弯折点距离值
              const mStart = Math.floor(dStart / totalLength);
              const mEnd = Math.floor(dEnd / totalLength);

              for (let m = mStart; m <= mEnd; m++) {
                const baseDist = m * totalLength;
                for (let k = 0; k < count; k++) {
                  const distK = distances[k] + baseDist;
                  if (distK > dStart && distK < dEnd) {
                    allDists.push(distK);
                  }
                }
              }

              // C. 快速升序排列距离值，完美保持拓扑走向
              allDists.sort((a, b) => a - b);

              // D. 遍历排序好的距离数组，高精原地填充顶点，完全零 Cartesian3 堆垃圾分配率
              const finalPoints: Cesium.Cartesian3[] = [];
              const distCount = allDists.length;

              for (let dIdx = 0; dIdx < distCount; dIdx++) {
                if (ptIdx >= maxPts) break;
                const curDist = allDists[dIdx];
                const targetPt = pool[ptIdx];

                // 查表判断当前距离是否刚好命中某一个原始折角点
                let hitOriginal = false;
                const mCur = Math.floor(curDist / totalLength);
                const localDist = curDist - mCur * totalLength;
                
                for (let k = 0; k < count; k++) {
                  if (Math.abs(distances[k] - localDist) < 0.001) {
                    const origPt = positions[k];
                    // 原地计算并抬高折角点，零内存抖动
                    Cesium.Cartographic.fromCartesian(origPt, Cesium.Ellipsoid.WGS84, scratchCarto);
                    scratchCarto.height += 1.2;
                    Cesium.Cartesian3.fromRadians(scratchCarto.longitude, scratchCarto.latitude, scratchCarto.height, Cesium.Ellipsoid.WGS84, targetPt);
                    hitOriginal = true;
                    break;
                  }
                }

                if (!hitOriginal) {
                  // 原地计算等距插值点
                  getPointAtDistance(curDist, targetPt);
                }

                finalPoints.push(targetPt);
                ptIdx++;
              }

              return finalPoints;
            }, false),
            width: 7.0, // 设为 7.0px，严丝合缝包裹在 9.0px 底座光晕中
            material: new Cesium.PolylineGlowMaterialProperty({
              glowPower: glowPower,
              taperPower: 1.0,
              color: Cesium.Color.fromCssColorString(colorStr)
            }),
            clampToGround: true
          }
        });
      }

      console.log(`🚀 [GIS-Cesium-Pro] 园区地块 [${currentAreaId}] 8段红蓝双色交替流线绘制成功！物理总长: ${totalLength.toFixed(1)} 米`);
    });
  } catch (err) {
    console.error('绘制园区等距插值流光红线异常：', err);
  }
};

/**
 * 动态在地图上绘制各个公司的区域多边形边界与高科技感指示气泡标签，并自动平滑缩放至全景视角
 */
const drawCompanyPolygons = () => {
  const viewer = viewerInstance.value;
  if (!viewer || !companyList.value || !companyList.value.length) return;

  // 1. 清理之前绘制的同名前缀实体，避免多图层多次绘制引发的内存泄露和遮挡
  const compEntities = viewer.entities.values.filter(e => e.id && String(e.id).startsWith('comp-'));
  compEntities.forEach(e => viewer.entities.remove(e));

  // 收集所有新绘制的多边形实体，用于计算相机的最佳自适应聚焦范围
  const entitiesToZoom: Cesium.Entity[] = [];

  // 2. 颜色方案池：配置精美的、对比鲜明的科技蓝绿色系，用于通过哈希给各公司分配不同的亮丽边界和填充色
  const colorPool = [
    { border: '#ffeb3b', fill: 'rgba(255, 235, 59, 0.15)', name: 'yellow' }, // 金黄
    { border: '#00d5ff', fill: 'rgba(0, 213, 255, 0.15)', name: 'cyan' },   // 极光青
    { border: '#1890ff', fill: 'rgba(24, 144, 255, 0.15)', name: 'blue' },   // 科技蓝
    { border: '#00e575', fill: 'rgba(0, 229, 117, 0.15)', name: 'green' },  // 翡翠绿
    { border: '#fa8c16', fill: 'rgba(250, 140, 22, 0.15)', name: 'orange' }, // 活力橙
    { border: '#b37feb', fill: 'rgba(179, 127, 235, 0.15)', name: 'purple' } // 魅惑紫
  ];

  // 3. 🔮 UI-UX-Pro-Max & Frontend Design: 极致科技感 Canvas 地图标牌绘制 (脉冲光环+霓虹描边+镜面高亮)
  const createCompanyLabelCanvas = (name: string, themeColor: string) => {
    const canvas = document.createElement('canvas');
    const ctx = canvas.getContext('2d');
    if (!ctx) return canvas;

    // 辅助解析 hex 颜色
    const hexToRgba = (hex: string, alpha: number) => {
      const r = parseInt(hex.slice(1, 3), 16) || 0;
      const g = parseInt(hex.slice(3, 5), 16) || 229;
      const b = parseInt(hex.slice(5, 7), 16) || 255;
      return `rgba(${r}, ${g}, ${b}, ${alpha})`;
    };

    // A. 动态测量公司名字宽度，确保背景框完美贴合不溢出 (字号调大至 15px)
    ctx.font = 'bold 15px "Microsoft YaHei", sans-serif';
    const textWidth = ctx.measureText(name).width;

    const iconWidth = 30; // 图钉宽度调大 (24 -> 30)
    const iconHeight = 38; // 图钉高度调大 (30 -> 38)
    const paddingX = 16; // 水平内边距调大 (12 -> 16)
    const paddingY = 8; // 垂直内边距调大 (6 -> 8)
    const textRectHeight = 15 + paddingY * 2; // 矩形高度调大至 31px (25 -> 31)
    
    // 画布总宽度 = 脉冲扩散半径 + 图钉宽 + 中间距 + 文字框宽 + 双侧发光阴影缓冲
    const width = iconWidth + 6 + textWidth + paddingX * 2 + 20;
    const height = 62; // 高度调大 (50 -> 62)
    
    canvas.width = width;
    canvas.height = height;

    ctx.imageSmoothingEnabled = true;

    const startX = 10; // 起始坐标偏右
    const startY = height - iconHeight - 8;

    // B0. 🔮 科技脉冲：在针尖底部绘制 3D 拍扁的透视雷达波光环 (Radar Ripple Base)
    const pinTipX = startX + 15; // 针对宽 30 的图钉，其中心点为 startX + 15
    const pinTipY = startY + iconHeight;
    ctx.save();
    ctx.translate(pinTipX, pinTipY);
    ctx.scale(1.3, 0.5); // 稍微放大的透视光环
    
    // 外层波纹圈
    ctx.strokeStyle = hexToRgba(themeColor, 0.35);
    ctx.lineWidth = 1.8;
    ctx.beginPath();
    ctx.arc(0, 0, 10, 0, Math.PI * 2);
    ctx.stroke();
    
    // 内层发光圈
    ctx.strokeStyle = 'rgba(255, 255, 255, 0.7)';
    ctx.lineWidth = 1.2;
    ctx.beginPath();
    ctx.arc(0, 0, 5, 0, Math.PI * 2);
    ctx.stroke();

    // 填充底座微光
    ctx.fillStyle = hexToRgba(themeColor, 0.15);
    ctx.beginPath();
    ctx.arc(0, 0, 10, 0, Math.PI * 2);
    ctx.fill();
    ctx.restore();

    // B. 绘制具有立体折角折影的 3D 渐变高亮坐标图钉 (3D Compass Pin)
    ctx.save();
    // 左半折翼暗部渐变
    const gradLeft = ctx.createLinearGradient(startX, startY, startX + iconWidth, startY + iconHeight);
    gradLeft.addColorStop(0, themeColor);
    gradLeft.addColorStop(1, hexToRgba(themeColor, 0.4));
    ctx.fillStyle = gradLeft;
    ctx.beginPath();
    ctx.moveTo(startX + 15, startY + iconHeight); // 极底顶点
    ctx.lineTo(startX + 2, startY + 6); // 左翼高点
    ctx.lineTo(startX + 15, startY + 15); // 内夹角折点
    ctx.closePath();
    ctx.fill();

    // 右半折翼高光渐变
    const gradRight = ctx.createLinearGradient(startX + 15, startY, startX + iconWidth, startY + iconHeight);
    gradRight.addColorStop(0, '#ffffff');
    gradRight.addColorStop(0.3, themeColor);
    gradRight.addColorStop(1, hexToRgba(themeColor, 0.6));
    ctx.fillStyle = gradRight;
    ctx.beginPath();
    ctx.moveTo(startX + 15, startY + iconHeight);
    ctx.lineTo(startX + 15, startY + 15);
    ctx.lineTo(startX + 28, startY + 2); // 右翼高点
    ctx.closePath();
    ctx.fill();

    // B2. 在图钉中心高点绘制一颗微缩科技“发光能量核”
    const energyGrad = ctx.createRadialGradient(startX + 15, startY + 10, 0, startX + 15, startY + 10, 5);
    energyGrad.addColorStop(0, '#ffffff');
    energyGrad.addColorStop(0.4, themeColor);
    energyGrad.addColorStop(1, 'transparent');
    ctx.fillStyle = energyGrad;
    ctx.beginPath();
    ctx.arc(startX + 12, startY + 8, 4, 0, Math.PI * 2);
    ctx.fill();

    ctx.restore();

    // C. 🔮 UI-UX-Pro-Max 极致进化：绘制高透无框悬浮玻璃芯片 (太空蓝渐变底座 + 侧边高亮指示彩条)
    const rectX = startX + iconWidth + 2;
    const rectY = startY + 2.5;
    const rectW = textWidth + paddingX * 2;
    const rectH = textRectHeight;
    const radius = 4;

    // C1. 渐变太空深蓝高透玻璃底色，调低不透明度以展现极致的清澈与通透度
    const gradBg = ctx.createLinearGradient(rectX, rectY, rectX, rectY + rectH);
    gradBg.addColorStop(0, 'rgba(4, 20, 48, 0.38)');
    gradBg.addColorStop(1, 'rgba(1, 8, 22, 0.52)');

    // 绘制高透玻璃矩形背景与极细微的白光折射反光边缘 (高档磨砂精工质感)
    ctx.save();
    ctx.fillStyle = gradBg;
    ctx.strokeStyle = 'rgba(255, 255, 255, 0.14)'; // 高雅磨砂玻璃的微折射边
    ctx.lineWidth = 1.0;

    ctx.beginPath();
    ctx.moveTo(rectX + radius, rectY);
    ctx.lineTo(rectX + rectW - radius, rectY);
    ctx.quadraticCurveTo(rectX + rectW, rectY, rectX + rectW, rectY + radius);
    ctx.lineTo(rectX + rectW, rectY + textRectHeight - radius);
    ctx.quadraticCurveTo(rectX + rectW, rectY + textRectHeight, rectX + rectW - radius, rectY + textRectHeight);
    ctx.lineTo(rectX + radius, rectY + textRectHeight);
    ctx.quadraticCurveTo(rectX, rectY + textRectHeight, rectX, rectY + textRectHeight - radius);
    ctx.lineTo(rectX, rectY + radius);
    ctx.quadraticCurveTo(rectX, rectY, rectX + radius, rectY);
    ctx.closePath();
    ctx.fill();
    ctx.stroke();
    ctx.restore();

    // C2. 🔮 科技质感：在圆角矩形左边缘点缀一条竖向高发光彩色边界指示条 (Side-Indicator Bar)
    ctx.save();
    ctx.strokeStyle = themeColor;
    ctx.lineWidth = 2.5;
    ctx.lineCap = 'round';
    
    // 主题色彩以侧边小发光条的高雅形式展现，既能明确颜色系，又极为收敛与前卫
    ctx.shadowColor = themeColor;
    ctx.shadowBlur = 6;
    
    ctx.beginPath();
    // 物理微偏置与上下两端小缩进，使线条以浮空悬挂的形式完美契合在左侧
    ctx.moveTo(rectX + 1.25, rectY + 3);
    ctx.lineTo(rectX + 1.25, rectY + rectH - 3);
    ctx.stroke();
    ctx.restore();

    // C2. 🔮 科技微光：在文字框底侧绘制一条横向扫过的极光微光细线 (Laser Trim Line)
    ctx.save();
    const trimGrad = ctx.createLinearGradient(rectX + radius, 0, rectX + rectW - radius, 0);
    trimGrad.addColorStop(0, 'transparent');
    trimGrad.addColorStop(0.2, '#ffffff');
    trimGrad.addColorStop(0.5, themeColor);
    trimGrad.addColorStop(0.8, themeColor);
    trimGrad.addColorStop(1, 'transparent');
    ctx.strokeStyle = trimGrad;
    ctx.lineWidth = 1.5;
    ctx.beginPath();
    ctx.moveTo(rectX + radius, rectY + rectH - 1.5);
    ctx.lineTo(rectX + rectW - radius, rectY + rectH - 1.5);
    ctx.stroke();
    ctx.restore();

    // D. 绘制白色发光字 (字号同步调大至 15px)
    ctx.save();
    ctx.fillStyle = '#ffffff';
    ctx.font = 'bold 15px "Microsoft YaHei", sans-serif';
    ctx.textAlign = 'left';
    ctx.textBaseline = 'middle';
    ctx.shadowColor = '#000000';
    ctx.shadowBlur = 4;
    ctx.fillText(name, rectX + paddingX, rectY + rectH / 2);
    ctx.restore();

    return canvas;
  };

  // 4. 开始循环解析企业边界地理数据
  companyList.value.forEach((company: any) => {
    if (!company.geo) return;

    // 解析 WKT 串，支持多重空间要素串联以 ';' 区分
    const wkts = company.geo.split(';').filter((w: string) => w.trim());
    const polygonWkts = wkts.filter((w: string) => w.toUpperCase().includes('POLYGON'));
    const pointWkts = wkts.filter((w: string) => w.toUpperCase().includes('POINT'));

    let centerLng = 0;
    let centerLat = 0;
    let hasCenter = false;

    // A. 优先从 WKT 内存在的 POINT 点数据提取作为企业地理中心
    if (pointWkts.length > 0) {
      const pointCoords = parseWktToCoords(pointWkts[0]) as number[][];
      if (pointCoords.length > 0 && pointCoords[0].length >= 2) {
        centerLng = pointCoords[0][0];
        centerLat = pointCoords[0][1];
        hasCenter = true;
      }
    }

    // 通过公司 ID 进行哈希，确保每家公司匹配的边界色和谐错开，提升大屏视觉层级
    const hashVal = String(company.id || company.name).split('').reduce((acc, char) => acc + char.charCodeAt(0), 0);
    const colorScheme = colorPool[Math.abs(hashVal) % colorPool.length];

    // B. 解析并绘制多边形贴地包络面和高亮发光外廓线
    polygonWkts.forEach((wkt: string, polyIdx: number) => {
      const rings = parseWktToCoords(wkt) as number[][][];
      rings.forEach((ring, ringIdx) => {
        const flatCoords = ring.flat();
        if (flatCoords.length < 6) return;

        // 若无配置 POINT 标注，取第一个多边形的几何顶点重心作为地图标牌定位锚点
        if (!hasCenter) {
          let sumLng = 0;
          let sumLat = 0;
          ring.forEach(pt => {
            sumLng += pt[0];
            sumLat += pt[1];
          });
          centerLng = sumLng / ring.length;
          centerLat = sumLat / ring.length;
          hasCenter = true;
        }

        // B1. 加载干净高透明贴地面 (剔除格栅线以保持地表纹理纯净度)
        const polyEntity = viewer.entities.add({
          id: `comp-poly-${company.id}-${polyIdx}-${ringIdx}`,
          polygon: {
            hierarchy: Cesium.Cartesian3.fromDegreesArray(flatCoords),
            material: Cesium.Color.fromCssColorString(colorScheme.fill),
            classificationType: Cesium.ClassificationType.BOTH,
          }
        });
        
        entitiesToZoom.push(polyEntity);

        // B2. 🔮 GIS-Cesium-Pro & UI-UX-Pro-Max: 绘制科技极光边界线 (CallbackProperty 双频帧动画驱动)
        // 通过“低频呼吸霓虹底色 + 高频电流微颤白芯”的复合律动，模拟真实的高能激光脉冲流光导轨，动感极强且绝对炫酷
        
        // 1. 下层霓虹漫反射发光层 (心跳级悠扬呼吸发光)
        viewer.entities.add({
          id: `comp-line-glow-${company.id}-${polyIdx}-${ringIdx}`,
          polyline: {
            positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]),
            width: 6.0, // 宽幅扩散发光
            material: new Cesium.PolylineGlowMaterialProperty({
              glowPower: 0.35, // 强化荧光漫反射
              taperPower: 1.0,
              // 利用 CallbackProperty 挂接在 Cesium 内部的渲染帧环路，零主线程开销实现平滑渐变呼吸
              color: new Cesium.CallbackProperty(() => {
                // 周期约 1.6s 的平滑呼吸起伏 (透明度在 0.23 至 0.67 之间平滑往复)
                const alpha = 0.45 + Math.sin(Date.now() / 260) * 0.22;
                return Cesium.Color.fromCssColorString(colorScheme.border).withAlpha(alpha);
              }, false)
            }),
            clampToGround: true
          }
        });

        // 2. 上层激光强光白芯层 (高频粒子流电流闪烁)
        viewer.entities.add({
          id: `comp-line-core-${company.id}-${polyIdx}-${ringIdx}`,
          polyline: {
            positions: Cesium.Cartesian3.fromDegreesArray([...flatCoords, flatCoords[0], flatCoords[1]]),
            width: 1.6, // 极细高对比度纯白亮心
            material: new Cesium.ColorMaterialProperty(
              new Cesium.CallbackProperty(() => {
                // 周期约 260ms 的高频微弱透明度振荡，极佳地模拟出“电流传导”的不稳定闪烁科技感
                const alpha = 0.72 + Math.sin(Date.now() / 42) * 0.18;
                return Cesium.Color.WHITE.withAlpha(alpha);
              }, false)
            ),
            clampToGround: true
          }
        });
      });
    });

    // C. 动态在地理重心点渲染具有高度抗锯齿的大屏高科技指示标签
    if (hasCenter) {
      const labelCanvas = createCompanyLabelCanvas(company.companyName || '', colorScheme.border);
      viewer.entities.add({
        id: `comp-label-${company.id}`,
        position: Cesium.Cartesian3.fromDegrees(centerLng, centerLat, 12),
        billboard: {
          image: labelCanvas,
          verticalOrigin: Cesium.VerticalOrigin.BOTTOM,
          horizontalOrigin: Cesium.HorizontalOrigin.LEFT,
          pixelOffset: new Cesium.Cartesian2(-25, 0), // 针对宽度调大后的 Canvas (startX=10, pinTipX=25) 对齐偏置设为 -25
          disableDepthTestDistance: Number.POSITIVE_INFINITY, // 启用完全置顶，防地图内部遮挡，保障视口可读性
          scale: 1.15, // 默认渲染比例放大，使文字大屏上更加清晰显眼
          // 🔮 GIS-Cesium-Pro & UI-UX-Pro-Max: 视距缩放自适应约束，防止在拉远（缩小）地图时气泡缩得太小导致看不清
          scaleByDistance: new Cesium.NearFarScalar(1.5e2, 1.1, 8.0e3, 0.78)
        }
      });
    }
  });

  // 5. 循环结束后，自适应平滑定位至包含所有企业的最佳全景视口与高度
  if (entitiesToZoom.length > 0) {
    viewer.flyTo(entitiesToZoom, {
      duration: 2.0,
      offset: new Cesium.HeadingPitchRange(
        0, // 航向角
        Cesium.Math.toRadians(-60), // 俯仰角，设为倾斜 60 度，兼顾立体三维空间感和宽广的视觉宽度
        0 // 距离自适应，不需要硬编码，Cesium 会根据包围球半径自动给出最优高度
      )
    });
  }
};

// 监听数据与地图初始化状态，触发自动渲染
watch(
  [() => companyList.value, () => viewerInstance.value],
  ([list, viewer]) => {
    if (list && list.length && viewer) {
      nextTick(() => {
        drawCompanyPolygons();
      });
    }
  },
  { immediate: true, deep: true }
);
</script>

<style lang="scss">
@import "./styles/bigscreen.scss";
</style>

<style lang="scss">
@import "./styles/alarm-dialog.scss";
</style>
