<template>
  <div class="dashboard-container">
    <template v-if="tenantIdLoaded">
      <EntDashboard v-if="tenantId !== '000000'" />
      <GovDashboard v-else />
    </template>
    <!-- 加载中占位 -->
    <div v-else class="loading-wrapper" v-loading="true"></div>
  </div>
</template>

<script setup name="Index" lang="ts">
import { ref, computed, onMounted } from 'vue';
import { useUserStore } from '@/store/modules/user';
import EntDashboard from '@/components/Dashboard/EntDashboard.vue';
import GovDashboard from '@/components/Dashboard/GovDashboard.vue';

const userStore = useUserStore();
const tenantIdLoaded = ref(false);

const tenantId = computed(() => userStore.tenantId);

onMounted(async () => {
  try {
    if (!userStore.tenantId) {
      await userStore.getInfo();
    }
  } catch (error) {
    console.error('获取租户信息失败', error);
  } finally {
    tenantIdLoaded.value = true;
  }
});
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 10px;
  background-color: #f0f2f5;
  min-height: calc(100vh - 84px);
  position: relative;
}

.loading-wrapper {
  width: 100%;
  height: calc(100vh - 120px);
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>
