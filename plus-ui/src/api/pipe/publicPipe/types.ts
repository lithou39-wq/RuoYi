export interface PublicPipeVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 管理单位
   */
  manageOrgName: string;

  /**
   * 管廊编号
   */
  pipeCode: string;

  /**
   * 管廊名称
   */
  pipeName: string;

  /**
   * 管廊负责人
   */
  leader: string;

  /**
   * 负责人电话
   */
  leaderTel: string;

  /**
   * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
   */
  pipeType: number;

  /**
   * 空间位置：0=地上;1=地下;2=半地下
   */
  pipeSpaceaddress: number;

  /**
   * 投用日期
   */
  pipeUdate: string;

  /**
   * 状态1=启用;0=停用
   */
  pipeState: number;

}

export interface PublicPipeForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 管理单位
   */
  manageOrgName?: string;

  /**
   * 管廊编号
   */
  pipeCode?: string;

  /**
   * 管廊名称
   */
  pipeName?: string;

  /**
   * 管廊负责人
   */
  leader?: string;

  /**
   * 负责人电话
   */
  leaderTel?: string;

  /**
   * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
   */
  pipeType?: number;

  /**
   * 空间位置：0=地上;1=地下;2=半地下
   */
  pipeSpaceaddress?: number;

  /**
   * 管廊层数
   */
  pipePcs?: number;

  /**
   * 管廊宽度（m）
   */
  pipeWidth?: number;

  /**
   * 管廊长度（m）
   */
  pipeLength?: number;

  /**
   * 管控距离（m）
   */
  pipeDistance?: number;

  /**
   * 建设单位
   */
  pipeJunit?: string;

  /**
   * 投用日期
   */
  pipeUdate?: string;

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
   * 坐标线
   */
  geo?: string;

}

export interface PublicPipeQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 管理单位
   */
  manageOrgName?: string;

  /**
   * 管廊名称
   */
  pipeName?: string;

  /**
   * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
   */
  pipeType?: number;

  /**
   * 空间位置：0=地上;1=地下;2=半地下
   */
  pipeSpaceaddress?: number;

  /**
   * 状态1=启用;0=停用
   */
  pipeState?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
