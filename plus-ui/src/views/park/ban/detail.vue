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
      <el-form ref="banFormRef" :model="form" :rules="rules" label-width="120px" v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="产品名称" prop="productName">
              <el-input v-model="form.productName" :disabled="!isEdit" placeholder="请输入产品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品别名" prop="productAlias">
              <el-input v-model="form.productAlias" :disabled="!isEdit" placeholder="请输入产品别名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品类型" prop="productType">
              <el-select v-model="form.productType" :disabled="!isEdit" placeholder="请选择产品类型" class="w-full">
                <el-option v-for="dict in park_ban_product_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="目录类型" prop="catalogType">
              <el-select v-model="form.catalogType" :disabled="!isEdit" placeholder="请选择目录类型" class="w-full">
                <el-option v-for="dict in park_ban_catalog_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="描述" prop="description">
              <el-input
                v-model="form.description"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                :maxlength="1000"
                show-word-limit
                placeholder="请输入描述"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :disabled="!isEdit"
                type="textarea"
                :rows="3"
                :maxlength="255"
                show-word-limit
                placeholder="请输入备注"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup name="BanDetail" lang="ts">
import { getBan, addBan, updateBan } from '@/api/park/ban';
import { BanForm } from '@/api/park/ban/types';
import { useRoute } from 'vue-router';
import { checkPermi } from '@/utils/permission';
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { park_ban_product_type, park_ban_catalog_type } = toRefs<any>(proxy?.useDict('park_ban_product_type', 'park_ban_catalog_type'));
const title = ref('禁限控目录详情');
const isEdit = ref(false);
const id = ref<string | number>('');
const buttonLoading = ref(false);
const loading = ref(false);
const banFormRef = ref<ElFormInstance>();
const initFormData: BanForm = {
  id: undefined,
  productName: undefined,
  productAlias: undefined,
  productType: undefined,
  catalogType: undefined,
  description: undefined,
  remark: undefined
};
const form = ref<BanForm>({ ...initFormData });
const rules = reactive({
  productName: [{ required: true, message: '产品名称不能为空', trigger: 'blur' }],
  productAlias: [{ required: true, message: '产品别名不能为空', trigger: 'blur' }],
  productType: [{ required: true, message: '产品类型不能为空', trigger: 'change' }],
  catalogType: [{ required: true, message: '目录类型不能为空', trigger: 'change' }],
  description: [{ required: true, message: '描述不能为空', trigger: 'blur' }]
});
/** 提交按钮 */
const submitForm = () => {
  banFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      try {
        if (form.value.id) {
          await updateBan(form.value);
        } else {
          await addBan(form.value);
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
  const obj = { path: '/park/ban' };
  proxy?.$tab.closeOpenPage(obj);
};
/** 获取详情 */
const getDetail = async (idValue: string | number) => {
  loading.value = true;
  try {
    const res = await getBan(idValue);
    Object.assign(form.value, res.data);
  } finally {
    loading.value = false;
  }
};
onMounted(() => {
  const routeId = route.params.id as string;
  const editParam = route.query.edit === 'true';
  const hasEditPermi = checkPermi(['park:ban:edit']);
  id.value = routeId;
  if (routeId && routeId !== 'add') {
    const isEditMode = editParam && hasEditPermi;
    title.value = isEditMode ? '修改禁限控目录' : '查看禁限控目录';
    isEdit.value = isEditMode;
    getDetail(routeId);
  } else {
    title.value = '新增禁限控目录';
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