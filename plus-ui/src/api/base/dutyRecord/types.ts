export interface DutyRecordVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 值班记录ID
   */
  dutyId: string | number;

  /**
   * 在岗状态1=计划值班2=已下班3=请假
   */
  workerStatus: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface DutyRecordForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 值班记录ID
   */
  dutyId?: string | number;

  /**
   * 在岗状态1=计划值班2=已下班3=请假
   */
  workerStatus?: number;

  /**
   * 值班记录
   */
  workRecord?: string;

  /**
   * 交接内容
   */
  handoverContent?: string;

  /**
   * 注意事项
   */
  precautions?: string;

  /**
   * 领导指示
   */
  leaderInstructions?: string;

  /**
   * 重要事项
   */
  importantItems?: string;

  /**
   * 工作内容
   */
  workContent?: string;

  /**
   * 值班附件
   */
  dutyAttachment?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface DutyRecordQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 值班记录ID
   */
  dutyId?: string | number;

  /**
   * 在岗状态1=计划值班2=已下班3=请假
   */
  workerStatus?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
