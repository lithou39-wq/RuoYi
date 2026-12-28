export interface EmergencyCardVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId: string | number;

  /**
   * 应急卡名称
   */
  emergencyName: string;

  /**
   * 应急卡编号
   */
  emergencyCode: string;

  /**
   * 制卡人
   */
  emergencyer: string;

  /**
   * 主要责任人
   */
  leader: string;

  /**
   * 所属岗位
   */
  position: string;

  /**
   * 内部应急电话
   */
  inEmergencyPhone: string;

  /**
   * 外部应急电话
   */
  outEmergencyPhone: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface EmergencyCardForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 应急卡名称
   */
  emergencyName?: string;

  /**
   * 应急卡编号
   */
  emergencyCode?: string;

  /**
   * 制卡人
   */
  emergencyer?: string;

  /**
   * 主要责任人
   */
  leader?: string;

  /**
   * 所属岗位
   */
  position?: string;

  /**
   * 制卡时间
   */
  emergencyDate?: string;

  /**
   * 事故风险
   */
  accidentRisk?: string | number;

  /**
   * 发生场所
   */
  place?: string;

  /**
   * 应急卡附件
   */
  file?: string;

  /**
   * 工艺说明
   */
  processDesc?: string;

  /**
   * 事故特征
   */
  accidentFeature?: string | number;

  /**
   * 危害描述
   */
  hazardDesc?: string;

  /**
   * 步骤说明
   */
  stepInstructions?: string;

  /**
   * 处置措施
   */
  disposalMeasures?: string;

  /**
   * 注意事项
   */
  precautions?: string;

  /**
   * 内部应急电话
   */
  inEmergencyPhone?: string;

  /**
   * 外部应急电话
   */
  outEmergencyPhone?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface EmergencyCardQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析对象ID
   */
  riskObjectId?: string | number;

  /**
   * 应急卡名称
   */
  emergencyName?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
