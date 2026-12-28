export interface TiktApprovalRecordVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId: string | number;

  /**
   * 审核节点编码
   */
  nodeNo: number;

  /**
   * 审核节点名称
   */
  nodeName: string;

  /**
   * 火种残留情况1=无残留2=有残留
   */
  hzwclqk: number;

  /**
   * 确认人
   */
  reviewer: string;

  /**
   * 确认人签字
   */
  reviewSign: string;

  /**
   * 处理意见
   */
  opinion: string;

}

export interface TiktApprovalRecordForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 审核节点编码
   */
  nodeNo?: number;

  /**
   * 审核节点名称
   */
  nodeName?: string;

  /**
   * 火种残留情况1=无残留2=有残留
   */
  hzwclqk?: number;

  /**
   * 确认人
   */
  reviewer?: string;

  /**
   * 确认人签字
   */
  reviewSign?: string;

  /**
   * 处理意见
   */
  opinion?: string;

}

export interface TiktApprovalRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
   */
  ticketType?: number;

  /**
   * 关联的特殊作业基础信息id
   */
  ticketId?: string | number;

  /**
   * 审核节点编码
   */
  nodeNo?: number;

  /**
   * 审核节点名称
   */
  nodeName?: string;

  /**
   * 火种残留情况1=无残留2=有残留
   */
  hzwclqk?: number;

  /**
   * 确认人
   */
  reviewer?: string;

  /**
   * 确认人签字
   */
  reviewSign?: string;

  /**
   * 处理意见
   */
  opinion?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
