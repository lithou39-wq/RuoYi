<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div class="flex justify-between items-center">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-form ref="videoFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <!-- 基本属性 -->
          <el-col :span="24">
            <div class="form-section-title">基本属性</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="摄像头名称" prop="videoName">
              <el-input v-model="form.videoName" :disabled="!isEdit" placeholder="请输入摄像头名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="摄像头编码" prop="videoCode">
              <el-input v-model="form.videoCode" :disabled="!isEdit" placeholder="请输入摄像头编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="enabledDeptOptions"
                :disabled="!isEdit"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="摄像头类型" prop="videoType">
              <el-select v-model="form.videoType" :disabled="!isEdit" placeholder="请选择摄像头类型" class="w-full">
                <el-option v-for="dict in base_video_video_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <!-- 关联与归属 -->
          <el-col :span="24">
            <div class="form-section-title">关联与归属</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属重大危险源" prop="dangerId">
              <el-select v-model="form.dangerId" :disabled="!isEdit" placeholder="请选择重大危险源" class="w-full" clearable filterable>
                <el-option v-for="item in dangerOptions" :key="item.id" :label="item.hazardName" :value="String(item.id)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联设备" prop="poiName">
              <poi-select
                v-model="form.poiId"
                v-model:poiName="form.poiName"
                v-model:poiType="form.poiType"
                :disabled="!isEdit"
                clearable
                placeholder="请选择关联设备"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="布控区域" prop="distributionControlArea">
              <el-input v-model="form.distributionControlArea" :disabled="!isEdit" placeholder="请输入布控区域" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否在线" prop="onLine">
              <el-radio-group v-model="form.onLine" :disabled="!isEdit">
                <el-radio v-for="dict in base_sensor_running_status" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <!-- 配置参数 -->
          <el-col :span="24">
            <div class="form-section-title">配置参数</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备IP地址" prop="videoIpAddr">
              <el-input v-model="form.videoIpAddr" :disabled="!isEdit" placeholder="请输入IP地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="流媒体地址" prop="serverAddr">
              <el-input v-model="form.serverAddr" :disabled="!isEdit" placeholder="请输入播放地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="NVR地址" prop="nvrAddr">
              <el-input v-model="form.nvrAddr" :disabled="!isEdit" placeholder="请输入硬盘录像机地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="通道号" prop="channelNo">
              <el-input v-model="form.channelNo" :disabled="!isEdit" placeholder="请输入通道号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="信号类型" prop="signalTypes">
              <el-select v-model="form.signalTypes" :disabled="!isEdit" placeholder="请选择信号类型" class="w-full">
                <el-option v-for="dict in base_video_signal_types" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否高清" prop="highDefinition">
              <el-radio-group v-model="form.highDefinition" :disabled="!isEdit">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <!-- 扩展信息 -->
          <el-col :span="24">
            <div class="form-section-title">扩展信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="拍摄像素" prop="picturePixel">
              <el-input v-model="form.picturePixel" :disabled="!isEdit" placeholder="请输入像素" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分辨率" prop="resolutionRatio">
              <el-input v-model="form.resolutionRatio" :disabled="!isEdit" placeholder="请输入分辨率" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产厂家" prop="manufacturer">
              <el-input v-model="form.manufacturer" :disabled="!isEdit" placeholder="请输入生产厂家" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="主要技术参数" prop="mainTechnicalParameters">
              <el-input
                v-model="form.mainTechnicalParameters"
                :disabled="!isEdit"
                type="textarea"
                maxlength="255"
                show-word-limit
                placeholder="请输入主要技术参数"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="坐标点" prop="geo">
              <div class="h-[400px] w-full border border-gray-200">
                <CesiumMap :drawMode="form.id ? (isEdit ? 'draw' : 'view') : 'draw'" v-model:geo="form.geo" limitType="point" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="VideoDetail" lang="ts">
