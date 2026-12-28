<template>
  <el-dialog
    v-model="visible"
    width="1560px"
    append-to-body
    class="bs-comprehensive-dialog"
    :before-close="handleClose"
  >
    <template #header>
      <div class="comprehensive-header flex items-center justify-center">
        <div class="header-decor-left"></div>
        <h2 class="header-title">企 业 综 合 看 板</h2>
        <div class="header-decor-right"></div>
      </div>
    </template>

    <div v-loading="loading" class="comprehensive-body grid grid-cols-3 gap-5">
      <!-- ==================== 1. 左侧面板 ==================== -->
      <div class="panel-left flex flex-col gap-4">
        <!-- 基本信息卡片 -->
        <div class="dashboard-card info-card">
          <div class="card-glow-title">基本信息</div>
          <div class="info-content mt-3 pr-2">
            <h3 class="company-title ellipsis" :title="companyName">{{ companyName || '企业综合看板' }}</h3>
            
            <div class="meta-grid mt-3 grid grid-cols-2 gap-y-2 gap-x-4">
              <div class="meta-item">
                <span class="label">所属行业门类:</span> 
                <span class="val text-cyan">
                  <dict-tag 
                    v-if="dashboardData.industryCaegory !== undefined && dashboardData.industryCaegory !== null" 
                    :options="base_company_record_industry_caegory" 
                    :value="dashboardData.industryCaegory" 
                  />
                  <span v-else class="text-gray-500">--</span>
                </span>
              </div>
              <div class="meta-item">
                <span class="label">所属行业大类:</span> 
                <span class="val text-cyan">
                  <dict-tag 
                    v-if="dashboardData.industryClass !== undefined && dashboardData.industryClass !== null" 
                    :options="base_company_record_industry_class" 
                    :value="dashboardData.industryClass" 
                  />
                  <span v-else class="text-gray-500">--</span>
                </span>
              </div>
              <div class="meta-item">
                <span class="label">企业风险等级:</span> 
                <span class="val">
                  <dict-tag 
                    v-if="dashboardData.riskLevel !== undefined && dashboardData.riskLevel !== null" 
                    :options="base_company_record_risk_level_dic" 
                    :value="dashboardData.riskLevel" 
                  />
                  <span v-else class="text-gray-500">--</span>
                </span>
              </div>
              <div class="meta-item">
                <span class="label">企业面积:</span> 
                <span class="val font-number text-cyan">{{ dashboardData.factoryArea || 0 }} ㎡</span>
              </div>
              <div class="meta-item">
                <span class="label">企业法人:</span> 
                <span class="val text-cyan ellipsis" :title="dashboardData.legalPersonName">{{ dashboardData.legalPersonName || '--' }}</span>
              </div>
              <div class="meta-item">
                <span class="label">企业法人电话:</span> 
                <span class="val text-cyan font-number ellipsis" :title="dashboardData.legalPersonTel">{{ dashboardData.legalPersonTel || '--' }}</span>
              </div>
              <div class="meta-item">
                <span class="label">企业负责人:</span> 
                <span class="val text-cyan ellipsis" :title="dashboardData.leaderPersonName">{{ dashboardData.leaderPersonName || '--' }}</span>
              </div>
              <div class="meta-item">
                <span class="label">企业负责人电话:</span> 
                <span class="val text-cyan font-number ellipsis" :title="dashboardData.leaderPersonTel">{{ dashboardData.leaderPersonTel || '--' }}</span>
              </div>
            </div>

            <!-- 5个发光小状态框 -->
            <div class="status-grid mt-4 grid grid-cols-3 gap-2">
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">🏢</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.tankAreaCount || 0 }}</div><div class="label">罐区</div></div>
              </div>
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">🛢️</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.tankCount || 0 }}</div><div class="label">储罐</div></div>
              </div>
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">📦</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.warehouseAreaCount || 0 }}</div><div class="label">库区</div></div>
              </div>
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">🏪</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.warehouseCount || 0 }}</div><div class="label">仓库</div></div>
              </div>
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">⚙️</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.productionFacilityCount || 0 }}</div><div class="label">生产装置</div></div>
              </div>
              <div class="status-box flex items-center gap-2">
                <div class="glow-icon-wrapper"><i class="icon-cube">⚙️</i></div>
                <div class="status-info"><div class="num font-number">{{ dashboardData.equipmentCount || 0 }}</div><div class="label">设备</div></div>
              </div>
            </div>

            <!-- 🔮 企业人员、第三方单位、第三方人员 (三个全息圆圈进度环，对接真实字段，拒绝Mock) -->
            <div class="hologram-progress-row mt-5 flex justify-evenly items-center">
              <!-- 企业人员 -->
              <div class="hologram-item text-center">
                <el-progress 
                  type="dashboard" 
                  :percentage="100" 
                  :stroke-width="5"
                  color="#00e575"
                  :width="82"
                >
                  <template #default>
                    <span class="progress-val font-number text-green">{{ dashboardData.enterprisePersonCount || 0 }}<span class="unit">人</span></span>
                  </template>
                </el-progress>
                <div class="hologram-label">企业人员</div>
              </div>

              <!-- 第三方单位 -->
              <div class="hologram-item text-center">
                <el-progress 
                  type="dashboard" 
                  :percentage="100" 
                  :stroke-width="5"
                  color="#00ffff"
                  :width="82"
                >
                  <template #default>
                    <span class="progress-val font-number text-cyan">{{ dashboardData.thirdPartyUnitCount || 0 }}<span class="unit">家</span></span>
                  </template>
                </el-progress>
                <div class="hologram-label">第三方单位</div>
              </div>

              <!-- 第三方人员 -->
              <div class="hologram-item text-center">
                <el-progress 
                  type="dashboard" 
                  :percentage="100" 
                  :stroke-width="5"
                  color="#fa8c16"
                  :width="82"
                >
                  <template #default>
                    <span class="progress-val font-number text-orange">{{ dashboardData.thirdPartyPersonCount || 0 }}<span class="unit">人</span></span>
                  </template>
                </el-progress>
                <div class="hologram-label">第三方人员</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 监测点位卡片 -->
        <div class="dashboard-card monitor-card">
          <div class="card-glow-title">监测点位 <span class="sub-alert font-number">{{ dashboardData.alarmingSensorCount || 0 }} 处报警 | 共 {{ dashboardData.totalSensorAlarmCount || 0 }} 处</span></div>
          <div class="monitor-plate-row mt-4 flex justify-between gap-2">
            <!-- 5个椭圆全息物理量 -->
            <div class="oval-hologram flex-1 text-center">
              <div class="num font-number text-cyan">{{ dashboardData.toxicGasSensorCount || 0 }}</div>
              <div class="label ellipsis">有毒有害</div>
              <div class="oval-base"></div>
            </div>
            <div class="oval-hologram flex-1 text-center">
              <div class="num font-number text-cyan">{{ dashboardData.combustibleGasSensorCount || 0 }}</div>
              <div class="label ellipsis">可燃气体</div>
              <div class="oval-base"></div>
            </div>
            <div class="oval-hologram flex-1 text-center">
              <div class="num font-number text-cyan">{{ dashboardData.temperatureSensorCount || 0 }}</div>
              <div class="label ellipsis">温度</div>
              <div class="oval-base"></div>
            </div>
            <div class="oval-hologram flex-1 text-center">
              <div class="num font-number text-cyan">{{ dashboardData.pressureSensorCount || 0 }}</div>
              <div class="label ellipsis">压力</div>
              <div class="oval-base"></div>
            </div>
            <div class="oval-hologram flex-1 text-center">
              <div class="num font-number text-cyan">{{ dashboardData.liquidLevelSensorCount || 0 }}</div>
              <div class="label ellipsis">液位</div>
              <div class="oval-base"></div>
            </div>
          </div>
        </div>
      </div>

      <!-- ==================== 2. 中间面板 ==================== -->
      <div class="panel-center flex flex-col gap-4">
        <!-- 隐患排查 -->
        <div class="dashboard-card trouble-card">
          <div class="card-glow-title">隐患排查</div>
          <div class="flex items-center justify-between mt-3 gap-2">
            <!-- 左侧圆环 -->
            <div class="trouble-scanner-circle text-center">
              <el-progress 
                type="circle" 
                :percentage="100" 
                :stroke-width="6"
                color="#00ffff"
                :width="96"
              >
                <template #default>
                  <div class="inner-val font-number text-cyan">{{ totalTroubles }}</div>
                  <div class="inner-label">全部隐患</div>
                </template>
              </el-progress>
            </div>
            <!-- 右侧列表参数 -->
            <div class="trouble-list flex-1 flex flex-col gap-2">
              <div class="trouble-row flex items-center justify-between border-b border-cyan-900/30 pb-2">
                <span class="label font-bold text-red-glow">重大隐患</span>
                <div class="flex gap-4">
                  <span class="val">待整改 <span class="font-number text-red">{{ dashboardData.majorDangerPendingCount || 0 }}</span></span>
                  <span class="val">已整改 <span class="font-number text-green">{{ dashboardData.majorDangerRectifiedCount || 0 }}</span></span>
                </div>
              </div>
              <div class="trouble-row flex items-center justify-between">
                <span class="label font-bold text-yellow-glow">一般隐患</span>
                <div class="flex gap-4">
                  <span class="val">待整改 <span class="font-number text-yellow">{{ dashboardData.generalDangerPendingCount || 0 }}</span></span>
                  <span class="val">已整改 <span class="font-number text-green">{{ dashboardData.generalDangerRectifiedCount || 0 }}</span></span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 双预防运行效果 -->
        <div class="dashboard-card prev-card">
          <div class="card-glow-title">双预防运行效果</div>
          <div class="flex items-center justify-between mt-4">
            <!-- 运行结果大字 -->
            <div class="prev-result-box text-center pr-4">
              <div class="result-title">运行结果</div>
              <div class="result-val font-bold text-cyan-glow">{{ dashboardData.latestOperationEffect?.evaluateLevel || '--' }}</div>
            </div>
            <!-- 右侧三个进度长条 -->
            <div class="prev-progress-list flex-1 flex flex-col gap-3">
              <div class="prev-prog-item">
                <div class="flex justify-between text-xs mb-1">
                  <span>风险分析完成率</span>
                  <span class="font-number">{{ dashboardData.latestOperationEffect?.riskAnalysisRate || 0 }}%</span>
                </div>
                <el-progress :percentage="Number(dashboardData.latestOperationEffect?.riskAnalysisRate) || 0" :stroke-width="5" color="#1890ff" :show-text="false" />
              </div>
              <div class="prev-prog-item">
                <div class="flex justify-between text-xs mb-1">
                  <span>排查任务完成率</span>
                  <span class="font-number">{{ dashboardData.latestOperationEffect?.taskCompletionRate || 0 }}%</span>
                </div>
                <el-progress :percentage="Number(dashboardData.latestOperationEffect?.taskCompletionRate) || 0" :stroke-width="5" color="#00ffff" :show-text="false" />
              </div>
              <div class="prev-prog-item">
                <div class="flex justify-between text-xs mb-1">
                  <span>隐患整改完成率</span>
                  <span class="font-number">{{ dashboardData.latestOperationEffect?.dangerRectificationRate || 0 }}%</span>
                </div>
                <el-progress :percentage="Number(dashboardData.latestOperationEffect?.dangerRectificationRate) || 0" :stroke-width="5" color="#00e575" :show-text="false" />
              </div>
            </div>
          </div>
        </div>

        <!-- 特殊作业 (8项核心特种作业票百分百动态闭环渲染) -->
        <div class="dashboard-card work-card">
          <div class="card-glow-title flex justify-between items-center">
            <span>特殊作业</span>
            <span class="sub-alert font-number text-cyan-glow">总数: {{ dashboardData.totalWorkTicketCount || 0 }}</span>
          </div>
          <div class="work-hex-grid mt-4 grid grid-cols-2 gap-3">
            <div v-for="item in workItems" :key="item.name" class="work-hex-item flex items-center justify-between">
              <div class="left-box flex items-center gap-2">
                <span class="icon-hex" :style="{ color: item.color }">🔷</span>
                <span class="name text-xs">{{ item.name }}</span>
              </div>
              <span class="val font-number text-cyan-glow">{{ item.value }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- ==================== 3. 右侧面板 ==================== -->
      <div class="panel-right flex flex-col gap-4">
        <!-- 重大危险源 -->
        <div class="dashboard-card hazard-card">
          <div class="card-glow-title flex justify-between items-center">
            <span>重大危险源</span>
            <span class="sub-alert font-number text-cyan-glow">总数: {{ dashboardData.totalHazardCount || 0 }}</span>
          </div>
          <!-- 四级盾牌 -->
          <div class="shield-row mt-4 flex justify-between">
            <div class="shield-item flex-1 text-center">
              <div class="shield-icon icon-red font-number">{{ dashboardData.hazardLevel1Count || 0 }}</div>
              <div class="shield-label text-xs mt-1">一级</div>
            </div>
            <div class="shield-item flex-1 text-center">
              <div class="shield-icon icon-orange font-number">{{ dashboardData.hazardLevel2Count || 0 }}</div>
              <div class="shield-label text-xs mt-1">二级</div>
            </div>
            <div class="shield-item flex-1 text-center">
              <div class="shield-icon icon-yellow font-number">{{ dashboardData.hazardLevel3Count || 0 }}</div>
              <div class="shield-label text-xs mt-1">三级</div>
            </div>
            <div class="shield-item flex-1 text-center">
              <div class="shield-icon icon-blue font-number">{{ dashboardData.hazardLevel4Count || 0 }}</div>
              <div class="shield-label text-xs mt-1">四级</div>
            </div>
          </div>
        </div>

        <!-- 重点监管危化品 -->
        <div class="dashboard-card chemicals-card">
          <div class="card-glow-title flex justify-between items-center text-xs">
            <span>重点监管危化品</span>
            <span class="font-number text-cyan-glow">共{{ (dashboardData.keyChemicals || []).length }}种</span>
          </div>
          <div class="mini-tbody scroll-container mt-2">
            <ul v-if="(dashboardData.keyChemicals || []).length > 0" class="mini-list flex flex-col gap-1">
              <li v-for="(c, i) in dashboardData.keyChemicals" :key="i" class="list-row text-xs ellipsis" :title="c && (c.name || c)">{{ Number(i) + 1 }}. {{ c && (c.sdsName || c.alias || '') }}</li>
            </ul>
            <div v-else class="empty-plate text-center py-4">
              <div class="text-xs text-gray-500 mt-1">暂无数据</div>
            </div>
          </div>
        </div>

        <!-- 重点监管工艺 -->
        <div class="dashboard-card processes-card">
          <div class="card-glow-title flex justify-between items-center text-xs">
            <span>重点监管工艺</span>
            <span class="font-number text-cyan-glow">共{{ (dashboardData.keyProcesses || []).length }}种</span>
          </div>
          <div class="mini-tbody scroll-container mt-2">
            <ul v-if="(dashboardData.keyProcesses || []).length > 0" class="mini-list flex flex-col gap-1">
              <li v-for="(p, i) in dashboardData.keyProcesses" :key="i" class="list-row text-xs ellipsis" :title="p && (p.name || p)">{{ Number(i) + 1 }}. {{ p && (p.processName || '') }}</li>
            </ul>
            <div v-else class="empty-plate text-center py-4">
              <div class="text-xs text-gray-500 mt-1">暂无数据</div>
            </div>
          </div>
        </div>

        <!-- 视频点位 -->
        <div class="dashboard-card video-card">
          <div class="card-glow-title flex justify-between items-center">
            <span>视频点位</span>
            <span class="font-number text-cyan-glow">共{{ (dashboardData.videoAlarms || []).length }}处 | {{ dashboardData.currentVideoAlarmCount || 0 }}处报警</span>
          </div>
          <div class="video-list-container scroll-container mt-3">
            <ul v-if="dashboardData.videoAlarms && dashboardData.videoAlarms.length > 0" class="video-list flex flex-col gap-2">
              <li v-for="(v, i) in dashboardData.videoAlarms" :key="i" class="video-row flex flex-col text-xs border-b border-cyan-950/20 pb-2">
                <!-- 第一行：名称与在线状态 -->
                <div class="flex justify-between items-center w-full">
                  <span class="name ellipsis pr-2 flex-1 font-bold" :title="v.name || v.videoName || v.address || v.videoCode">{{ Number(i) + 1 }}. {{ v.videoName || v.videoCode || '未命名视频点' }}</span>
                  <!-- <span class="state flex-shrink-0" :class="v.online !== false ? 'text-green' : 'text-gray-500'">{{ v.online !== false ? '在线' : '离线' }}</span> -->
                </div>
                <!-- 第二行：科技全息报警/处置小徽章 (仅当存在报警数据时展示) -->
                <div v-if="v.alarmType !== undefined || v.alarmStatus !== undefined || v.dealStatus !== undefined" class="flex gap-2 mt-1.5 items-center flex-wrap">
                  <div v-if="v.alarmType !== undefined && v.alarmType !== null" class="mini-badge-wrapper scale-90 origin-left">
                    <span class="badge-label">类型:</span>
                    <dict-tag :options="alarm_video_alarm_record_alarm_type" :value="v.alarmType" class="inline-block" />
                  </div>
                  <div v-if="v.alarmStatus !== undefined && v.alarmStatus !== null" class="mini-badge-wrapper scale-90 origin-left">
                    <span class="badge-label">状态:</span>
                    <dict-tag :options="alarm_sensor_alarm_record_alarm_state" :value="v.alarmStatus" class="inline-block" />
                  </div>
                  <div v-if="v.dealStatus !== undefined && v.dealStatus !== null" class="mini-badge-wrapper scale-90 origin-left">
                    <span class="badge-label">处置:</span>
                    <dict-tag :options="alarm_sensor_alarm_record_deal_status" :value="v.dealStatus" class="inline-block" />
                  </div>
                </div>
              </li>
            </ul>
            <div v-else class="empty-plate text-center py-6">
              <div class="text-xs text-gray-500 mt-1">暂无数据</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch, getCurrentInstance, toRefs } from 'vue';
