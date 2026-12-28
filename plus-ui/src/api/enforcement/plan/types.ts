export interface PlanVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 执法检查单位[企业信息下拉框]
   */
  enforcementUnit: number;

  /**
   * 执法检查编号
   */
  enforcementCode: string;

  /**
   * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
   */
  enforcementType: number;

  /**
   * 执法检查状态：0=未开始;1=检查中;2=已完成
   */
  lawEnTaskStatus: string;

  /**
   * 发起人姓名
   */
  initiatorName: string;

  /**
   * 发起时间
   */
  nitiatorTime: string;

  /**
   * 执法检查任务描述
   */
  lawEnTaskDes: string;

}

export interface PlanForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 执法检查单位[企业信息下拉框]
   */
  enforcementUnit?: number;

  /**
   * 执法检查编号
   */
  enforcementCode?: string;

  /**
   * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
   */
  enforcementType?: number;

  /**
   * 执法检查开始时间
   */
  enforcementStartTime?: string;

  /**
   * 执法检查结束时间
   */
  enforcementEndTime?: string;

  /**
   * 是否明察暗访1=是0=否
   */
  isCovertInspection?: number;

  /**
   * 是否举报核实1=是0=否
   */
  isReportVerification?: number;

  /**
   * 执法检查状态：0=未开始;1=检查中;2=已完成
   */
  lawEnTaskStatus?: string;

  /**
   * 发起人姓名
   */
  initiatorName?: string;

  /**
   * 发起时间
   */
  nitiatorTime?: string;

  /**
   * 执法检查任务描述
   */
  lawEnTaskDes?: string;

  /**
   * 执法检查任务附件
   */
  lawEnTaskMission?: string;

}

export interface PlanQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 执法检查单位[企业信息下拉框]
   */
  enforcementUnit?: number;

  /**
   * 执法检查计划类型0=年度计划;1=专项计划;2=随机计划;3=临时计划
   */
  enforcementType?: number;

  /**
   * 执法检查状态：0=未开始;1=检查中;2=已完成
   */
  lawEnTaskStatus?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
