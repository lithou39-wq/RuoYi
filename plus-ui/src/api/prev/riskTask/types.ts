export interface RiskTaskVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 管控措施 ID
   */
  riskMeasureId: string | number;

  /**
   * 隐患排查内容
   */
  troubleshootContent: string;

  /**
   * 巡检周期
   */
  checkCycle: number;

  /**
   * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
   */
  checkCycleUnit: number;

  /**
   * 排查人多选
   */
  checkPersonIds: Array<string | number> | string;

  /**
   * 部门id
   */
  deptId: string | number;

  /**
   * 启用状态（1启用 0停用）
   */
  taskStatus: number;
}

export interface RiskTaskForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 管控措施 ID
   */
  riskMeasureId?: string | number;

  /**
   * 隐患排查内容
   */
  troubleshootContent?: string;

  /**
   * 巡检周期
   */
  checkCycle?: number;

  /**
   * 巡检周期单位：1 = 小时；2 = 天；3 = 月；4 = 年
   */
  checkCycleUnit?: number;

  /**
   * 任务开始时间
   */
  taskStartTime?: string;

  /**
   * 工作开始时间，指每日该任务开始执
行的时间，当巡检周期是小时的时候为必填
   */
  workStartTime?: string;

  /**
   * 工作结束时间，指每日该任务结束执行
的时间，当巡检周期是小时的时候为必填
   */
  workEndTime?: string;

  /**
   * 工作日类型：0 = 每天；1 = 法定工作日（我国职工的标准工作日，即国家机关、事业单位实行的统一工作时间）;2 = 非法定工作日（法定节假日及非调休周末，即除法定工作日外的时间）
   */
  workDayType?: number;

  /**
   * 任务类型：0 = 日常任务；1 = 主要负责人任务；2 = 技术负责人任务；3 = 操作负责人任务
   */
  workType?: number;

  /**
   * 包保任务对应项,当任务类型为主要负责人任务1-9、
技术负责人任务1-9，操作负责人任务时1-10，此项为必填。
   */
  taskNum?: number;

  /**
   * 排查人多选
   */
  checkPersonIds?: string | number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 角色状态（1启用 0停用）
   */
  taskStatus?: number;
}

export interface RiskTaskQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 管控措施 ID
   */
  riskMeasureId?: string | number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