import { getComprehensiveDashboard } from '@/api/bigscreen/index';

const props = defineProps<{
  visible: boolean;
  companyId: string | number | null;
  companyName: string;
}>();

const emit = defineEmits<{
  (e: 'update:visible', val: boolean): void;
}>();

const visible = ref(props.visible);
const loading = ref(false);
const dashboardData = ref<any>({});

// 🔮 获取全局字典代理，高内聚自主控制
const { proxy } = getCurrentInstance() as any;
const { 
  base_company_record_company_type_dic,
  base_company_record_risk_level_dic,
  base_company_record_industry_caegory,
  base_company_record_industry_class,
  alarm_sensor_alarm_record_alarm_state,
  alarm_video_alarm_record_alarm_type,
  alarm_sensor_alarm_record_deal_status
} = toRefs(proxy.useDict(
  'base_company_record_company_type_dic',
  'base_company_record_risk_level_dic',
  'base_company_record_industry_caegory',
  'base_company_record_industry_class',
  'alarm_sensor_alarm_record_alarm_state',
  'alarm_video_alarm_record_alarm_type',
  'alarm_sensor_alarm_record_deal_status'
));

// 🔮 隐患总数实时求和计算 (重大待/已整改 + 一般待/已整改)
const totalTroubles = computed(() => {
  const d = dashboardData.value;
  return (Number(d.majorDangerPendingCount) || 0) +
         (Number(d.majorDangerRectifiedCount) || 0) +
         (Number(d.generalDangerPendingCount) || 0) +
         (Number(d.generalDangerRectifiedCount) || 0);
});

