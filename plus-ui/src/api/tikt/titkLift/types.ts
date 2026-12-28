export interface TitkLiftVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 作业活动ID
   */
  jobId: string | number;

  /**
   * 作业票编号[自动生成][DHZY+时间+俩位流水号]:DHZY2026042001
   */
  ticketNo: string;

  /**
   * 申请部门
   */
  applicantDeptId: string | number;

  /**
   * 申请人
   */
  applicantPersonId: string | number;

  /**
   * 申请日期
   */
  applicantDate: string;

  /**
   * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
   */
  riskResult: string;

  /**
   * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
   */
  fhyp: string;

  /**
   * 是否承包商作业：1=是0=否
   */
  isContractorWork: number;

  /**
   * 施工单位ID,是承包商作业对应承包商,否则企业部门
   */
  workDepartmentId: string | number;

  /**
   * 作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销
   */
  ticketStatus: number;

  /**
   * 作业是否变更过：1=是0=否
   */
  isChanged: number;

  /**
   * 作业是否取消：1=是0=否
   */
  isCancelled: number;

}

export interface TitkLiftForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 作业票编号
   */
  ticketNo?: string;

  /**
   * 作业活动ID
   */
  jobId?: string | number;

  /**
   * 申请部门
   */
  applicantDeptId?: string | number;

  /**
   * 申请人
   */
  applicantPersonId?: string | number;

  /**
   * 申请日期
   */
  applicantDate?: string;

  /**
   * 作业地点
   */
  workLocation?: string;

  /**
   * 作业内容
   */
  workContent?: string;

  /**
   * 签发时间
   */
  issueTime?: string;

  /**
   * 作业开始时间
   */
  startTime?: string;

  /**
   * 作业结束时间
   */
  endTime?: string;

  /**
   * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
   */
  riskResult?: string;

  /**
   * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
   */
  fhyp?: string;

  /**
   * 视频基础信息视频编码，按照国标编码
   */
  videoCode?: string | number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 监护人
   */
  supervisorId?: string | number;

  /**
   * 监护人证书编号
   */
  supervisorCertificate?: string;

  /**
   * 作业负责人
   */
  workCharge?: string;

  /**
   * 作业负责人证书编号
   */
  workChargeCertificate?: string;

  /**
   * 负责人联系方式
   */
  workChargeTel?: string;

  /**
   * 是否承包商作业：1=是0=否
   */
  isContractorWork?: number;

  /**
   * 施工单位ID,是承包商作业对应承包商,否则企业部门
   */
  workDepartmentId?: string | number;

  /**
   * 作业单位：施工单位名称
   */
  workDepartment?: string;

  /**
   * 施工单位统一社会信用代码：当是承包商作业时，需上传，多个通过英文逗号隔开
   */
  workCreditCode?: string;

  /**
   * 施工人员ID,是承包商作业对应承包商人员否则企业人员
   */
  workerIds?: string | number;

  /**
   * 施工人员信息:姓名、身份证号、特殊作业工种、特殊工作证号。非动火和临时用电不需要传特殊作业工种和特殊工作证号：张三:32013020083058,电焊工,T3201320083058通过英文逗号隔开
   */
  workerName?: string;

  /**
   * 其它特殊作业作业证编号
   */
  otherTicketNos?: string;

  /**
   * 作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销
   */
  ticketStatus?: number;

  /**
   * 作业是否变更过：1=是0=否
   */
  isChanged?: number;

  /**
   * 作业变更原因
   */
  changedCause?: string;

  /**
   * 作业是否取消：1=是0=否
   */
  isCancelled?: number;

  /**
   * 作业作废原因
   */
  cancelledCause?: string;

  /**
   * 吊具名称
   */
  slingName?: string;

  /**
   * 吊物内容
   */
  slingContent?: string;

  /**
   * 司索人
   */
  soren?: string;

  /**
   * 指挥人员
   */
  director?: string;

  /**
   * 吊物质量(顿)
   */
  liftingWeight?: number;

  /**
   * 吊装级别：1:一级2:二级3:三级
   */
  liftLevel?: number;

  /**
   * 安全交底人
   */
  safeDisclosure?: string;

  /**
   * 接收交底人
   */
  receivePerson?: string;

  /**
   * 安全措施编制人
   */
  measureEditor?: string;

  /**
   * 验收人
   */
  acceptPerson?: string;

  /**
   * 验收签字
   */
  acceptPersonSign?: string;

  /**
   * 验收意见
   */
  acceptOpinion?: string;

  /**
   * 验收时间
   */
  acceptTime?: string;

}

export interface TitkLiftQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 申请部门
   */
  applicantDeptId?: string | number;

  /**
   * 申请人
   */
  applicantPersonId?: string | number;

  /**
   * 申请日期
   */
  applicantDate?: string;

  /**
   * 是否承包商作业：1=是0=否
   */
  isContractorWork?: number;

  /**
   * 施工单位ID,是承包商作业对应承包商,否则企业部门
   */
  workDepartmentId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
