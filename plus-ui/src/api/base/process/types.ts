export interface ProcessVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 工艺名称
   */
  processName: string;

  /**
   * 工艺类型:1=光气及光气化工艺2=电解工艺（氯碱）3=氯化工艺4=硝化工艺5=合成氨工艺6=裂解（裂化）工艺7氟化工艺8=加氢工艺9=重氮化工艺10=氧化工艺11=过氧化工艺12=胺基化工艺13=磺化工艺14=聚合工艺15=烷基化工艺16=新型煤化工工艺17=电石生产工艺18=偶氮化工艺
   */
  processType: number;

  /**
   * 工艺系统简况
   */
  systemOverview: string;

}

export interface ProcessForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 工艺名称
   */
  processName?: string;

  /**
   * 工艺编码
   */
  processCode?: string;

  /**
   * 是否重点监管化工工艺0:否、1：是
   */
  isKeyCrafts?: number;

  /**
   * 是否满足国家规定的要求0:否、1：是
   */
  isKeyCountryNeed?: number;

  /**
   * 工艺类型:1=光气及光气化工艺2=电解工艺（氯碱）3=氯化工艺4=硝化工艺5=合成氨工艺6=裂解（裂化）工艺7氟化工艺8=加氢工艺9=重氮化工艺10=氧化工艺11=过氧化工艺12=胺基化工艺13=磺化工艺14=聚合工艺15=烷基化工艺16=新型煤化工工艺17=电石生产工艺18=偶氮化工艺
   */
  processType?: number;

  /**
   * 投用时间
   */
  useDate?: string;

  /**
   * 重点监控工艺参数
   */
  processParameters?: string;

  /**
   * 工艺危险特点
   */
  processHazardPoint?: string;

  /**
   * 自动控制措施
   */
  controlMeasure?: string;

  /**
   * 最终产品
   */
  finalProduct?: string;

  /**
   * 最终产品1：固体、2：液体、3：气体
   */
  finalMaterialForm?: number;

  /**
   * 中间产品
   */
  intermediateProduct?: string;

  /**
   * 中间产品物质形态1：固体、2：液体、3：气体
   */
  intermediateMaterialForm?: number;

  /**
   * 设计单位
   */
  designUnits?: string;

  /**
   * 反应连续性0：间接性操作，1：半连续操作、2：连续操作
   */
  continuity?: number;

  /**
   * 控制方式0：温度压力联锁、1：安全阀、2：防爆片、3：进料紧急切断、4：报警
   */
  controlMode?: number;

  /**
   * 偏离正常工况后果的评估
   */
  assessment?: string;

  /**
   * 工艺化学原理资料
   */
  chemistryInfo?: string;

  /**
   * 工艺系统简况
   */
  systemOverview?: string;

  /**
   * 持证人数
   */
  holderNumber?: number;

  /**
   * 反应类型1.放热反应2.吸热反应3.高温吸热反应4.绝大多数是放热反应5.吸热反应或放热反应
   */
  reactionType?: number;

  /**
   * 设计单位资质等级
   */
  qualificationLevel?: string;

  /**
   * 重点监控单元
   */
  monitoringUnit?: string;

  /**
   * 岗位操作人数
   */
  operatorsNumber?: number;

  /**
   * 工艺温度(℃)
   */
  temperature?: number;

  /**
   * 工艺压力(Mpa）
   */
  pressure?: number;

  /**
   * 设计的物料最大存储量(吨/方)
   */
  maxStorageCapacity?: number;

}

export interface ProcessQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 工艺名称
   */
  processName?: string;

  /**
   * 工艺类型:1=光气及光气化工艺2=电解工艺（氯碱）3=氯化工艺4=硝化工艺5=合成氨工艺6=裂解（裂化）工艺7氟化工艺8=加氢工艺9=重氮化工艺10=氧化工艺11=过氧化工艺12=胺基化工艺13=磺化工艺14=聚合工艺15=烷基化工艺16=新型煤化工工艺17=电石生产工艺18=偶氮化工艺
   */
  processType?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
