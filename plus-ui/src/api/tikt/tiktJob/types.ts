export interface TiktJobVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 申请人默认当前人，可以选择
   */
  applicantId: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType: string;

  /**
   * 作业实际开始
   */
  startTime: string;

  /**
   * 作业结束时间
   */
  endTime: string;

  /**
   * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
   */
  riskResult: string;

  /**
   * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
   */
  fhyp: string;

  /**
   * 监护人员
   */
  supervisorId: string | number;

  /**
   * 作业负责人
   */
  workCharge: string;

  /**
   * 是否承包商作业：1=是0=否
   */
  isContractorWork: number;

  /**
   * 施工单位ID,是承包商作业对应承包商,否则企业部门
   */
  workDepartmentId: string | number;

  /**
   * 施工人员姓名，通过英文逗号隔开
   */
  workerName: string;

  /**
   * 部门id
   */
  deptId: string | number;

  /**
   * 作业内容
   */
  ticketContent: string;

}

export interface TiktJobForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 申请人默认当前人，可以选择
   */
  applicantId?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: string;

  /**
   * 作业实际开始
   */
  startTime?: string;

  /**
   * 作业结束时间
   */
  endTime?: string;

  /**
   * 作业地点
   */
  ticketPosition?: string;

  /**
   * 作业内容
   */
  ticketContent?: string;

  /**
   * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
   */
  riskResult?: string;

  /**
   * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
   */
  fhyp?: string;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 监护人员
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
   * 施工人员ID,是承包商作业对应承包商人员否则企业人员
   */
  workerIds?: string | number;

  /**
   * 施工人员姓名，通过英文逗号隔开
   */
  workerName?: string;

  /**
   * 施工单位统一社会信用代码，当是承包商作业时自动填充
   */
  socialCreditCode?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface TiktJobQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 申请人默认当前人，可以选择
   */
  applicantId?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