// 🔮 8项核心特殊作业票动态绑定
const workItems = computed(() => {
  const d = dashboardData.value;
  return [
    { name: '动火作业', value: d.fireWorkCount || 0, color: '#ff4d4f' },
    { name: '受限空间', value: d.spaceWorkCount || 0, color: '#1890ff' },
    { name: '高处作业', value: d.highWorkCount || 0, color: '#1890ff' },
    { name: '临时用电', value: d.electricWorkCount || 0, color: '#00ffff' },
    { name: '吊装作业', value: d.liftWorkCount || 0, color: '#00e575' },
    { name: '盲板抽堵', value: d.blindWorkCount || 0, color: '#00e575' },
    { name: '动土作业', value: d.groundWorkCount || 0, color: '#00e575' },
    { name: '断路作业', value: d.breakerWorkCount || 0, color: '#1890ff' }
  ];
});

// 🔮 异步加载综合看板数据 (按用户要求：传参调整为 tenantId，百分百杜绝 Mock 数据)
const getDashboardData = async () => {
  if (!props.companyId) return;
  loading.value = true;
  try {
    const res = await getComprehensiveDashboard({ tenantId: props.companyId });
    dashboardData.value = res?.data || {};
  } catch (e) {
    console.error('获取企业综合看板接口失败：', e);
  } finally {
    loading.value = false;
  }
};

