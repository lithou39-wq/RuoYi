export interface RiskUnitStopVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 重大危险源ID
   */
  dangerId: number | string;

  /**
   * 重大危险源名称
   */
  hazardName?: string;

  /**
   * 所属风险单元ID
   */
  riskUnitId: string | number;

  /**
   * 风险单元名称
   */
  riskUnitName?: string;

  /**
   * 装置停用或者检维修开始时间
   */
  stopStartTime: string;

  /**
   * 装置停用或者检维修结束时间
   */
  stopEndTime: string;

  /**
   * 描述停用原因
   */
  stopReason: string;

  /**
   * 部门id
   */
  deptId: string | number;

  /**
   * 部门名称
   */
  deptName?: string;

}

export interface RiskUnitStopForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 重大危险源ID
   */
  dangerId?: number | string;

  /**
   * 所属风险单元ID
   */
  riskUnitId?: string | number;

  /**
   * 装置停用或者检维修开始时间
   */
  stopStartTime?: string;

  /**
   * 装置停用或者检维修结束时间
   */
  stopEndTime?: string;

  /**
   * 描述停用原因
   */
  stopReason?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface RiskUnitStopQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 重大危险源ID
   */
  dangerId?: number | string;

  /**
   * 所属风险单元ID
   */
  riskUnitId?: string | number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
