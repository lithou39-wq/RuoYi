<template>
  <div class="p-2">
    <el-card shadow="never" v-loading="loading">
      <template #header>
        <div class="flex items-center justify-between">
          <span>{{ title }}</span>
          <div>
            <el-button v-show="isEdit" type="primary" :loading="buttonLoading" @click="submitForm">确 定</el-button>
            <el-button class="ml-[10px]" @click="handleCancel">返回</el-button>
          </div>
        </div>
      </template>
      <el-tabs v-model="activeTab" class="detail-tabs">
        <!-- Tab 1: 化学品信息 (主表) -->
        <el-tab-pane label="化学品信息" name="main">
          <el-form ref="mainFormRef" :model="form.main" :rules="rules.main" label-width="120px" class="mt-4">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="化学品名称" prop="sdsName">
                  <el-input v-model="form.main.sdsName" :disabled="!isEdit" placeholder="请输入化学品名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="cas号" prop="casNo">
                  <el-input v-model="form.main.casNo" :disabled="!isEdit" placeholder="请输入cas号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="别名" prop="aliasName">
                  <el-input v-model="form.main.aliasName" :disabled="!isEdit" placeholder="请输入别名" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <!-- Tab 2: 基础信息 (BaseInfoRel) -->
        <el-tab-pane label="基础信息" name="base">
          <el-form ref="baseFormRef" :model="form.base" label-width="140px" class="mt-4">
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="英文名" prop="englishName">
                  <el-input v-model="form.base.englishName" :disabled="!isEdit" placeholder="请输入英文名" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="分子式" prop="molecularFormula">
                  <el-input v-model="form.base.molecularFormula" :disabled="!isEdit" placeholder="请输入分子式" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="相对分子质量" prop="relativeMolecularMass">
                  <el-input v-model="form.base.relativeMolecularMass" :disabled="!isEdit" placeholder="请输入相对分子质量" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="化学品推荐和限制" prop="recommendedRestricted">
                  <el-input v-model="form.base.recommendedRestricted" :disabled="!isEdit" placeholder="请输入化学品推荐和限制" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否重点监管" prop="supervisionStatus">
                  <el-radio-group v-model="form.base.supervisionStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否特别管控" prop="controlStatus">
                  <el-radio-group v-model="form.base.controlStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否易制毒" prop="poisonStatus">
                  <el-radio-group v-model="form.base.poisonStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否剧毒" prop="toxicStatus">
                  <el-radio-group v-model="form.base.toxicStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否易制爆" prop="blastingStatus">
                  <el-radio-group v-model="form.base.blastingStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="是否混合物" prop="mixtureStatus">
                  <el-radio-group v-model="form.base.mixtureStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="组成物质" prop="constituentSubstance">
                  <el-input v-model="form.base.constituentSubstance" :disabled="!isEdit" placeholder="请输入组成物质" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="危险情况概述" prop="dangerDesc">
                  <el-input v-model="form.base.dangerDesc" :disabled="!isEdit" placeholder="请输入危险情况概述" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="ghs危险类别" prop="ghsDangerType">
                  <el-input v-model="form.base.ghsDangerType" :disabled="!isEdit" placeholder="请输入ghs危险类别" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="补充危险类别" prop="replenishDangerType">
                  <el-input v-model="form.base.replenishDangerType" :disabled="!isEdit" placeholder="请输入补充危险类别" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="物理化学危险" prop="physicalChemicalDanger">
                  <el-input v-model="form.base.physicalChemicalDanger" :disabled="!isEdit" placeholder="请输入物理化学危险" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="环境危害" prop="environmentalHazards">
                  <el-input v-model="form.base.environmentalHazards" :disabled="!isEdit" placeholder="请输入环境危害" />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="健康危险" prop="healthDanger">
                  <el-input
                    v-model="form.base.healthDanger"
                    :disabled="!isEdit"
                    type="textarea"
                    maxlength="500"
                    show-word-limit
                    :rows="2"
                    placeholder="请输入健康危险"
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <!-- Tab 3: 特性信息 (FeatureInfoRel) -->
        <el-tab-pane label="特性信息" name="feature">
          <el-form ref="featureFormRef" :model="form.feature" label-width="140px" class="mt-4">
            <div class="form-section-title">理化常数</div>
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="外观和性状" prop="appearanceCharacter">
                  <el-input v-model="form.feature.appearanceCharacter" :disabled="!isEdit" placeholder="请输入外观和性状" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="气味" prop="smell">
                  <el-input v-model="form.feature.smell" :disabled="!isEdit" placeholder="请输入气味" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="PH" prop="ph">
                  <el-input v-model="form.feature.ph" :disabled="!isEdit" placeholder="请输入PH" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="熔点" prop="meltingPoint">
                  <el-input v-model="form.feature.meltingPoint" :disabled="!isEdit" placeholder="请输入熔点" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="沸点" prop="boilingPoint">
                  <el-input v-model="form.feature.boilingPoint" :disabled="!isEdit" placeholder="请输入沸点" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="升华点" prop="sublimationPoint">
                  <el-input v-model="form.feature.sublimationPoint" :disabled="!isEdit" placeholder="请输入升华点" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="临界温度" prop="criticalTemperature">
                  <el-input v-model="form.feature.criticalTemperature" :disabled="!isEdit" placeholder="请输入临界温度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="临界压力" prop="criticalPressure">
                  <el-input v-model="form.feature.criticalPressure" :disabled="!isEdit" placeholder="请输入临界压力" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="饱和蒸汽压" prop="saturatedVaporPressure">
                  <el-input v-model="form.feature.saturatedVaporPressure" :disabled="!isEdit" placeholder="请输入饱和蒸汽压" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="相对蒸汽密度" prop="relativeVaporDensity">
                  <el-input v-model="form.feature.relativeVaporDensity" :disabled="!isEdit" placeholder="请输入相对蒸汽密度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="相对密度" prop="relativeDensity">
                  <el-input v-model="form.feature.relativeDensity" :disabled="!isEdit" placeholder="请输入相对密度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="辛醇/水分配系数" prop="octanolWaterPartitionCoefficient">
                  <el-input v-model="form.feature.octanolWaterPartitionCoefficient" :disabled="!isEdit" placeholder="请输入辛醇/水分配系数" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="分解温度" prop="decompositionTemperature">
                  <el-input v-model="form.feature.decompositionTemperature" :disabled="!isEdit" placeholder="请输入分解温度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="自燃温度" prop="autoignitionTemperature">
                  <el-input v-model="form.feature.autoignitionTemperature" :disabled="!isEdit" placeholder="请输入自燃温度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="闪点" prop="flashPoint">
                  <el-input v-model="form.feature.flashPoint" :disabled="!isEdit" placeholder="请输入闪点" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="燃烧热" prop="heatCombustion">
                  <el-input v-model="form.feature.heatCombustion" :disabled="!isEdit" placeholder="请输入燃烧热" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="热值" prop="calorificValue">
                  <el-input v-model="form.feature.calorificValue" :disabled="!isEdit" placeholder="请输入热值" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="汽化热" prop="heatVaporization">
                  <el-input v-model="form.feature.heatVaporization" :disabled="!isEdit" placeholder="请输入汽化热" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="最小点火能MIE" prop="minIgnitionEnergyMie">
                  <el-input v-model="form.feature.minIgnitionEnergyMie" :disabled="!isEdit" placeholder="请输入最小点火能MIE" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="最小爆炸浓度MEC" prop="minExplosiveConcentrationMec">
                  <el-input v-model="form.feature.minExplosiveConcentrationMec" :disabled="!isEdit" placeholder="请输入最小爆炸浓度MEC" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="爆炸上限" prop="upperExplosionLimit">
                  <el-input v-model="form.feature.upperExplosionLimit" :disabled="!isEdit" placeholder="请输入爆炸上限" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="爆炸下限" prop="lowerExplosiveLimit">
                  <el-input v-model="form.feature.lowerExplosiveLimit" :disabled="!isEdit" placeholder="请输入爆炸下限" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="黏度" prop="viscosity">
                  <el-input v-model="form.feature.viscosity" :disabled="!isEdit" placeholder="请输入黏度" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="绝热指数" prop="adiabaticIndex">
                  <el-input v-model="form.feature.adiabaticIndex" :disabled="!isEdit" placeholder="请输入绝热指数" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="软化点" prop="softeningPoint">
                  <el-input v-model="form.feature.softeningPoint" :disabled="!isEdit" placeholder="请输入软化点" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="溶解性" prop="solubility">
                  <el-input v-model="form.feature.solubility" :disabled="!isEdit" placeholder="请输入溶解性" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="定压比热容" prop="specificHeatCapacityConstantPressure">
                  <el-input v-model="form.feature.specificHeatCapacityConstantPressure" :disabled="!isEdit" placeholder="请输入定压比热容" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="放射性" prop="radioactivity">
                  <el-radio-group v-model="form.feature.radioactivity" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
            </el-row>
            <div class="form-section-title">稳定性与毒理</div>
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="稳定性" prop="stability">
                  <el-input v-model="form.feature.stability" :disabled="!isEdit" placeholder="请输入稳定性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="危险反应" prop="hazardousReactions">
                  <el-input v-model="form.feature.hazardousReactions" :disabled="!isEdit" placeholder="请输入危险反应" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="避免接触反应" prop="conditionsAvoidContact">
                  <el-input v-model="form.feature.conditionsAvoidContact" :disabled="!isEdit" placeholder="请输入避免接触反应" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="禁配物" prop="forbiddenCompound">
                  <el-input v-model="form.feature.forbiddenCompound" :disabled="!isEdit" placeholder="请输入禁配物" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="危险的分解产物" prop="hazardousDecompositionProducts">
                  <el-input v-model="form.feature.hazardousDecompositionProducts" :disabled="!isEdit" placeholder="请输入危险的分解产物" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="急性毒性" prop="acuteToxicity">
                  <el-input v-model="form.feature.acuteToxicity" :disabled="!isEdit" placeholder="请输入急性毒性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="皮肤刺激或腐蚀" prop="skinIrritationCorrosion">
                  <el-input v-model="form.feature.skinIrritationCorrosion" :disabled="!isEdit" placeholder="请输入皮肤刺激或腐蚀" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="眼睛刺激或腐蚀" prop="eyeIrritationCorrosion">
                  <el-input v-model="form.feature.eyeIrritationCorrosion" :disabled="!isEdit" placeholder="请输入眼睛刺激或腐蚀" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="呼吸或皮肤过敏" prop="respiratorySkinAllergy">
                  <el-input v-model="form.feature.respiratorySkinAllergy" :disabled="!isEdit" placeholder="请输入呼吸或皮肤过敏" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="生殖细胞突变性" prop="germCellMutagenicity">
                  <el-input v-model="form.feature.germCellMutagenicity" :disabled="!isEdit" placeholder="请输入生殖细胞突变性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="致癌性" prop="carcinogenicity">
                  <el-input v-model="form.feature.carcinogenicity" :disabled="!isEdit" placeholder="请输入致癌性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="生殖毒性" prop="reproductiveToxicity">
                  <el-input v-model="form.feature.reproductiveToxicity" :disabled="!isEdit" placeholder="请输入生殖毒性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="一次接触" prop="oneContact">
                  <el-input v-model="form.feature.oneContact" :disabled="!isEdit" placeholder="请输入一次接触" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="反复接触" prop="repeatedContact">
                  <el-input v-model="form.feature.repeatedContact" :disabled="!isEdit" placeholder="请输入反复接触" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="吸入危害" prop="inhalationHazard">
                  <el-input v-model="form.feature.inhalationHazard" :disabled="!isEdit" placeholder="请输入吸入危害" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="毒性终点浓度-1" prop="toxicEndPointConcentration1">
                  <el-input v-model="form.feature.toxicEndPointConcentration1" :disabled="!isEdit" placeholder="请输入毒性终点浓度-1" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="毒性终点浓度-2" prop="toxicEndPointConcentration2">
                  <el-input v-model="form.feature.toxicEndPointConcentration2" :disabled="!isEdit" placeholder="请输入毒性终点浓度-2" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="生态毒性" prop="ecotoxicity">
                  <el-input v-model="form.feature.ecotoxicity" :disabled="!isEdit" placeholder="请输入生态毒性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="生物降解性" prop="biodegradability">
                  <el-input v-model="form.feature.biodegradability" :disabled="!isEdit" placeholder="请输入生物降解性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="非生物降解性" prop="nonBiodegradable">
                  <el-input v-model="form.feature.nonBiodegradable" :disabled="!isEdit" placeholder="请输入非生物降解性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="潜在生物积累性" prop="potentialBioaccumulation">
                  <el-input v-model="form.feature.potentialBioaccumulation" :disabled="!isEdit" placeholder="请输入潜在生物积累性" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="土壤中迁移性" prop="mobilitySoil">
                  <el-input v-model="form.feature.mobilitySoil" :disabled="!isEdit" placeholder="请输入土壤中迁移性" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
        <!-- Tab 4: 其他信息 (OtherInfoRel) -->
        <el-tab-pane label="其他信息" name="other">
          <el-form ref="otherFormRef" :model="form.other" label-width="140px" class="mt-4">
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="废弃化学品处置" prop="disposalWasteChemicals">
                  <el-input
                    v-model="form.other.disposalWasteChemicals"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="1"
                    maxlength="200"
                    show-word-limit
                    placeholder="请输入废弃化学品处置"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="污染包装物处置" prop="disposalContaminatedPackaging">
                  <el-input
                    v-model="form.other.disposalContaminatedPackaging"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="1"
                    maxlength="200"
                    show-word-limit
                    placeholder="请输入污染包装物处置"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="废弃注意事项" prop="abandonmentPrecautions">
                  <el-input
                    v-model="form.other.abandonmentPrecautions"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="1"
                    maxlength="200"
                    show-word-limit
                    placeholder="请输入废弃注意事项"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联合国危险货物编号" prop="unDangerGoodsNumber">
                  <el-input v-model="form.other.unDangerGoodsNumber" :disabled="!isEdit" placeholder="请输入联合国危险货物编号" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联合国运输名称" prop="unShippingName">
                  <el-input v-model="form.other.unShippingName" :disabled="!isEdit" placeholder="请输入联合国运输名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联合国危险性分类" prop="unHazardClassification">
                  <el-input v-model="form.other.unHazardClassification" :disabled="!isEdit" placeholder="请输入联合国危险性分类" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="包装类别" prop="packingCategory">
                  <el-input v-model="form.other.packingCategory" :disabled="!isEdit" placeholder="请输入包装类别" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="海洋污染物" prop="marinePollutantStatus">
                  <el-radio-group v-model="form.other.marinePollutantStatus" :disabled="!isEdit">
                    <el-radio v-for="dict in bus_yes_no" :key="dict.value" :value="parseInt(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="包装方法" prop="packagingMethod">
                  <el-input
                    v-model="form.other.packagingMethod"
                    :disabled="!isEdit"
                    type="textarea"
                    maxlength="500"
                    show-word-limit
                    :rows="2"
                    placeholder="请输入包装方法"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="运输注意事项" prop="precautionsTransportation">
                  <el-input
                    v-model="form.other.precautionsTransportation"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入运输注意事项"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="法规信息" prop="regulatoryInformation">
                  <el-input
                    v-model="form.other.regulatoryInformation"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入法规信息"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="缩略语注释" prop="abbreviationNotes">
                  <el-input
                    v-model="form.other.abbreviationNotes"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入缩略语注释"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="24">
                <el-form-item label="其他信息" prop="otherInformation">
                  <el-input
                    v-model="form.other.otherInformation"
                    :disabled="!isEdit"
                    type="textarea"
                    :rows="2"
                    maxlength="500"
                    show-word-limit
                    placeholder="请输入其他信息"
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>
<script setup name="EmeSdsDetail" lang="ts">
import { getEmeSds, addEmeSds, updateEmeSds } from '@/api/eme/emeSds';
import { listAllEmeSdsBaseInfoRel, addEmeSdsBaseInfoRel, updateEmeSdsBaseInfoRel } from '@/api/eme/emeSdsBaseInfoRel';
import { listAllEmeSdsFeatureInfoRel, addEmeSdsFeatureInfoRel, updateEmeSdsFeatureInfoRel } from '@/api/eme/emeSdsFeatureInfoRel';
import { listAllEmeSdsOtherInfoRel, addEmeSdsOtherInfoRel, updateEmeSdsOtherInfoRel } from '@/api/eme/emeSdsOtherInfoRel';
import { checkPermi } from '@/utils/permission';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const { bus_yes_no } = toRefs<any>(proxy?.useDict('bus_yes_no'));
const title = ref('');
const isEdit = ref(false);
const activeTab = ref('main');
const buttonLoading = ref(false);
const loading = ref(false);
const mainFormRef = ref<ElFormInstance>();
const baseFormRef = ref<ElFormInstance>();
const featureFormRef = ref<ElFormInstance>();
const otherFormRef = ref<ElFormInstance>();
const form = reactive({
  main: {} as any,
  base: {} as any,
  feature: {} as any,
  other: {} as any
});
const rules = reactive({
  main: {
    sdsName: [{ required: true, message: '化学品名称不能为空', trigger: 'blur' }],
    casNo: [{ required: true, message: 'cas号不能为空', trigger: 'blur' }]
  }
});
/** 查询详情 */
const getDetail = async (id: string | number) => {
  loading.value = true;
  try {
    const [mainRes, baseRes, featureRes, otherRes] = await Promise.all([
      getEmeSds(id),
      listAllEmeSdsBaseInfoRel({ sdsId: id } as any),
      listAllEmeSdsFeatureInfoRel({ sdsId: id } as any),
      listAllEmeSdsOtherInfoRel({ sdsId: id } as any)
    ]);
    form.main = mainRes.data;
    if (baseRes.data?.length > 0) form.base = baseRes.data[0];
    if (featureRes.data?.length > 0) form.feature = featureRes.data[0];
    if (otherRes.data?.length > 0) form.other = otherRes.data[0];
  } finally {
    loading.value = false;
  }
};
/** 取消按钮 */
const handleCancel = () => {
  proxy?.$tab.closeOpenPage({ path: '/eme/repository/emeSds' });
};
/** 提交按钮 */
const submitForm = async () => {
  const valid = await mainFormRef.value?.validate();
  if (!valid) return;
  buttonLoading.value = true;
  try {
    let sdsId = form.main.id;
    // 1. 提交主表
    if (sdsId) {
      await updateEmeSds(form.main);
    } else {
      const res = await addEmeSds(form.main);
      // 假设返回格式为 { data: id } 或后台直接修改了传参对象，此处需注意适配
      sdsId = res.data;
    }
    // 2. 提交 Rel 表
    const relPromises = [];
    form.base.sdsId = sdsId;
    relPromises.push(form.base.id ? updateEmeSdsBaseInfoRel(form.base) : addEmeSdsBaseInfoRel(form.base));
    form.feature.sdsId = sdsId;
    relPromises.push(form.feature.id ? updateEmeSdsFeatureInfoRel(form.feature) : addEmeSdsFeatureInfoRel(form.feature));
    form.other.sdsId = sdsId;
    relPromises.push(form.other.id ? updateEmeSdsOtherInfoRel(form.other) : addEmeSdsOtherInfoRel(form.other));
    await Promise.all(relPromises);
    proxy?.$modal.msgSuccess('保存成功');
    handleCancel();
  } finally {
    buttonLoading.value = false;
  }
};
onMounted(async () => {
  const id = route.params.id as string;
  const editParam = route.query.edit as string;
  const hasEditPermi = checkPermi(['eme:emeSds:edit']);
  if (id && id !== 'add') {
    const isEditMode = editParam === 'true' && hasEditPermi;
    title.value = isEditMode ? '修改应急危化品' : '应急危化品详情';
    isEdit.value = isEditMode;
    await getDetail(id);
  } else {
    title.value = '添加应急危化品';
    isEdit.value = true;
  }
});
</script>
<style scoped>
.flex {
  display: flex;
}
.justify-between {
  justify-content: space-between;
}
.justify-center {
  justify-content: center;
}
.items-center {
  align-items: center;
}
.mt-4 {
  margin-top: 1rem;
}
.mt-6 {
  margin-top: 1.5rem;
}
.detail-tabs :deep(.el-tabs__content) {
  padding: 10px 0;
}
</style>