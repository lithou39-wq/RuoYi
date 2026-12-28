export interface EmePlanInfoVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 预案编码
   */
  planCode: string;

  /**
   * 预案名称
   */
  planName: string;

  /**
   * 行政区划
   */
  areaCode: string;

  /**
   * 编制单位
   */
  preparationOrg: string;

  /**
   * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
   */
  planType: number;

  /**
   * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
   */
  planLevel: number;

  /**
   * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  responseLevel: number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType: string | number;

  /**
   * 风险是否告知周边单位：1=是;0=否
   */
  riskHasToldYesOrNo: number;

  /**
   * 备注
   */
  remark: string;

  /**
   * 备案部门性质01=应急;02=交通运输;99=其他
   */
  recordDepartNature: number;

  /**
   * 预案评估状态1=有效期;2=超期
   */
  planReviewedState: number;

  /**
   * 评估意见1=需要修订;2=不需要修订
   */
  planReviewedComments: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface EmePlanInfoForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 预案编码
   */
  planCode?: string;

  /**
   * 预案名称
   */
  planName?: string;

  /**
   * 行政区划
   */
  areaCode?: string;

  /**
   * 编制单位
   */
  preparationOrg?: string;

  /**
   * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
   */
  planType?: number;

  /**
   * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
   */
  planLevel?: number;

  /**
   * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  responseLevel?: number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType?: Array<string | number> | string | number;

  /**
   * 风险是否告知周边单位：1=是;0=否
   */
  riskHasToldYesOrNo?: number;

  /**
   * 风险告知周边的其他单位资料附件
   */
  riskHasToldMaterial?: string;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 预案评审人签字
   */
  planReviewerSign?: string;

  /**
   * 预案评审日期
   */
  planReviewDate?: string;

  /**
   * 预案评审意见
   */
  planReviewComments?: string;

  /**
   * 初次发布日期
   */
  publishedFirstTimeDate?: string;

  /**
   * 初次备案日期
   */
  recordFirstTimeDate?: string;

  /**
   * 备案部门
   */
  recordDepart?: string;

  /**
   * 备案部门性质01=应急;02=交通运输;99=其他
   */
  recordDepartNature?: number;

  /**
   * 预案备案登记资料附件
   */
  planToRecordMaterial?: string;

  /**
   * 最近发布日期
   */
  publishedRecentlyDate?: string;

  /**
   * 最近定期评估日期
   */
  reviewedRecentlyDate?: string;

  /**
   * 最近备案日期
   */
  recordedRecentlyDate?: string;

  /**
   * 定期评估周期【月】
   */
  reviewedRecentlyCycle?: number;

  /**
   * 预案评估状态1=有效期;2=超期
   */
  planReviewedState?: number;

  /**
   * 评估意见1=需要修订;2=不需要修订
   */
  planReviewedComments?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface EmePlanInfoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 预案名称
   */
  planName?: string;

  /**
   * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
   */
  planType?: number;

  /**
   * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
   */
  planLevel?: number;

  /**
   * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
   */
  responseLevel?: number;

  /**
   * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
   */
  accidentType?: string | number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
