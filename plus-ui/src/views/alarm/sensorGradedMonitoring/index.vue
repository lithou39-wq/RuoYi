<template>
  <div class="p-2">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="20" class="mb-[10px]">
      <el-col :lg="8" :md="8" :sm="24" :xs="24" class="mb-[10px]">
        <div class="stat-card stat-card--level1">
          <div class="stat-card__header">
            <span class="stat-card__dot" />
            <span class="stat-card__title">一级报警（高高/低低）</span>
          </div>
          <div class="stat-card__number">{{ statistics[0]?.count || 0 }}</div>
        </div>
      </el-col>
      <el-col :lg="8" :md="8" :sm="24" :xs="24" class="mb-[10px]">
        <div class="stat-card stat-card--level2">
          <div class="stat-card__header">
            <span class="stat-card__dot" />
            <span class="stat-card__title">二级报警（高报警）</span>
          </div>
          <div class="stat-card__number">{{ statistics[1]?.count || 0 }}</div>
        </div>
      </el-col>
      <el-col :lg="8" :md="8" :sm="24" :xs="24" class="mb-[10px]">
        <div class="stat-card stat-card--level3">
          <div class="stat-card__header">
            <span class="stat-card__dot" />
            <span class="stat-card__title">三级报警（低报警）</span>
          </div>
          <div class="stat-card__number">{{ statistics[2]?.count || 0 }}</div>
        </div>
      </el-col>
    </el-row>

    <!-- 报警统计 + 企业排行 -->
    <el-row :gutter="20" class="mb-[10px]">
      <el-col :lg="16" :md="16" :sm="24" :xs="24" class="mb-[10px]">
        <el-card shadow="never">
          <template #header>
            <span class="card-title">报警统计</span>
          </template>
          <el-table v-loading="statLoading" :data="statistics" border>
            <el-table-column label="报警级别" align="center" prop="levelName" min-width="120">
              <template #default="scope">
                <span class="level-tag" :class="'level-tag--' + scope.row.level">{{ scope.row.levelName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="数量" align="center" prop="count" min-width="120" />
            <el-table-column label="占比" align="center" prop="ratio" min-width="120" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :lg="8" :md="8" :sm="24" :xs="24" class="mb-[10px]">
        <el-card shadow="never">
          <template #header>
            <span class="card-title">
              <el-icon class="mr-1"><WarningFilled /></el-icon>
              企业报警排行 TOP 3
            </span>
          </template>
          <div v-loading="rankLoading" class="rank-list">
            <div v-for="(item, index) in companyRank" :key="index" class="rank-item">
              <div class="rank-badge" :class="'rank-badge--' + (index + 1)">{{ index + 1 }}</div>
              <div class="rank-info">
                <div class="rank-name">{{ item.companyName }}</div>
                <div class="rank-count">{{ item.alarmCount }}条报警</div>
              </div>
            </div>
            <el-empty v-if="!companyRank.length" description="暂无数据" :image-size="60" />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 实时报警列表 -->
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span class="card-title">实时报警列表</span>
          <el-button type="primary" icon="Refresh" :loading="realtimeLoading" @click="handleRefresh">刷新数据</el-button>
        </div>
      </template>
      <el-table v-loading="realtimeLoading" border :data="realtimeList">
        <el-table-column label="报警级别" align="center" width="100">
          <template #default="scope">
            <span class="level-tag" :class="'level-tag--' + scope.row.alarmLeve">第{{ scope.row.alarmLeve }}级</span>
          </template>
        </el-table-column>
        <el-table-column label="企业名称" align="center" prop="companyName" show-overflow-tooltip />
        <el-table-column label="传感器名称" align="center" prop="indicatorName" show-overflow-tooltip />
        <el-table-column label="设备/位号" align="center" prop="poiNameAddNum" show-overflow-tooltip />
        <el-table-column label="当前值" align="center" prop="indicatorValue" />
        <el-table-column label="报警类型" align="center" prop="alarmType" width="120">
          <template #default="scope">
            <dict-tag :options="alarm_sensor_alarm_record_alarm_type" :value="scope.row.alarmType" />
          </template>
        </el-table-column>
        <el-table-column label="报警时间" align="center" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.alarmStartTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" prop="alarmState" width="100">
          <template #default="scope">
            <span v-if="scope.row.alarmState === 0" class="alarm-state">
              <el-icon class="alarm-state__icon"><WarningFilled /></el-icon>
              报警中
            </span>
            <span v-else class="alarm-state alarm-state--end">已结束</span>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="SensorGradedMonitoring" lang="ts">
import { ref, onMounted } from 'vue';
import { WarningFilled } from '@element-plus/icons-vue';
import { getSensorPushCount } from '@/api/alarm/sensorGradedMonitoring';
import { AlarmSensorVO, CompanyAlarmVO, AlarmSensorPushCountVO } from '@/api/alarm/sensorGradedMonitoring/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { alarm_sensor_alarm_record_alarm_type } = toRefs<any>(
  proxy?.useDict('alarm_sensor_alarm_record_alarm_type')
);

interface StatItem {
  level: number;
  levelName: string;
  count: number;
  ratio: string;
}

// 报警统计
const statLoading = ref(true);
const statistics = ref<StatItem[]>([]);

// 企业排行
const rankLoading = ref(true);
const companyRank = ref<CompanyAlarmVO[]>([]);

// 实时报警列表
const realtimeLoading = ref(true);
const realtimeList = ref<AlarmSensorVO[]>([]);

/** 查询所有数据 */
const fetchAllData = async () => {
  statLoading.value = true;
  rankLoading.value = true;
  realtimeLoading.value = true;
  try {
    const res = await getSensorPushCount({});
    const data: AlarmSensorPushCountVO = res.data;

    // 报警统计卡片 + 表格
    statistics.value = [
      { level: 1, levelName: '一级报警', count: data.count1 || 0, ratio: (data.count1Percentage ?? 0) + '%' },
      { level: 2, levelName: '二级报警', count: data.count2 || 0, ratio: (data.count2Percentage ?? 0) + '%' },
      { level: 3, levelName: '三级报警', count: data.count3 || 0, ratio: (data.count3Percentage ?? 0) + '%' }
    ];

    // 企业排行
    companyRank.value = data.top3Company || [];

    // 实时报警列表
    realtimeList.value = data.listAlarmSensor || [];
  } finally {
    statLoading.value = false;
    rankLoading.value = false;
    realtimeLoading.value = false;
  }
};

/** 刷新数据 */
const handleRefresh = () => {
  fetchAllData();
};

onMounted(() => {
  fetchAllData();
});
</script>

<style scoped lang="scss">
.stat-card {
  position: relative;
  height: 100px;
  border-radius: 8px;
  padding: 16px 20px;
  color: #fff;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  overflow: hidden;

  &--level1 {
    background: linear-gradient(135deg, #c41d23, #d4380d);
  }

  &--level2 {
    background: linear-gradient(135deg, #eb2f96, #f08bb5);
  }

  &--level3 {
    background: linear-gradient(135deg, #1890ff, #36cfc9);
  }

  &__header {
    display: flex;
    align-items: center;
    font-size: 14px;
  }

  &__dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
    background: rgba(255, 255, 255, 0.8);
    margin-right: 8px;
  }

  &__title {
    opacity: 0.95;
  }

  &__number {
    font-size: 36px;
    font-weight: 700;
    line-height: 1;
    margin-top: 8px;
  }
}

.card-title {
  font-size: 15px;
  font-weight: 600;
  color: #303133;
}

.level-tag {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 12px;
  font-size: 12px;
  color: #fff;
  font-weight: 500;

  &--1 {
    background-color: #ff4d4f;
  }

  &--2 {
    background-color: #ff85c0;
  }

  &--3 {
    background-color: #1890ff;
  }
}

.rank-list {
  .rank-item {
    display: flex;
    align-items: center;
    padding: 14px 0;
    border-bottom: 1px solid #f0f0f0;

    &:last-child {
      border-bottom: none;
    }
  }

  .rank-badge {
    width: 28px;
    height: 28px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 13px;
    font-weight: 600;
    color: #fff;
    flex-shrink: 0;
    margin-right: 12px;

    &--1 {
      background: linear-gradient(135deg, #facc15, #eab308);
    }

    &--2 {
      background: linear-gradient(135deg, #c0c0c0, #a0a0a0);
    }

    &--3 {
      background: linear-gradient(135deg, #cd7f32, #b87333);
    }
  }

  .rank-info {
    flex: 1;
    min-width: 0;

    .rank-name {
      font-size: 14px;
      color: #303133;
      font-weight: 500;
      margin-bottom: 4px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }

    .rank-count {
      font-size: 12px;
      color: #909399;
    }
  }
}

.alarm-state {
  display: inline-flex;
  align-items: center;
  color: #ff4d4f;
  font-size: 13px;
  font-weight: 500;

  &__icon {
    margin-right: 4px;
    font-size: 14px;
  }

  &--end {
    color: #909399;
  }
}
</style>
