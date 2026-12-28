<template>
  <div class="p-2">
    <el-row :gutter="20">
      <!-- 左侧企业树 (仅当开关开启且是超级租户 000000 时渲染) -->
      <el-col v-if="showCompanyTree && isSuperTenant" :lg="4" :xs="24" class="mb-[10px]">
        <CompanyTree @tenant-change="handleTenantChange" />
      </el-col>
      <!-- 右侧纵向上下结构 (上面搜索栏，下面列表) -->
      <el-col :lg="showCompanyTree && isSuperTenant ? 20 : 24" :xs="24">
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
          <div v-show="showSearch" class="mb-[10px]">
            <el-card shadow="hover">
              <el-form ref="queryFormRef" :model="queryParams" :inline="true">
                <el-form-item>
                  <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
                  <el-button icon="Refresh" @click="resetQuery">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </div>
        </transition>
        <el-card shadow="never">
          <template #header>
            <el-row :gutter="10" class="mb8">
              <!-- 企业选择树开关按钮 (仅超级租户 000000 展示) -->
              <el-col :span="1.5" v-if="isSuperTenant">
                <el-button type="info" plain :icon="showCompanyTree ? Fold : Expand" @click="showCompanyTree = !showCompanyTree">
                  {{ showCompanyTree ? '隐藏企业' : '企业树' }}
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeSdsBaseInfoRel:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['eme:emeSdsBaseInfoRel:edit']"
                  >修改</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button
                  type="danger"
                  plain
                  icon="Delete"
                  :disabled="multiple"
                  @click="handleDelete()"
                  v-hasPermi="['eme:emeSdsBaseInfoRel:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeSdsBaseInfoRel:export']">导出</el-button>
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeSdsBaseInfoRelList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="id" align="center" prop="id" v-if="true" />
            <el-table-column label="sds_id" align="center" prop="sdsId" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['eme:emeSdsBaseInfoRel:edit']"></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['eme:emeSdsBaseInfoRel:remove']"
                  ></el-button>
                </el-tooltip>
              </template>
            </el-table-column>
          </el-table>
          <pagination
            v-show="total > 0"
            :total="total"
            v-model:page="queryParams.pageNum"
            v-model:limit="queryParams.pageSize"
            @pagination="getList"
          />
        </el-card>
        <!-- 添加或修改危化品基础信息对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="emeSdsBaseInfoRelFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="sds_id" prop="sdsId">
              <el-input v-model="form.sdsId" placeholder="请输入sds_id" />
            </el-form-item>
            <el-form-item label="英文名" prop="englishName">
              <el-input v-model="form.englishName" placeholder="请输入英文名" />
            </el-form-item>
            <el-form-item label="分子式" prop="molecularFormula">
              <el-input v-model="form.molecularFormula" placeholder="请输入分子式" />
            </el-form-item>
            <el-form-item label="相对分子质量" prop="relativeMolecularMass">
              <el-input v-model="form.relativeMolecularMass" placeholder="请输入相对分子质量" />
            </el-form-item>
            <el-form-item label="化学品推荐和限制" prop="recommendedRestricted">
              <el-input v-model="form.recommendedRestricted" placeholder="请输入化学品推荐和限制" />
            </el-form-item>
            <el-form-item label="是否重点监管 0：否，1：是" prop="supervisionStatus">
              <el-radio-group v-model="form.supervisionStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="是否特别管控 0：否，1：是" prop="controlStatus">
              <el-radio-group v-model="form.controlStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="是否易制毒 0：否，1：是" prop="poisonStatus">
              <el-radio-group v-model="form.poisonStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="是否剧毒 0：否，1：是" prop="toxicStatus">
              <el-radio-group v-model="form.toxicStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="是否易制爆 0：否，1：是" prop="blastingStatus">
              <el-radio-group v-model="form.blastingStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="危险情况概述" prop="dangerDesc">
              <el-input v-model="form.dangerDesc" placeholder="请输入危险情况概述" />
            </el-form-item>
            <el-form-item label="ghs危险类别" prop="ghsDangerType">
              <el-input v-model="form.ghsDangerType" placeholder="请输入ghs危险类别" />
            </el-form-item>
            <el-form-item label="补充危险类别" prop="replenishDangerType">
              <el-input v-model="form.replenishDangerType" placeholder="请输入补充危险类别" />
            </el-form-item>
            <el-form-item label="物理化学危险" prop="physicalChemicalDanger">
              <el-input v-model="form.physicalChemicalDanger" placeholder="请输入物理化学危险" />
            </el-form-item>
            <el-form-item label="健康危险" prop="healthDanger">
              <el-input v-model="form.healthDanger" type="textarea" placeholder="请输入内容" />
            </el-form-item>
            <el-form-item label="环境危害" prop="environmentalHazards">
              <el-input v-model="form.environmentalHazards" placeholder="请输入环境危害" />
            </el-form-item>
            <el-form-item label="是否混合物 0：否，1：是" prop="mixtureStatus">
              <el-radio-group v-model="form.mixtureStatus">
                <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="组成物质" prop="constituentSubstance">
              <el-input v-model="form.constituentSubstance" placeholder="请输入组成物质" />
            </el-form-item>
          </el-form>
          <template #footer>
            <div class="dialog-footer">
              <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
              <el-button @click="cancel">取 消</el-button>
            </div>
          </template>
        </el-dialog>
      </el-col>
    </el-row>
  </div>
