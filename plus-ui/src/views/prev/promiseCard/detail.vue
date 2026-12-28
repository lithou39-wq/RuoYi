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
      <el-form ref="promiseCardFormRef" :model="form" :rules="rules" label-width="150px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="form-section-title">基础信息</div>
          </el-col>
          <el-col :span="12">
            <el-form-item label="承诺卡名称" prop="promiseName">
              <el-input v-model="form.promiseName" :disabled="!isEdit" placeholder="请输入承诺卡名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="风险分析对象" prop="riskObjectId">
              <el-select v-model="form.riskObjectId" :disabled="!isEdit" placeholder="请选择风险分析对象" class="w-full" clearable filterable>
                <el-option v-for="item in riskObjectOptions" :key="item.id" :label="item.riskObjectName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="承诺人" prop="promiser">
              <el-input v-model="form.promiser" :disabled="!isEdit" placeholder="请输入承诺人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主管领导" prop="leader">
              <el-input v-model="form.leader" :disabled="!isEdit" placeholder="请输入主管领导" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属岗位" prop="position">
              <el-input v-model="form.position" :disabled="!isEdit" placeholder="请输入所属岗位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="承诺时间" prop="promiseDate">
              <el-date-picker
                v-model="form.promiseDate"
                :disabled="!isEdit"
                type="datetime"
                value-format="YYYY-MM-DD HH:mm:ss"
                placeholder="请选择承诺时间"
                class="w-full"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门" prop="deptId">
              <el-tree-select
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'label', children: 'children' } as any"
                value-key="id"
                placeholder="请选择所属部门"
                check-strictly
                clearable
                class="w-full"
                :disabled="!isEdit"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">内容详情</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="承诺事项" prop="commitments">
              <el-input v-model="form.commitments" :disabled="!isEdit" placeholder="请输入承诺事项" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="承诺内容" prop="content">
              <el-input v-model="form.content" type="textarea" :rows="3" :disabled="!isEdit" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="form-section-title">附件信息</div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="承诺卡附件" prop="file">
              <file-upload v-model="form.file" :disabled="!isEdit" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="PromiseCardDetail" lang="ts">
import { getPromiseCard, addPromiseCard, updatePromiseCard } from '@/api/prev/promiseCard';
import { PromiseCardForm } from '@/api/prev/promiseCard/types';
import { listAllRiskObject } from '@/api/prev/riskObject';
import { RiskObjectVO } from '@/api/prev/riskObject/types';
import systemApi from '@/api/system/user';
import { DeptTreeVO } from '@/api/system/dept/types';
import { useRoute, useRouter } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const title = ref('承诺卡详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const promiseCardFormRef = ref<ElFormInstance>();
const riskObjectOptions = ref<RiskObjectVO[]>([]);
const deptOptions = ref<DeptTreeVO[]>([]);
const initFormData: PromiseCardForm = {
  id: undefined,
  riskObjectId: undefined,
  promiseName: undefined,
  promiser: undefined,
  leader: undefined,
  position: undefined,
  promiseDate: undefined,
  commitments: undefined,
  content: undefined,
  file: undefined,
  deptId: undefined
};
const form = ref<PromiseCardForm>({ ...initFormData });
const rules = reactive({
  riskObjectId: [{ required: true, message: '风险分析对象不能为空', trigger: 'change' }],
  promiseName: [{ required: true, message: '承诺卡名称不能为空', trigger: 'blur' }],
  promiser: [{ required: true, message: '承诺人不能为空', trigger: 'blur' }],
  leader: [{ required: true, message: '主管领导不能为空', trigger: 'blur' }],
  position: [{ required: true, message: '所属岗位不能为空', trigger: 'blur' }],
  promiseDate: [{ required: true, message: '承诺时间不能为空', trigger: 'blur' }],
  content: [{ required: true, message: '承诺内容不能为空', trigger: 'blur' }],
  deptId: [{ required: true, message: '所属部门不能为空', trigger: 'change' }]
});
/** 查询风险分析对象 */
const getRiskObjectList = async () => {
  const res = await listAllRiskObject();
  riskObjectOptions.value = res.data || [];
};
/** 查询部门下拉树结构并过滤禁用部门 */
const getDeptTree = async () => {
  const res = await systemApi.deptTreeSelect();
  deptOptions.value = filterDisabledDept(res.data);
};
/** 递归过滤禁用的部门 */
const filterDisabledDept = (nodes: DeptTreeVO[]): DeptTreeVO[] => {
  if (!nodes) return [];
  return nodes
    .filter((node) => !node.disabled)
    .map((node) => ({
      ...node,
      children: node.children ? filterDisabledDept(node.children) : []
    }));
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getPromiseCard(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
/** 提交按钮 */
const submitForm = () => {
  promiseCardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updatePromiseCard(form.value);
        } else {
          await addPromiseCard(form.value);
        }
        proxy?.$modal.msgSuccess('保存成功');
        handleCancel();
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};
/** 取消/返回按钮 */
const handleCancel = () => {
  const obj = { path: '/prev/card/promiseCard' };
  proxy?.$tab.closeOpenPage(obj);
};
onMounted(() => {
  getRiskObjectList();
  getDeptTree();
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['prev:promiseCard:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改承诺卡信息' : '查看承诺卡详情';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '添加承诺卡';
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
</style>