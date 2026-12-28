export interface EmeOrgVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 机构编码
   */
  institutionCode: string;

  /**
   * 机构名称
   */
  institutionName: string;

  /**
   * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
   */
  type: number;

  /**
   * 机构级别1=国家级2=省级3=市级4=县级5=企业
   */
  leve: number;

  /**
   * 应急组织职责
   */
  duty: string;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 负责人手机号
   */
  leaderTel: string;

}

export interface EmeOrgForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 机构编码
   */
  institutionCode?: string;

  /**
   * 机构名称
   */
  institutionName?: string;

  /**
   * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
   */
  type?: number;

  /**
   * 机构级别1=国家级2=省级3=市级4=县级5=企业
   */
  leve?: number;

  /**
   * 应急组织职责
   */
  duty?: string;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 负责人手机号
   */
  leaderTel?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeOrgQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 机构名称
   */
  institutionName?: string;

  /**
   * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
   */
  type?: number;

  /**
   * 机构级别1=国家级2=省级3=市级4=县级5=企业
   */
  leve?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
