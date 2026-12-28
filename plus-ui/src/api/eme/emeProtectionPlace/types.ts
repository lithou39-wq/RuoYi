export interface EmeProtectionPlaceVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 防护目标名称编码
   */
  placeCode: string;

  /**
   * 防护目标名称名称
   */
  placeName: string;

  /**
   * 所属行政区划
   */
  areaCode: string;

  /**
   * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
   */
  placeType: number;

  /**
   * 人口密度1=人数<30;2=30<=人数<100;3=人数≥100
   */
  populationDensity: number;

  /**
   * 是否高敏感场所1=是0否
   */
  isKeyPlace: number;

  /**
   * 负责人
   */
  leader: string;

  /**
   * 联系方式
   */
  leaderTel: string;

  /**
   * 地址
   */
  address: string;

}

export interface EmeProtectionPlaceForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 防护目标名称编码
   */
  placeCode?: string;

  /**
   * 防护目标名称名称
   */
  placeName?: string;

  /**
   * 所属行政区划
   */
  areaCode?: string;

  /**
   * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
   */
  placeType?: number;

  /**
   * 人口密度1=人数<30;2=30<=人数<100;3=人数≥100
   */
  populationDensity?: number;

  /**
   * 是否高敏感场所1=是0否
   */
  isKeyPlace?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 联系方式
   */
  leaderTel?: string;

  /**
   * 地址
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

}

export interface EmeProtectionPlaceQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 防护目标名称名称
   */
  placeName?: string;

  /**
   * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
   */
  placeType?: number;

  /**
   * 是否高敏感场所1=是0否
   */
  isKeyPlace?: number;

  /**
   * 负责人
   */
  leader?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
