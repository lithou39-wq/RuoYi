export interface InputTaskVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 省厅下发任务ID
   */
  govTaskId: string | number;

  /**
   * 任务名称 
   */
  taskName: string;

  /**
   * 任务开始时间
   */
  taskStartTime: string;

  /**
   * 任务结束时间
   */
  taskEndTime: string;

  /**
   * 任务描述
   */
  taskContent: string;

  /**
   * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
   */
  taskType: number;

}

export interface InputTaskForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 省厅下发任务ID
   */
  govTaskId?: string | number;

  /**
   * 任务名称 
   */
  taskName?: string;

  /**
   * 任务开始时间
   */
  taskStartTime?: string;

  /**
   * 任务结束时间
   */
  taskEndTime?: string;

  /**
   * 任务描述
   */
  taskContent?: string;

  /**
   * 任务类型0=重大危险源企业专项检查1=油气储存企业专项检查
   */
  taskType?: number;

}

export interface InputTaskQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 省厅下发任务ID
   */
  govTaskId?: string | number;

  /**
   * 任务名称 
   */
  taskName?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
