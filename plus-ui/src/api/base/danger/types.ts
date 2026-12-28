export interface DangerVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 重大危险源名称
   */
  hazardName: string;

  /**
   * 重大危险源简称
   */
  hazardShortName: string;

  /**
   * 重大危险源编码
   */
  hazardCode: string;

  /**
   * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危
险源（一般危险源）
   */
  levelCode: number;

  /**
   * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
   */
  hazardFacility: number;

  /**
   * 所在位置
   */
  location: string;

  /**
   * 投产日期
   */
  productionDate: string;

  /**
   * 运行状态0:停用1:启用
   */
  runningStatus: number;

  /**
   * 技术负责人
   */
  responsible: string;

  /**
   * 技术负责人
   */
  technical: string;

  /**
   * 操作负责人
   */
  operation: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface DangerForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 重大危险源名称
   */
  hazardName?: string;

  /**
   * 重大危险源简称
   */
  hazardShortName?: string;

  /**
   * 重大危险源编码
   */
  hazardCode?: string;

  /**
   * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危
险源（一般危险源）
   */
  levelCode?: number;

  /**
   * R值
   */
  rValue?: number;

  /**
   * 行政区域编码
   */
  areaCode?: string;

  /**
   * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
   */
  hazardFacility?: number;

  /**
   * 所在位置
   */
  location?: string;

  /**
   * 投产日期
   */
  productionDate?: string;

  /**
   * 危险源备案有效期始
   */
  validityPeriodStart?: string | number;

  /**
   * 危险源备案有效期止
   */
  validityPeriodEnd?: string | number;

  /**
   * 附件
   */
  attachmentPath?: string;

  /**
   * 周边防护目标最近距离（米）
   */
  nearestDistance?: number;

  /**
   * 外边界500米范围人数估算
   */
  externalBoundaryPersonNum?: number;

  /**
   * 是否在化工园区内1=是0=否
   */
  inIndustrialPark?: number;

  /**
   * 所属化工园区名称
   */
  parkName?: string;

  /**
   * 生产能力
   */
  produceAbility?: string;

  /**
   * 是否涉及重点监管工艺1=是0=否
   */
  isHazardCrafts?: number;

  /**
   * 装置区危险源关联的重点监管工艺
   */
  hazardCrafts?: string;

  /**
   * 是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是
   */
  toxicStatus?: number;

  /**
   * 是否装备自动化控制系统 0：否，1：是
   */
  autoStatus?: number;

  /**
   * 是否装备紧急停车系统 0：否，1：是
   */
  parkStatus?: number;

  /**
   * 是否在人口密集区 0：否，1：是
   */
  populationStatus?: number;

  /**
   * 运行状态0:停用1:启用
   */
  runningStatus?: number;

  /**
   * 评级方式 0自动 1手动
   */
  gradeMethod?: number;

  /**
   * R值α校正系数
   */
  rvalueAlpha?: number;

  /**
   * 重大危险源职工人数
   */
  staffNum?: number;

  /**
   * 是否配备SIS系统 0：否，1：是
   */
  sisStatus?: number;

  /**
   * 防雷防静电设施是否定期接受检测1=是0=否
   */
  lightningCheckFlag?: number;

  /**
   * 防雷防静电设施检测到期时间
   */
  lightningCheckOverdue?: string;

  /**
   * 电设施最近一次检测时间
   */
  lightningCheckTime?: string;

  /**
   * 3 年内安全事故情况
   */
  accident?: string | number;

  /**
   * 技术负责人
   */
  responsible?: string;

  /**
   * 技术负责人联系方式
   */
  responsibleTel?: string;

  /**
   * 主要负责人职责
   */
  responsiblePost?: string;

  /**
   * 技术负责人
   */
  technical?: string;

  /**
   * 技术负责人联系方式
   */
  technicalTel?: string;

  /**
   * 技术负责人职责
   */
  technicalPost?: string;

  /**
   * 操作负责人
   */
  operation?: string;

  /**
   * 操作负责人联系方式
   */
  operationTel?: string;

  /**
   * 操作负责人职责
   */
  operationPost?: string;

  /**
   * 坐标面
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface DangerQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 重大危险源名称
   */
  hazardName?: string;

  /**
   * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危
险源（一般危险源）
   */
  levelCode?: number;

  /**
   * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
   */
  hazardFacility?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
