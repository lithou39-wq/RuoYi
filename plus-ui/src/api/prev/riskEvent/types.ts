export interface RiskEventVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 风险分析单元ID
   */
  riskUnitId: string | number;

  /**
   * 风险事件名称
   */
  riskEventName: string;

  /**
   * 事件类型:1=物体打击2=车辆伤害3=机械伤害4=起重伤害5=触电6=淹溺7=灼烫8=火灾9=高处坠落10=高处坠落11=坍塌12=冒顶片帮13=透水14=放炮15=火药爆炸16=瓦斯爆炸17=容器爆炸18=其他爆炸19=其他伤害【多个使用英文逗号隔开】
   */
  eventType: string;

  /**
   * 事故后果:1=人员死亡2=财产损失3=人身伤害4=疾病5=装置降负荷6=装置停工7=工作环境破坏8=自然环境破坏9=其他【多个使用英文逗号隔开】
   */
  accidentConsequence: string | number;

  /**
   * 风险级别:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  level: number;

  /**
   * 管控层级:1=公司级2=车间级3=班组级4=岗位级
   */
  controlLevel: number;

  /**
   * 管控负责人
   */
  controlPerson: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface RiskEventForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 风险分析单元ID
   */
  riskUnitId?: string | number;

  /**
   * 风险事件名称
   */
  riskEventName?: string;

  /**
   * 事件类型:1=物体打击2=车辆伤害3=机械伤害4=起重伤害5=触电6=淹溺7=灼烫8=火灾9=高处坠落10=高处坠落11=坍塌12=冒顶片帮13=透水14=放炮15=火药爆炸16=瓦斯爆炸17=容器爆炸18=其他爆炸19=其他伤害【多个使用英文逗号隔开】
   */
  eventType?: Array<string | number> | string;

  /**
   * 事故后果:1=人员死亡2=财产损失3=人身伤害4=疾病5=装置降负荷6=装置停工7=工作环境破坏8=自然环境破坏9=其他【多个使用英文逗号隔开】
   */
  accidentConsequence?: Array<string | number> | string;

  /**
   * LS评级的L值:1-5
   */
  lsL?: number;

  /**
   * LS评级的S值:1-5
   */
  lsS?: number;

  /**
   * LEC评级的L值:1=0.1;2=0.2;3=0.5;4=1;5=3;6=6;7=10
   */
  lecL?: number;

  /**
   * LEC评级的E值:1=0.5;2=1;3=2;4=3;5=6;6=10
   */
  lecE?: number;

  /**
   * LEC评级的C值:1=1;2=2;3=7;4=15;5=40;6=100
   */
  lecC?: number;

  /**
   * 风险级别:1=低风险,2=一般风险,3=较大风险,4=重大风险
   */
  level?: number;

  /**
   * 管控层级:1=公司级2=车间级3=班组级4=岗位级
   */
  controlLevel?: number;

  /**
   * 管控负责人
   */
  controlPerson?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface RiskEventQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 风险分析单元ID
   */
  riskUnitId?: string | number;

  /**
   * 风险事件名称
   */
  riskEventName?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
