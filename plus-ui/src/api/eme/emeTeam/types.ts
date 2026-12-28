export interface EmeTeamVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 队伍所属行政区划
   */
  areaCode: string;

  /**
   * 队伍编码
   */
  unitCode: string;

  /**
   * 队伍名称
   */
  unitName: string;

  /**
   * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
   */
  unitType: number;

  /**
   * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
   */
  unitSize: number;

  /**
   * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
   */
  goodAccidentType: string | number;

  /**
   * 标准化等级1=一级2=二级3=三级4=特级5=其他
   */
  standardLevel: number;

  /**
   * 值班室电话
   */
  dutyTel: string;

  /**
   * 总人数
   */
  total: number;

  /**
   * 负责人
   */
  leader: string | number;

  /**
   * 负责人手机号
   */
  leaderTel: string;

  /**
   * 地址
   */
  address: string;

}

export interface EmeTeamForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 队伍所属行政区划
   */
  areaCode?: string;

  /**
   * 队伍编码
   */
  unitCode?: string;

  /**
   * 队伍名称
   */
  unitName?: string;

  /**
   * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
   */
  unitType?: number;

  /**
   * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
   */
  unitSize?: number;

  /**
   * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
   */
  goodAccidentType?: string | number;

  /**
   * 标准化等级1=一级2=二级3=三级4=特级5=其他
   */
  standardLevel?: number;

  /**
   * 成立日期
   */
  establishDate?: string;

  /**
   * 值班室电话
   */
  dutyTel?: string;

  /**
   * 总人数
   */
  total?: number;

  /**
   * 负责人
   */
  leader?: string | number;

  /**
   * 负责人手机号
   */
  leaderTel?: string;

  /**
   * 地址
   */
  address?: string;

  /**
   * 主要装备描述
   */
  mainEquipment?: string;

  /**
   * 专长描述
   */
  specialtyDescription?: string;

  /**
   * 救援经历
   */
  rescueExperience?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeTeamQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 队伍名称
   */
  unitName?: string;

  /**
   * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
   */
  unitType?: number;

  /**
   * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
   */
  unitSize?: number;

  /**
   * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
   */
  goodAccidentType?: string | number;

  /**
   * 标准化等级1=一级2=二级3=三级4=特级5=其他
   */
  standardLevel?: number;

  /**
   * 负责人
   */
  leader?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
