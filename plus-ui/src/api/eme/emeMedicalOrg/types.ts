export interface EmeMedicalOrgVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 医院名称
   */
  hospitalName: string;

  /**
   * 所属行政区划
   */
  areaCode: string;

  /**
   * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
   */
  hospitalType: number;

  /**
   * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
   */
  institutionLevel: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

  /**
   * 固定电话
   */
  landline: string;

  /**
   * 地址
   */
  address: string;

}

export interface EmeMedicalOrgForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 医院名称
   */
  hospitalName?: string;

  /**
   * 所属行政区划
   */
  areaCode?: string;

  /**
   * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
   */
  hospitalType?: number;

  /**
   * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
   */
  institutionLevel?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 固定电话
   */
  landline?: string;

  /**
   * 床位数
   */
  bedsNum?: number;

  /**
   * 救护车数量
   */
  ambulancesNum?: number;

  /**
   * 医院简介
   */
  introduction?: string;

  /**
   * 地址
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeMedicalOrgQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 医院名称
   */
  hospitalName?: string;

  /**
   * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
   */
  hospitalType?: number;

  /**
   * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
   */
  institutionLevel?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
