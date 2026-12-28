export interface EmeAccidentVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 事故名称
   */
  accidentName: string | number;

  /**
   * 事故发生时间
   */
  accidentTime: string | number;

  /**
   * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  accidentLevel: string | number;

  /**
   * 事故装置
   */
  accidentDevice: string | number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType: string | number;

  /**
   * 事故地点
   */
  accidentLocation: string | number;

  /**
   * 事故描述
   */
  accidentContent: string | number;

  /**
   * 已采取措施
   */
  accidentOverview: string | number;

  /**
   * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
   */
  dispositionStatus: number;

  /**
   * 事故状态1=未处置2=救援中3=已处置
   */
  accidentStatus: string | number;

}

export interface EmeAccidentForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 事故名称
   */
  accidentName?: string | number;

  /**
   * 事故发生时间
   */
  accidentTime?: string | number;

  /**
   * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  accidentLevel?: string | number;

  /**
   * 匹配相同事故类型的预案[单选]
   */
  planId?: string | number;

  /**
   * 涉及危险化学品[知识库多选]
   */
  sdsId?: string | number;

  /**
   * 事故装置
   */
  accidentDevice?: string | number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType?: string | number;

  /**
   * 事故地点
   */
  accidentLocation?: string | number;

  /**
   * 事故描述
   */
  accidentContent?: string | number;

  /**
   * 接警人
   */
  dispatcher?: string;

  /**
   * 报警人
   */
  caller?: string;

  /**
   * 报警电话
   */
  policeCall?: string;

  /**
   * 接警时间
   */
  policeTime?: string;

  /**
   * 死亡人数
   */
  deathToll?: number;

  /**
   * 重伤人数
   */
  seriouslyInjuredNumber?: number;

  /**
   * 轻伤人数
   */
  minorInjuriesNumber?: number;

  /**
   * 失踪人数
   */
  missingNumber?: number;

  /**
   * 受困人数
   */
  trappedNumber?: number;

  /**
   * 已采取措施
   */
  accidentOverview?: string | number;

  /**
   * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
   */
  dispositionStatus?: number;

  /**
   * 事故现场图
片
   */
  accidentPic?: string | number;

  /**
   * 事故状态1=未处置2=救援中3=已处置
   */
  accidentStatus?: string | number;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeAccidentQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 事故名称
   */
  accidentName?: string | number;

  /**
   * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  accidentLevel?: string | number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType?: string | number;

  /**
   * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
   */
  dispositionStatus?: number;

  /**
   * 事故状态1=未处置2=救援中3=已处置
   */
  accidentStatus?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