const handleClose = () => {
  emit('update:visible', false);
};

watch(
  () => props.visible,
  (newVal) => {
    visible.value = newVal;
    if (newVal) {
      dashboardData.value = {};
      getDashboardData();
    }
  }
);

watch(
  () => visible.value,
  (newVal) => {
    emit('update:visible', newVal);
  }
);
</script>

<style lang="scss">
/* 🔮 UI-UX-Pro-Max: 至尊级太空蓝 1:1 复刻“企业综合看板”Dialog 视觉重写样式表 */
.el-overlay {
  .bs-comprehensive-dialog {
    height: 840px !important; /* 大屏黄金总高度 */
    background: linear-gradient(135deg, rgba(2, 14, 43, 0.96) 0%, rgba(1, 8, 30, 0.99) 100%) !important;
    border: 1px solid rgba(0, 229, 255, 0.35) !important;
    box-shadow: 0 0 35px rgba(0, 229, 255, 0.4) !important;
    backdrop-filter: blur(15px) !important;
    border-radius: 8px !important;
    padding: 0;
    overflow: hidden !important; /* 封锁 Dialog 整体外溢滚动 */

    .el-dialog__header {
      margin-right: 0 !important;
      padding: 16px 24px 12px !important;
      border-bottom: 1px solid rgba(0, 229, 255, 0.2) !important;
      position: relative !important;
    }

    /* 1:1 复刻右上角红圈关闭按钮 */
    .el-dialog__headerbtn {
      background-color: rgba(255, 77, 79, 0.15) !important;
      border: 1px solid rgba(255, 77, 79, 0.4) !important;
      border-radius: 50% !important;
      width: 22px !important;
      height: 22px !important;
      display: flex !important;
      align-items: center !important;
      justify-content: center !important;
      top: 18px !important;
      right: 20px !important;
      transition: all 0.3s ease !important;
      
      &:hover {
        background-color: rgba(255, 77, 79, 0.6) !important;
        border-color: rgba(255, 77, 79, 0.8) !important;
        transform: scale(1.08);
        .el-dialog__close {
          color: #ffffff !important;
        }
      }
      .el-dialog__close {
        color: rgba(255, 255, 255, 0.85) !important;
        font-size: 11px !important;
        font-weight: bold !important;
      }
    }

    .el-dialog__body {
      padding: 20px 24px 24px !important;
      color: #fff;
      height: calc(840px - 62px) !important; /* 扣除 Header 高度，保证 body 包含内边距正好撑满剩余高度 */
      box-sizing: border-box !important;
    }

    /* 全息科技标题 */
    .comprehensive-header {
      .header-title {
        font-size: 22px !important;
        font-weight: bold !important;
        color: #00ffff !important;
        text-shadow: 0 0 15px rgba(0, 255, 255, 0.6) !important;
        letter-spacing: 4px !important;
        margin: 0;
      }
      .header-decor-left, .header-decor-right {
        width: 60px;
        height: 2px;
        background: linear-gradient(to left, #00ffff, transparent);
        margin: 0 15px;
      }
      .header-decor-right {
        background: linear-gradient(to right, #00ffff, transparent);
      }
    }

    /* 大屏科技卡片基底 */
    .dashboard-card {
      background: rgba(4, 24, 60, 0.4) !important;
      border: 1px solid rgba(0, 229, 255, 0.15) !important;
      border-radius: 6px !important;
      padding: 16px !important;
      box-shadow: inset 0 0 15px rgba(0, 229, 255, 0.08) !important;
      transition: all 0.3s ease;
      box-sizing: border-box !important;
      
      &:hover {
        border-color: rgba(0, 229, 255, 0.3) !important;
        box-shadow: inset 0 0 20px rgba(0, 229, 255, 0.12), 0 0 15px rgba(0, 229, 255, 0.05) !important;
      }
    }

    .card-glow-title {
      font-size: 14px !important;
      font-weight: bold !important;
      color: #00ffff !important;
      text-shadow: 0 0 8px rgba(0, 255, 255, 0.4) !important;
      border-left: 3px solid #00ffff;
      padding-left: 8px;
      line-height: 1.2;

      .sub-alert {
        float: right;
        font-weight: normal;
        font-size: 12px;
        color: #7eb8d4;
        text-shadow: none;
      }
    }

    /* 🔮 三列网格与弹性分布 */
    .comprehensive-body {
      height: 100%;
      display: grid !important;
      grid-template-columns: repeat(3, 1fr) !important;
      gap: 20px !important;
    }

    .panel-left, .panel-center, .panel-right {
      height: 100% !important;
      display: flex !important;
      flex-direction: column !important;
      gap: 16px !important;
      overflow: hidden !important;
    }

    /* 🔮 左侧面板精密高度 */
    .info-card {
      flex: 1 !important; /* 自动拉伸 */
      display: flex !important;
      flex-direction: column !important;
      
      .info-content {
        flex: 1 !important;
        display: flex !important;
        flex-direction: column !important;
        justify-content: space-between !important;
      }
    }
    .monitor-card {
      height: 195px !important; /* 固定高度 */
    }

    /* 🔮 中间面板精密高度 */
    .trouble-card {
      height: 195px !important; /* 固定高度 */
    }
    .prev-card {
      height: 210px !important; /* 固定高度 */
    }
    .work-card {
      flex: 1 !important; /* 自动拉伸 */
    }

    /* 🔮 右侧面板精密高度 */
    .hazard-card {
      height: 132px !important; /* 固定高度 */
    }
    .chemicals-card {
      height: 164px !important; /* 固定高度 */
      
      .mini-tbody {
        height: 102px !important; /* 内部高度精准适配 */
      }
    }
    .processes-card {
      height: 164px !important; /* 固定高度 */
      
      .mini-tbody {
        height: 102px !important; /* 内部高度精准适配 */
      }
    }
    .video-card {
      flex: 1 !important; /* 自动拉伸 */
      display: flex !important;
      flex-direction: column !important;
      
      .video-list-container {
        flex: 1 !important;
        height: calc(100% - 38px) !important; /* 内部列表高度自适应拉伸并滚动 */
        overflow-y: auto !important;
      }
    }

    /* 1. 基本信息排版 */
    .company-title {
      font-size: 17px !important;
      font-weight: bold !important;
      color: #ffffff;
      margin: 0;
    }
    
    .meta-grid {
      .meta-item {
        font-size: 12px;
        display: flex;
        align-items: center;
        gap: 6px;
        .label {
          color: #7eb8d4;
        }
        .val {
          color: #ffffff;
        }
      }
    }

    /* 五个发光状态框 */
    .status-grid {
      .status-box {
        background: rgba(2, 14, 43, 0.6);
        border: 1px solid rgba(0, 229, 255, 0.1);
        border-radius: 4px;
        padding: 6px 10px;
        
        .glow-icon-wrapper {
          width: 28px;
          height: 28px;
          background: rgba(0, 229, 255, 0.1);
          border-radius: 4px;
          display: flex;
          align-items: center;
          justify-content: center;
          font-size: 14px;
          box-shadow: 0 0 8px rgba(0, 229, 255, 0.2);
        }

        .status-info {
          .num {
            font-size: 13px;
            font-weight: bold;
            color: #00e575;
          }
          .label {
            font-size: 10px;
            color: #7eb8d4;
          }
        }
      }
    }

    /* 全息进度圆环 */
    .hologram-progress-row {
      .hologram-item {
        .el-progress {
          --el-progress-bg-color: rgba(2, 14, 43, 0.7) !important;
          .progress-val {
            font-size: 13px;
            font-weight: bold;
            color: #fff;
            
            &.text-green { color: #00e575; }
            &.text-cyan { color: #00ffff; }
            &.text-orange { color: #fa8c16; }

            .unit {
              font-size: 9px;
              color: #7eb8d4;
              margin-left: 1px;
            }
          }
        }
        .hologram-label {
          font-size: 11px;
          color: #7eb8d4;
          margin-top: 6px;
        }
      }
    }

    /* 2. 监测点位椭圆底座 */
    .monitor-plate-row {
      .oval-hologram {
        position: relative;
        padding-bottom: 12px;
        
        .num {
          font-size: 16px;
          font-weight: bold;
          text-shadow: 0 0 8px rgba(0, 255, 255, 0.5);
          position: relative;
          z-index: 2;
        }
        .label {
          font-size: 10px;
          color: #7eb8d4;
          position: relative;
          z-index: 2;
          margin-top: 2px;
        }
        .oval-base {
          width: 80%;
          height: 12px;
          background: radial-gradient(ellipse, rgba(0, 229, 255, 0.4) 0%, transparent 70%);
          border: 1px solid rgba(0, 229, 255, 0.25);
          border-radius: 50%;
          margin: 6px auto 0;
          box-shadow: 0 0 10px rgba(0, 229, 255, 0.3);
          z-index: 1;
        }
      }
    }

    /* 3. 隐患排查进度条 */
    .trouble-scanner-circle {
      .el-progress {
        --el-progress-bg-color: rgba(2, 14, 43, 0.7) !important;
        .inner-val {
          font-size: 18px;
          font-weight: bold;
          text-shadow: 0 0 8px rgba(0, 255, 255, 0.5);
        }
        .inner-label {
          font-size: 10px;
          color: #7eb8d4;
        }
      }
    }

    .trouble-list {
      .trouble-row {
        .label {
          font-size: 12px;
          &.text-red-glow {
            color: #ff4d4f;
            text-shadow: 0 0 6px rgba(255, 77, 79, 0.4);
          }
          &.text-yellow-glow {
            color: #ffd700;
            text-shadow: 0 0 6px rgba(255, 215, 0, 0.4);
          }
        }
        .val {
          font-size: 11px;
          color: #7eb8d4;
          span {
            font-size: 12px;
            font-weight: bold;
            margin-left: 2px;
            &.text-red { color: #ff4d4f; }
            &.text-yellow { color: #ffd200; }
            &.text-green { color: #00e575; }
          }
        }
      }
    }

    /* 4. 双预防运行效果 */
    .prev-result-box {
      border-right: 1px dashed rgba(0, 229, 255, 0.2);
      .result-title {
        font-size: 11px;
        color: #7eb8d4;
      }
      .result-val {
        font-size: 18px;
        color: #00ffff;
        text-shadow: 0 0 8px rgba(0, 255, 255, 0.6);
        margin-top: 4px;
      }
    }

    .prev-progress-list {
      .prev-prog-item {
        span {
          color: #7eb8d4;
        }
        .el-progress {
          background-color: rgba(2, 14, 43, 0.6) !important;
          .el-progress-bar__inner {
            box-shadow: 0 0 8px var(--el-progress-color) !important;
          }
        }
      }
    }

    /* 5. 特殊作业 */
    .work-hex-grid {
      .work-hex-item {
        background: linear-gradient(90deg, rgba(2, 18, 50, 0.7) 0%, rgba(2, 18, 50, 0.2) 100%);
        border-left: 3px solid #1890ff;
        padding: 6px 12px;
        border-radius: 0 4px 4px 0;
        
        .icon-hex {
          font-size: 9px;
          text-shadow: 0 0 6px #1890ff;
        }
        .name {
          color: #7eb8d4;
        }
        .val {
          font-size: 13px;
          font-weight: bold;
          color: #00ffff;
          text-shadow: 0 0 8px rgba(0, 255, 255, 0.5);
        }
      }
    }

    /* 6. 重大危险源盾牌徽章 */
    .shield-row {
      .shield-item {
        .shield-icon {
          width: 44px;
          height: 48px;
          line-height: 46px;
          margin: 0 auto;
          font-size: 15px;
          font-weight: bold;
          background-size: 100% 100%;
          background-repeat: no-repeat;
          
          &.icon-red {
            background-image: url('data:image/svg+xml;utf8,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 28" fill="none"><path d="M12 2L3 5v8c0 5.5 3.8 10.7 9 12 5.2-1.3 9-6.5 9-12V5l-9-3z" fill="rgba(255,77,79,0.15)" stroke="%23ff4d4f" stroke-width="1.5"/></svg>');
            color: #ff4d4f;
            text-shadow: 0 0 8px rgba(255, 77, 79, 0.6);
          }
          &.icon-orange {
            background-image: url('data:image/svg+xml;utf8,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 28" fill="none"><path d="M12 2L3 5v8c0 5.5 3.8 10.7 9 12 5.2-1.3 9-6.5 9-12V5l-9-3z" fill="rgba(250,140,22,0.15)" stroke="%23fa8c16" stroke-width="1.5"/></svg>');
            color: #fa8c16;
            text-shadow: 0 0 8px rgba(250, 140, 22, 0.6);
          }
          &.icon-yellow {
            background-image: url('data:image/svg+xml;utf8,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 28" fill="none"><path d="M12 2L3 5v8c0 5.5 3.8 10.7 9 12 5.2-1.3 9-6.5 9-12V5l-9-3z" fill="rgba(255,210,0,0.15)" stroke="%23ffd200" stroke-width="1.5"/></svg>');
            color: #ffd200;
            text-shadow: 0 0 8px rgba(255, 210, 0, 0.6);
          }
          &.icon-blue {
            background-image: url('data:image/svg+xml;utf8,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 28" fill="none"><path d="M12 2L3 5v8c0 5.5 3.8 10.7 9 12 5.2-1.3 9-6.5 9-12V5l-9-3z" fill="rgba(24,144,255,0.15)" stroke="%231890ff" stroke-width="1.5"/></svg>');
            color: #1890ff;
            text-shadow: 0 0 8px rgba(24, 144, 255, 0.6);
          }
        }
        .shield-label {
          color: #7eb8d4;
        }
      }
    }

    /* 7. 危化品 & 工艺 & 视频列表滚动条科幻定制 */
    .mini-tbody, .video-list-container {
      overflow-y: auto;
      
      &::-webkit-scrollbar {
        width: 3px !important;
      }
      &::-webkit-scrollbar-thumb {
        background: rgba(0, 229, 255, 0.3) !important;
        border-radius: 2px !important;
      }
      &::-webkit-scrollbar-track {
        background: transparent !important;
      }
      
      .list-row {
        color: #ffffff;
        padding: 3px 6px;
        background: rgba(2, 14, 43, 0.4);
        border-radius: 2px;
        margin-bottom: 2px;
        border-left: 2px solid rgba(0, 229, 255, 0.2);
        
        &:hover {
          background: rgba(0, 229, 255, 0.08);
          border-left-color: #00ffff;
        }
      }
      
      .video-row {
        .name {
          color: #ffffff;
        }
        .state {
          font-weight: bold;
          &.text-green { color: #00e575; }
        }
        
        /* 🔮 UI-UX-Pro-Max: 科幻高透全息微型徽章装饰 */
        .mini-badge-wrapper {
          display: inline-flex;
          align-items: center;
          gap: 4px;
          background: rgba(0, 229, 255, 0.04);
          border: 1px solid rgba(0, 229, 255, 0.15);
          padding: 1px 5px;
          border-radius: 3px;
          box-shadow: inset 0 0 6px rgba(0, 229, 255, 0.05);
          
          .badge-label {
            color: rgba(0, 229, 255, 0.55);
            font-size: 9px;
            font-weight: bold;
          }
          
          /* 彻底抹除 Ruoyi 原版 el-tag 各种大背景边框，使之自然且科幻地融入 */
          .el-tag {
            background-color: transparent !important;
            border: none !important;
            padding: 0 !important;
            height: auto !important;
            line-height: 1.1 !important;
            font-size: 9px !important;
            font-weight: bold !important;
            color: #ffffff !important;
            
            /* 针对不同类型的风险内置高辨识度流光字体投影 */
            &.el-tag--danger, &[class*="danger"] {
              color: #ff4d4f !important;
              text-shadow: 0 0 6px rgba(255, 77, 79, 0.6);
            }
            &.el-tag--warning, &[class*="warning"] {
              color: #fa8c16 !important;
              text-shadow: 0 0 6px rgba(250, 140, 22, 0.6);
            }
            &.el-tag--success, &[class*="success"] {
              color: #00e575 !important;
              text-shadow: 0 0 6px rgba(0, 229, 117, 0.6);
            }
            &.el-tag--info, &[class*="info"] {
              color: #1890ff !important;
              text-shadow: 0 0 6px rgba(24, 144, 255, 0.6);
            }
          }
        }
      }
    }

    .empty-plate {
      .text-gray-500 {
        color: rgba(255, 255, 255, 0.25) !important;
      }
    }
  }
}
</style>
