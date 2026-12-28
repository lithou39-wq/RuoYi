export interface PublicPipeframeVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 所属管廊
   */
  pipeId: string | number;

  /**
   * 管架编号
   */
  pipeframeCode: string;

  /**
   * 管架名称
   */
  pipeframeName: string;

  /**
   * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
   */
  pipeframeType: number;

  /**
   * 投用日期
   */
  pipeframeUdate: string;

  /**
   * 状态1=启用;0=停用
   */
  pipeState: number;

}

export interface PublicPipeframeForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 管架编号
   */
  pipeframeCode?: string;

  /**
   * 管架名称
   */
  pipeframeName?: string;

  /**
   * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
   */
  pipeframeType?: number;

  /**
   * 投用日期
   */
  pipeframeUdate?: string;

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

}

export interface PublicPipeframeQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 所属管廊
   */
  pipeId?: string | number;

  /**
   * 管架名称
   */
  pipeframeName?: string;

  /**
   * 状态1=启用;0=停用
   */
  pipeState?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
