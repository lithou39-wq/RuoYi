export interface PublicPipelineOrgVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 所属管线
   */
  pipelineId: string | number;

  /**
   * 管线使用单位编号
   */
  useCode: string;

  /**
   * 所属单位编号
   */
  companyCode: string;

  /**
   * 所属单位
   */
  companyName: string;

  /**
   * 使用类型1=生产2=耗能3=其他
   */
  useType: string;

}

export interface PublicPipelineOrgForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 所属管线
   */
  pipelineId?: string | number;

  /**
   * 管线使用单位编号
   */
  useCode?: string;

  /**
   * 所属单位编号
   */
  companyCode?: string;

  /**
   * 所属单位
   */
  companyName?: string;

  /**
   * 使用类型1=生产2=耗能3=其他
   */
  useType?: string;

}

export interface PublicPipelineOrgQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 所属管线
   */
  pipelineId?: string | number;

  /**
   * 所属单位
   */
  companyName?: string;

  /**
   * 使用类型1=生产2=耗能3=其他
   */
  useType?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
