export interface EmeSdsFeatureInfoRelVO {
  /**
   * id
   */
  id: string | number;

  /**
   * sds_id
   */
  sdsId: string | number;

}

export interface EmeSdsFeatureInfoRelForm extends BaseEntity {
  /**
   * id
   */
  id?: string | number;

  /**
   * sds_id
   */
  sdsId?: string | number;

  /**
   * 外观和性状
   */
  appearanceCharacter?: string;

  /**
   * 气味
   */
  smell?: string;

  /**
   * PH
   */
  ph?: string;

  /**
   * 熔点
   */
  meltingPoint?: string;

  /**
   * 沸点
   */
  boilingPoint?: string;

  /**
   * 升华点
   */
  sublimationPoint?: string;

  /**
   * 临界温度
   */
  criticalTemperature?: string;

  /**
   * 临界压力
   */
  criticalPressure?: string;

  /**
   * 饱和蒸汽压
   */
  saturatedVaporPressure?: string;

  /**
   * 相对蒸汽密度
   */
  relativeVaporDensity?: string;

  /**
   * 相对密度
   */
  relativeDensity?: string;

  /**
   * 辛醇/水分配系数
   */
  octanolWaterPartitionCoefficient?: string;

  /**
   * 分解温度
   */
  decompositionTemperature?: string;

  /**
   * 自燃温度
   */
  autoignitionTemperature?: string;

  /**
   * 燃烧热
   */
  heatCombustion?: string;

  /**
   * 热值
   */
  calorificValue?: string;

  /**
   * 汽化热
   */
  heatVaporization?: string;

  /**
   * 闪点
   */
  flashPoint?: string;

  /**
   * 爆炸上限
   */
  upperExplosionLimit?: string;

  /**
   * 爆炸下限
   */
  lowerExplosiveLimit?: string;

  /**
   * 最小点火能MIE
   */
  minIgnitionEnergyMie?: string;

  /**
   * 最小爆炸浓度MEC
   */
  minExplosiveConcentrationMec?: string;

  /**
   * 黏度
   */
  viscosity?: string;

  /**
   * 绝热指数
   */
  adiabaticIndex?: string;

  /**
   * 放射性 0：否，1：是
   */
  radioactivity?: number;

  /**
   * 软化点
   */
  softeningPoint?: string;

  /**
   * 溶解性
   */
  solubility?: string;

  /**
   * 定压比热容
   */
  specificHeatCapacityConstantPressure?: string;

  /**
   * 稳定性
   */
  stability?: string;

  /**
   * 危险反应
   */
  hazardousReactions?: string;

  /**
   * 避免接触反应
   */
  conditionsAvoidContact?: string | number;

  /**
   * 禁配物
   */
  forbiddenCompound?: string | number;

  /**
   * 危险的分解产物
   */
  hazardousDecompositionProducts?: string;

  /**
   * 急性毒性
   */
  acuteToxicity?: string;

  /**
   * 皮肤刺激或腐蚀
   */
  skinIrritationCorrosion?: string;

  /**
   * 眼睛刺激或腐蚀
   */
  eyeIrritationCorrosion?: string;

  /**
   * 呼吸或皮肤过敏
   */
  respiratorySkinAllergy?: string;

  /**
   * 生殖细胞突变性
   */
  germCellMutagenicity?: string;

  /**
   * 致癌性
   */
  carcinogenicity?: string;

  /**
   * 生殖毒性
   */
  reproductiveToxicity?: string;

  /**
   * 一次接触
   */
  oneContact?: string;

  /**
   * 反复接触
   */
  repeatedContact?: string;

  /**
   * 吸入危害
   */
  inhalationHazard?: string;

  /**
   * 毒性终点浓度-1
   */
  toxicEndPointConcentration1?: string;

  /**
   * 毒性终点浓度-2
   */
  toxicEndPointConcentration2?: string;

  /**
   * 生态毒性
   */
  ecotoxicity?: string;

  /**
   * 生物降解性
   */
  biodegradability?: string;

  /**
   * 非生物降解性
   */
  nonBiodegradable?: string;

  /**
   * 潜在生物积累性
   */
  potentialBioaccumulation?: string;

  /**
   * 土壤中迁移性
   */
  mobilitySoil?: string;

}

export interface EmeSdsFeatureInfoRelQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * sds_id
   */
  sdsId?: string | number;
}