import { useRoute } from 'vue-router';
import { getVideo, addVideo, updateVideo } from '@/api/base/video';
import { VideoForm } from '@/api/base/video/types';
import { listAllDanger } from '@/api/base/danger';
import { DangerVO } from '@/api/base/danger/types';
import api from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import PoiSelect from '@/components/PoiSelect/index.vue';
import CesiumMap from '@/components/CesiumMap/index.vue';
import { checkPermi } from '@/utils/permission';
import { ComponentInternalInstance } from 'vue';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { base_video_signal_types, base_video_video_type, base_sensor_running_status, bus_yes_no } = toRefs<any>(
  proxy?.useDict('base_video_signal_types', 'base_video_video_type', 'base_sensor_running_status', 'bus_yes_no')
);
const title = ref('视频详情');
const isEdit = ref(false);
const loading = ref(false);
const buttonLoading = ref(false);
const deptOptions = ref<DeptTreeVO[]>([]);
const enabledDeptOptions = ref<DeptTreeVO[]>([]);
const dangerOptions = ref<DangerVO[]>([]);
const videoFormRef = ref<any>();
const initFormData: VideoForm = {
  id: undefined,
  videoName: undefined,
  videoCode: undefined,
  dangerId: undefined,
  poiType: undefined,
  poiId: undefined,
  poiName: undefined,
  videoType: undefined,
  picturePixel: undefined,
  resolutionRatio: undefined,
  distributionControlArea: undefined,
  manufacturer: undefined,
  mainTechnicalParameters: undefined,
  videoIpAddr: undefined,
  serverAddr: undefined,
  nvrAddr: undefined,
  signalTypes: undefined,
  highDefinition: undefined,
  channelNo: undefined,
  onLine: undefined,
  geo: undefined,
  deptId: undefined
};
const form = ref<VideoForm>({ ...initFormData });
const rules = reactive({
  videoName: [{ required: true, message: '摄像头名称不能为空', trigger: 'blur' }],
  videoCode: [{ required: true, message: '摄像头编码不能为空', trigger: 'blur' }],
  videoType: [{ required: true, message: '摄像头类型不能为空', trigger: 'change' }],
  distributionControlArea: [{ required: true, message: '布控区域不能为空', trigger: 'blur' }],
  onLine: [{ required: true, message: '在线状态不能为空', trigger: 'change' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }],
  geo: [{ required: true, message: '坐标点不能为空', trigger: 'change' }]
});
/** 查询部门树结构并过滤禁用项 */
const getDeptTree = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
  enabledDeptOptions.value = filterDisabledDept(res.data);
};
const filterDisabledDept = (deptList: DeptTreeVO[]) => {
  return deptList.filter((dept) => {
    if (dept.disabled) return false;
    if (dept.children && dept.children.length) {
      dept.children = filterDisabledDept(dept.children);
    }
    return true;
  });
};
/** 查询危险源清单 */
const getDangerList = async () => {
  const res = await listAllDanger();
  dangerOptions.value = res.data || [];
};
/** 查询视频详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const res = await getVideo(id);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交表单 */
const submitForm = () => {
  videoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateVideo(form.value);
          proxy?.$modal.msgSuccess('修改成功');
        } else {
          await addVideo(form.value);
          proxy?.$modal.msgSuccess('新增成功');
        }
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 返回/关闭页面 */
const handleCancel = () => {
  const obj = { path: '/danger/video' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getDeptTree();
  getDangerList();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['base:video:edit']);
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改视频监控信息' : '查看视频监控详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加视频监控信息';
    isEdit.value = true;
    form.value = { ...initFormData };
  }
});
</script>
<style scoped>
.justify-between {
  justify-content: space-between;
}
.items-center {
  align-items: center;
}
.flex {
  display: flex;
}
.justify-center {
  justify-content: center;
}
.w-full {
  width: 100%;
}
.mt-6 {
  margin-top: 1.5rem;
}
.gap-2 {
  gap: 0.5rem;
}
</style>