</template>
<script setup name="EmeSdsBaseInfoRel" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listEmeSdsBaseInfoRel,
  getEmeSdsBaseInfoRel,
  delEmeSdsBaseInfoRel,
  addEmeSdsBaseInfoRel,
  updateEmeSdsBaseInfoRel
} from '@/api/eme/emeSdsBaseInfoRel';
import { EmeSdsBaseInfoRelVO, EmeSdsBaseInfoRelQuery, EmeSdsBaseInfoRelForm } from '@/api/eme/emeSdsBaseInfoRel/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const emeSdsBaseInfoRelList = ref<EmeSdsBaseInfoRelVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const emeSdsBaseInfoRelFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: EmeSdsBaseInfoRelForm = {
  id: undefined,
  sdsId: undefined,
  englishName: undefined,
  molecularFormula: undefined,
  relativeMolecularMass: undefined,
  recommendedRestricted: undefined,
  supervisionStatus: undefined,
  controlStatus: undefined,
  poisonStatus: undefined,
  toxicStatus: undefined,
  blastingStatus: undefined,
  dangerDesc: undefined,
  ghsDangerType: undefined,
  replenishDangerType: undefined,
  physicalChemicalDanger: undefined,
  healthDanger: undefined,
  environmentalHazards: undefined,
  mixtureStatus: undefined,
  constituentSubstance: undefined
};
const data = reactive<PageData<EmeSdsBaseInfoRelForm, EmeSdsBaseInfoRelQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {}
  },
  rules: {
    id: [{ required: true, message: 'id不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);
/** 查询危化品基础信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeSdsBaseInfoRel(queryParams.value);
  emeSdsBaseInfoRelList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};
/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  emeSdsBaseInfoRelFormRef.value?.resetFields();
};
/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  // 在列表上重置查询时，如果企业树中有选中的，则继续携带这个租户ID
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (!showCompanyTree.value || !queryParamsObj?.value?.tenantId) {
    if (queryParamsObj && queryParamsObj.value) {
      queryParamsObj.value.tenantId = undefined;
    }
  }
  queryFormRef.value?.resetFields();
  handleQuery();
};
/** 多选框选中数据 */
const handleSelectionChange = (selection: EmeSdsBaseInfoRelVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加危化品基础信息';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: EmeSdsBaseInfoRelVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getEmeSdsBaseInfoRel(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改危化品基础信息';
};
/** 提交按钮 */
const submitForm = () => {
  emeSdsBaseInfoRelFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEmeSdsBaseInfoRel(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addEmeSdsBaseInfoRel(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeSdsBaseInfoRelVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除危化品基础信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeSdsBaseInfoRel(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeSdsBaseInfoRel/export',
    {
      ...queryParams.value
    },
    `emeSdsBaseInfoRel_${new Date().getTime()}.xlsx`
  );
};
onMounted(() => {
  getList();
});
// ======================= 企业选择树 SaaS 租户联动重构 =======================
const userStore = useUserStore();
const isSuperTenant = computed(() => userStore.tenantId === '000000');
const showCompanyTree = ref(false);
const handleTenantChange = (tenantId: string | undefined) => {
  const queryParamsObj = typeof queryParams !== 'undefined' ? queryParams : typeof query !== 'undefined' ? query : null;
  if (queryParamsObj && queryParamsObj.value) {
    queryParamsObj.value.tenantId = tenantId;
  }
  if (typeof handleQuery === 'function') {
    handleQuery();
  } else if (typeof getList === 'function') {
    getList();
  }
};
</script>