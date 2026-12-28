export interface TiktCheckRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=临时用电作业,3=高处作业,4=动土作业,5=断路作业,6=盲板抽堵作业,7=吊装作业,8=受限空间作业
   */
  ticketType: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId: string | number;

  /**
   * 抽查人员
   */
  checker: string;

  /**
   * 检查位置
   */
  checkPosition: string;

  /**
   * 是否必须现场监督作业：1=是0=否
   */
  xcjd: number;

  /**
   * 风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确
   */
  riskResult: number;

  /**
   * 安全措施落实4=全面落实3=基本落实2=部分落实1=未落实
   */
  measureResult: number;

  /**
   * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
   */
  tiktResult: number;

  /**
   * 有无违章:0=无1=有
   */
  isViolation: number;

  /**
   * 违章人员
   */
  violationPerson: string;

  /**
   * 违章类型[多选]:1=票证过期2=未经审批擅自作业3=监护人离岗4=作业人员无证上岗5=交底不到位6=不正确佩戴防护用品7=未做风险辨识8=违章指挥、强令冒险作业9=擅自改变作业方案
   */
  violationType: string;

  /**
   * 有无隐患:0=无1=有
   */
  isDanger: number;

  /**
   * 隐患名称
   */
  dangerName: string;

  /**
   * 隐患描述
   */
  dangerContent: string;

}

export interface TiktCheckRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=临时用电作业,3=高处作业,4=动土作业,5=断路作业,6=盲板抽堵作业,7=吊装作业,8=受限空间作业
   */
  ticketType?: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 抽查人员
   */
  checker?: string;

  /**
   * 检查位置
   */
  checkPosition?: string;

  /**
   * 是否必须现场监督作业：1=是0=否
   */
  xcjd?: number;

  /**
   * 风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确
   */
  riskResult?: number;

  /**
   * 安全措施落实4=全面落实3=基本落实2=部分落实1=未落实
   */
  measureResult?: number;

  /**
   * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
   */
  tiktResult?: number;

  /**
   * 有无违章:0=无1=有
   */
  isViolation?: number;

  /**
   * 违章人员
   */
  violationPerson?: string;

  /**
   * 违章类型[多选]:1=票证过期2=未经审批擅自作业3=监护人离岗4=作业人员无证上岗5=交底不到位6=不正确佩戴防护用品7=未做风险辨识8=违章指挥、强令冒险作业9=擅自改变作业方案
   */
  violationType?: string;

  /**
   * 有无隐患:0=无1=有
   */
  isDanger?: number;

  /**
   * 隐患名称
   */
  dangerName?: string;

  /**
   * 隐患描述
   */
  dangerContent?: string;

}

export interface TiktCheckRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=临时用电作业,3=高处作业,4=动土作业,5=断路作业,6=盲板抽堵作业,7=吊装作业,8=受限空间作业
   */
  ticketType?: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
   */
  tiktResult?: number;

  /**
   * 有无违章:0=无1=有
   */
  isViolation?: number;

  /**
   * 有无隐患:0=无1=有
   */
  isDanger?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
