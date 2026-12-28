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
                <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['eme:emeSdsFeatureInfoRel:add']">新增</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['eme:emeSdsFeatureInfoRel:edit']"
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
                  v-hasPermi="['eme:emeSdsFeatureInfoRel:remove']"
                  >删除</el-button
                >
              </el-col>
              <el-col :span="1.5">
                <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['eme:emeSdsFeatureInfoRel:export']"
                  >导出</el-button
                >
              </el-col>
              <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
            </el-row>
          </template>
          <el-table v-loading="loading" border :data="emeSdsFeatureInfoRelList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="id" align="center" prop="id" v-if="true" />
            <el-table-column label="sds_id" align="center" prop="sdsId" />
            <el-table-column label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="修改" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Edit"
                    @click="handleUpdate(scope.row)"
                    v-hasPermi="['eme:emeSdsFeatureInfoRel:edit']"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="删除" placement="top">
                  <el-button
                    link
                    type="primary"
                    icon="Delete"
                    @click="handleDelete(scope.row)"
                    v-hasPermi="['eme:emeSdsFeatureInfoRel:remove']"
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
        <!-- 添加或修改危化品特性信息对话框 -->
        <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
          <el-form ref="emeSdsFeatureInfoRelFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="sds_id" prop="sdsId">
              <el-input v-model="form.sdsId" placeholder="请输入sds_id" />
            </el-form-item>
            <el-form-item label="外观和性状" prop="appearanceCharacter">
              <el-input v-model="form.appearanceCharacter" placeholder="请输入外观和性状" />
            </el-form-item>
            <el-form-item label="气味" prop="smell">
              <el-input v-model="form.smell" placeholder="请输入气味" />
            </el-form-item>
            <el-form-item label="PH" prop="ph">
              <el-input v-model="form.ph" placeholder="请输入PH" />
            </el-form-item>
            <el-form-item label="熔点" prop="meltingPoint">
              <el-input v-model="form.meltingPoint" placeholder="请输入熔点" />
            </el-form-item>
            <el-form-item label="沸点" prop="boilingPoint">
              <el-input v-model="form.boilingPoint" placeholder="请输入沸点" />
            </el-form-item>
            <el-form-item label="升华点" prop="sublimationPoint">
              <el-input v-model="form.sublimationPoint" placeholder="请输入升华点" />
            </el-form-item>
            <el-form-item label="临界温度" prop="criticalTemperature">
              <el-input v-model="form.criticalTemperature" placeholder="请输入临界温度" />
            </el-form-item>
            <el-form-item label="临界压力" prop="criticalPressure">
              <el-input v-model="form.criticalPressure" placeholder="请输入临界压力" />
            </el-form-item>
            <el-form-item label="饱和蒸汽压" prop="saturatedVaporPressure">
              <el-input v-model="form.saturatedVaporPressure" placeholder="请输入饱和蒸汽压" />
            </el-form-item>
            <el-form-item label="相对蒸汽密度" prop="relativeVaporDensity">
              <el-input v-model="form.relativeVaporDensity" placeholder="请输入相对蒸汽密度" />
            </el-form-item>
            <el-form-item label="相对密度" prop="relativeDensity">
              <el-input v-model="form.relativeDensity" placeholder="请输入相对密度" />
            </el-form-item>
            <el-form-item label="辛醇/水分配系数" prop="octanolWaterPartitionCoefficient">
              <el-input v-model="form.octanolWaterPartitionCoefficient" placeholder="请输入辛醇/水分配系数" />
            </el-form-item>
            <el-form-item label="分解温度" prop="decompositionTemperature">
              <el-input v-model="form.decompositionTemperature" placeholder="请输入分解温度" />
            </el-form-item>
            <el-form-item label="自燃温度" prop="autoignitionTemperature">
              <el-input v-model="form.autoignitionTemperature" placeholder="请输入自燃温度" />
            </el-form-item>
            <el-form-item label="燃烧热" prop="heatCombustion">
              <el-input v-model="form.heatCombustion" placeholder="请输入燃烧热" />
            </el-form-item>
            <el-form-item label="热值" prop="calorificValue">
              <el-input v-model="form.calorificValue" placeholder="请输入热值" />
            </el-form-item>
            <el-form-item label="汽化热" prop="heatVaporization">
              <el-input v-model="form.heatVaporization" placeholder="请输入汽化热" />
            </el-form-item>
            <el-form-item label="闪点" prop="flashPoint">
              <el-input v-model="form.flashPoint" placeholder="请输入闪点" />
            </el-form-item>
            <el-form-item label="爆炸上限" prop="upperExplosionLimit">
              <el-input v-model="form.upperExplosionLimit" placeholder="请输入爆炸上限" />
            </el-form-item>
            <el-form-item label="爆炸下限" prop="lowerExplosiveLimit">
              <el-input v-model="form.lowerExplosiveLimit" placeholder="请输入爆炸下限" />
            </el-form-item>
            <el-form-item label="最小点火能MIE" prop="minIgnitionEnergyMie">
              <el-input v-model="form.minIgnitionEnergyMie" placeholder="请输入最小点火能MIE" />
            </el-form-item>
            <el-form-item label="最小爆炸浓度MEC" prop="minExplosiveConcentrationMec">
              <el-input v-model="form.minExplosiveConcentrationMec" placeholder="请输入最小爆炸浓度MEC" />
            </el-form-item>
            <el-form-item label="黏度" prop="viscosity">
              <el-input v-model="form.viscosity" placeholder="请输入黏度" />
            </el-form-item>
            <el-form-item label="绝热指数" prop="adiabaticIndex">
              <el-input v-model="form.adiabaticIndex" placeholder="请输入绝热指数" />
            </el-form-item>
            <el-form-item label="放射性 0：否，1：是" prop="radioactivity">
              <el-select v-model="form.radioactivity" placeholder="请选择放射性 0：否，1：是">
                <el-option v-for="dict in bus_yes_no" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="软化点" prop="softeningPoint">
              <el-input v-model="form.softeningPoint" placeholder="请输入软化点" />
            </el-form-item>
            <el-form-item label="溶解性" prop="solubility">
              <el-input v-model="form.solubility" placeholder="请输入溶解性" />
            </el-form-item>
            <el-form-item label="定压比热容" prop="specificHeatCapacityConstantPressure">
              <el-input v-model="form.specificHeatCapacityConstantPressure" placeholder="请输入定压比热容" />
            </el-form-item>
            <el-form-item label="稳定性" prop="stability">
              <el-input v-model="form.stability" placeholder="请输入稳定性" />
            </el-form-item>
            <el-form-item label="危险反应" prop="hazardousReactions">
              <el-input v-model="form.hazardousReactions" placeholder="请输入危险反应" />
            </el-form-item>
            <el-form-item label="避免接触反应" prop="conditionsAvoidContact">
              <el-input v-model="form.conditionsAvoidContact" placeholder="请输入避免接触反应" />
            </el-form-item>
            <el-form-item label="禁配物" prop="forbiddenCompound">
              <el-input v-model="form.forbiddenCompound" placeholder="请输入禁配物" />
            </el-form-item>
            <el-form-item label="危险的分解产物" prop="hazardousDecompositionProducts">
              <el-input v-model="form.hazardousDecompositionProducts" placeholder="请输入危险的分解产物" />
            </el-form-item>
            <el-form-item label="急性毒性" prop="acuteToxicity">
              <el-input v-model="form.acuteToxicity" placeholder="请输入急性毒性" />
            </el-form-item>
            <el-form-item label="皮肤刺激或腐蚀" prop="skinIrritationCorrosion">
              <el-input v-model="form.skinIrritationCorrosion" placeholder="请输入皮肤刺激或腐蚀" />
            </el-form-item>
            <el-form-item label="眼睛刺激或腐蚀" prop="eyeIrritationCorrosion">
              <el-input v-model="form.eyeIrritationCorrosion" placeholder="请输入眼睛刺激或腐蚀" />
            </el-form-item>
            <el-form-item label="呼吸或皮肤过敏" prop="respiratorySkinAllergy">
              <el-input v-model="form.respiratorySkinAllergy" placeholder="请输入呼吸或皮肤过敏" />
            </el-form-item>
            <el-form-item label="生殖细胞突变性" prop="germCellMutagenicity">
              <el-input v-model="form.germCellMutagenicity" placeholder="请输入生殖细胞突变性" />
            </el-form-item>
            <el-form-item label="致癌性" prop="carcinogenicity">
              <el-input v-model="form.carcinogenicity" placeholder="请输入致癌性" />
            </el-form-item>
            <el-form-item label="生殖毒性" prop="reproductiveToxicity">
              <el-input v-model="form.reproductiveToxicity" placeholder="请输入生殖毒性" />
            </el-form-item>
            <el-form-item label="一次接触" prop="oneContact">
              <el-input v-model="form.oneContact" placeholder="请输入一次接触" />
            </el-form-item>
            <el-form-item label="反复接触" prop="repeatedContact">
              <el-input v-model="form.repeatedContact" placeholder="请输入反复接触" />
            </el-form-item>
            <el-form-item label="吸入危害" prop="inhalationHazard">
              <el-input v-model="form.inhalationHazard" placeholder="请输入吸入危害" />
            </el-form-item>
            <el-form-item label="毒性终点浓度-1" prop="toxicEndPointConcentration1">
              <el-input v-model="form.toxicEndPointConcentration1" placeholder="请输入毒性终点浓度-1" />
            </el-form-item>
            <el-form-item label="毒性终点浓度-2" prop="toxicEndPointConcentration2">
              <el-input v-model="form.toxicEndPointConcentration2" placeholder="请输入毒性终点浓度-2" />
            </el-form-item>
            <el-form-item label="生态毒性" prop="ecotoxicity">
              <el-input v-model="form.ecotoxicity" placeholder="请输入生态毒性" />
            </el-form-item>
            <el-form-item label="生物降解性" prop="biodegradability">
              <el-input v-model="form.biodegradability" placeholder="请输入生物降解性" />
            </el-form-item>
            <el-form-item label="非生物降解性" prop="nonBiodegradable">
              <el-input v-model="form.nonBiodegradable" placeholder="请输入非生物降解性" />
            </el-form-item>
            <el-form-item label="潜在生物积累性" prop="potentialBioaccumulation">
              <el-input v-model="form.potentialBioaccumulation" placeholder="请输入潜在生物积累性" />
            </el-form-item>
            <el-form-item label="土壤中迁移性" prop="mobilitySoil">
              <el-input v-model="form.mobilitySoil" placeholder="请输入土壤中迁移性" />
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
<script setup name="EmeSdsFeatureInfoRel" lang="ts">
import { computed, ref } from 'vue';
import { Expand, Fold } from '@element-plus/icons-vue';
import CompanyTree from '@/components/CompanyTree/index.vue';
import { useUserStore } from '@/store/modules/user';
import {
  listEmeSdsFeatureInfoRel,
  getEmeSdsFeatureInfoRel,
  delEmeSdsFeatureInfoRel,
  addEmeSdsFeatureInfoRel,
  updateEmeSdsFeatureInfoRel
} from '@/api/eme/emeSdsFeatureInfoRel';
import { EmeSdsFeatureInfoRelVO, EmeSdsFeatureInfoRelQuery, EmeSdsFeatureInfoRelForm } from '@/api/eme/emeSdsFeatureInfoRel/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const emeSdsFeatureInfoRelList = ref<EmeSdsFeatureInfoRelVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const queryFormRef = ref<ElFormInstance>();
const emeSdsFeatureInfoRelFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const initFormData: EmeSdsFeatureInfoRelForm = {
  id: undefined,
  sdsId: undefined,
  appearanceCharacter: undefined,
  smell: undefined,
  ph: undefined,
  meltingPoint: undefined,
  boilingPoint: undefined,
  sublimationPoint: undefined,
  criticalTemperature: undefined,
  criticalPressure: undefined,
  saturatedVaporPressure: undefined,
  relativeVaporDensity: undefined,
  relativeDensity: undefined,
  octanolWaterPartitionCoefficient: undefined,
  decompositionTemperature: undefined,
  autoignitionTemperature: undefined,
  heatCombustion: undefined,
  calorificValue: undefined,
  heatVaporization: undefined,
  flashPoint: undefined,
  upperExplosionLimit: undefined,
  lowerExplosiveLimit: undefined,
  minIgnitionEnergyMie: undefined,
  minExplosiveConcentrationMec: undefined,
  viscosity: undefined,
  adiabaticIndex: undefined,
  radioactivity: undefined,
  softeningPoint: undefined,
  solubility: undefined,
  specificHeatCapacityConstantPressure: undefined,
  stability: undefined,
  hazardousReactions: undefined,
  conditionsAvoidContact: undefined,
  forbiddenCompound: undefined,
  hazardousDecompositionProducts: undefined,
  acuteToxicity: undefined,
  skinIrritationCorrosion: undefined,
  eyeIrritationCorrosion: undefined,
  respiratorySkinAllergy: undefined,
  germCellMutagenicity: undefined,
  carcinogenicity: undefined,
  reproductiveToxicity: undefined,
  oneContact: undefined,
  repeatedContact: undefined,
  inhalationHazard: undefined,
  toxicEndPointConcentration1: undefined,
  toxicEndPointConcentration2: undefined,
  ecotoxicity: undefined,
  biodegradability: undefined,
  nonBiodegradable: undefined,
  potentialBioaccumulation: undefined,
  mobilitySoil: undefined
};
const data = reactive<PageData<EmeSdsFeatureInfoRelForm, EmeSdsFeatureInfoRelQuery>>({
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
/** 查询危化品特性信息列表 */
const getList = async () => {
  loading.value = true;
  const res = await listEmeSdsFeatureInfoRel(queryParams.value);
  emeSdsFeatureInfoRelList.value = res.rows;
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
  emeSdsFeatureInfoRelFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: EmeSdsFeatureInfoRelVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加危化品特性信息';
};
/** 修改按钮操作 */
const handleUpdate = async (row?: EmeSdsFeatureInfoRelVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getEmeSdsFeatureInfoRel(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改危化品特性信息';
};
/** 提交按钮 */
const submitForm = () => {
  emeSdsFeatureInfoRelFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateEmeSdsFeatureInfoRel(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addEmeSdsFeatureInfoRel(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
/** 删除按钮操作 */
const handleDelete = async (row?: EmeSdsFeatureInfoRelVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除危化品特性信息编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delEmeSdsFeatureInfoRel(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'eme/emeSdsFeatureInfoRel/export',
    {
      ...queryParams.value
    },
    `emeSdsFeatureInfoRel_${new Date().getTime()}.xlsx`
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