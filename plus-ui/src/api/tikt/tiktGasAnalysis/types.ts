export interface TiktGasAnalysisVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType: number;

  /**
   * 特殊作业基础信息id
   */
  ticketId: string | number;

  /**
   * 采样分析部位1=上部2=中部3=下部
   */
  analysisSite: number;

  /**
   * 采样地点
   */
  sampPosition: string;

  /**
   * 气体名称
   */
  gasName: string;

  /**
   * 合理标准【气体上限-下限】
   */
  eligibility: string;

  /**
   * 气体cas号
   */
  gasCash: string;

  /**
   * 气体类型1=有毒2=可燃3=氧气
   */
  gasType: number;

  /**
   * 采样时间
   */
  sampTime: string;

  /**
   * 分析结果:1=合格2=不合格
   */
  analyticResult: number;

  /**
   * 分析人
   */
  assayer: string;

  /**
   * 签名
   */
  sign: string;

  /**
   * 采集数值
   */
  value: string;

  /**
   * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
   */
  unit: number;

}

export interface TiktGasAnalysisForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: number;

  /**
   * 特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 采样分析部位1=上部2=中部3=下部
   */
  analysisSite?: number;

  /**
   * 采样地点
   */
  sampPosition?: string;

  /**
   * 气体名称
   */
  gasName?: string;

  /**
   * 合理标准【气体上限-下限】
   */
  eligibility?: string;

  /**
   * 气体cas号
   */
  gasCash?: string;

  /**
   * 气体类型1=有毒2=可燃3=氧气
   */
  gasType?: number;

  /**
   * 采样时间
   */
  sampTime?: string;

  /**
   * 分析结果:1=合格2=不合格
   */
  analyticResult?: number;

  /**
   * 分析人
   */
  assayer?: string;

  /**
   * 签名
   */
  sign?: string;

  /**
   * 采集数值
   */
  value?: string;

  /**
   * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
   */
  unit?: number;

}

export interface TiktGasAnalysisQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: number;

  /**
   * 特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 采样分析部位1=上部2=中部3=下部
   */
  analysisSite?: number;

  /**
   * 采样地点
   */
  sampPosition?: string;

  /**
   * 气体名称
   */
  gasName?: string;

  /**
   * 合理标准【气体上限-下限】
   */
  eligibility?: string;

  /**
   * 气体cas号
   */
  gasCash?: string;

  /**
   * 气体类型1=有毒2=可燃3=氧气
   */
  gasType?: number;

  /**
   * 采样时间
   */
  sampTime?: string;

  /**
   * 分析结果:1=合格2=不合格
   */
  analyticResult?: number;

  /**
   * 分析人
   */
  assayer?: string;

  /**
   * 签名
   */
  sign?: string;

  /**
   * 采集数值
   */
  value?: string;

  /**
   * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
   */
  unit?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
