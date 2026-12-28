export interface UnitsServiceRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 第三方项目ID
   */
  thirdUnitProjectId: string | number;

  /**
   * 第三方项目名称
   */
  thirdUnitProjectName: string;

  /**
   * 第三方单位ID
   */
  thirdUnitId: string | number;

  /**
   * 第三方单位名称
   */
  thirdUnitName: string;

  /**
   * 服务名称
   */
  serviceName: string;

  /**
   * 服务开始时间
   */
  serviceStartDate: string;

  /**
   * 服务结束时间
   */
  serviceEndDate: string;

}

export interface UnitsServiceRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 第三方项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 服务名称
   */
  serviceName?: string;

  /**
   * 服务内容
   */
  serviceContent?: string;

  /**
   * 服务开始时间
   */
  serviceStartDate?: string;

  /**
   * 服务结束时间
   */
  serviceEndDate?: string;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 服务附件
   */
  attachment?: string;

}

export interface UnitsServiceRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 第三方项目
   */
  thirdUnitProjectId?: string | number;

  /**
   * 第三方单位
   */
  thirdUnitId?: string | number;

  /**
   * 服务名称
   */
  serviceName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
