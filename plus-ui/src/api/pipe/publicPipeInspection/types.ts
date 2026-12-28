export interface PublicPipeInspectionVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 巡检管廊ID
   */
  pipeId: string | number;

  /**
   * 巡检开始时间
   */
  inspectionStartTime: string;

  /**
   * 巡检结束时间
   */
  inspectionEndTime: string;

  /**
   * 巡检人
   */
  inspectionPerson: string;

  /**
   * 巡检单位
   */
  inspectionOrg: string;

  /**
   * 巡检结果
   */
  inspectionResult: string;

}

export interface PublicPipeInspectionForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 巡检管廊ID
   */
  pipeId?: string | number;

  /**
   * 巡检开始时间
   */
  inspectionStartTime?: string;

  /**
   * 巡检结束时间
   */
  inspectionEndTime?: string;

  /**
   * 巡检人
   */
  inspectionPerson?: string;

  /**
   * 巡检单位
   */
  inspectionOrg?: string;

  /**
   * 巡检结果
   */
  inspectionResult?: string;

  /**
   * 巡检记录附件
   */
  inspectionRecord?: string;

}

export interface PublicPipeInspectionQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 巡检管廊ID
   */
  pipeId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
