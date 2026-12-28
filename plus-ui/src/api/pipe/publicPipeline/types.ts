export interface PublicPipelineVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 所属管廊
   */
  pipeId: string | number;

  /**
   * 管线编号
   */
  pipelineCode: string;

  /**
   * 管线名称
   */
  pipelineName: string;

  /**
   * 所在层数
   */
  pipelineCs: number;

  /**
   * 管位
   */
  pipelinePosition: string;

  /**
   * 涉及危化品【知识库】
   */
  sdsIds: string | number;

  /**
   * 介质名称
   */
  pipelineMedianame: string;

  /**
   * 状态1=启用;0=停用
   */
  pipeState: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface PublicPipelineForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 管线编号
   */
  pipelineCode?: string;

  /**
   * 管线名称
   */
  pipelineName?: string;

  /**
   * 所在层数
   */
  pipelineCs?: number;

  /**
   * 管位
   */
  pipelinePosition?: string;

  /**
   * 涉及危化品【知识库】
   */
  sdsIds?: string | number;

  /**
   * 介质名称
   */
  pipelineMedianame?: string;

  /**
   * 状态1=启用;0=停用
   */
  pipeState?: number;

  /**
   * 备注
   */
  pipeRemarks?: string;

  /**
   * 资料附件
   */
  pipeInfomation?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface PublicPipelineQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 管线名称
   */
  pipelineName?: string;

  /**
   * 涉及危化品【知识库】
   */
  sdsIds?: string | number;

  /**
   * 状态1=启用;0=停用
   */
  pipeState?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
