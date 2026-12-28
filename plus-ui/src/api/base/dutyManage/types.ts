export interface DutyManageVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 值班时间
   */
  dutyDate: string;

  /**
   * 值班班次1=班次一;2=班次二；3=班次三
   */
  dutyNum: number;

  /**
   * 上岗时间
   */
  startTime: string;

  /**
   * 离岗时间
   */
  endTime: string;

  /**
   * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
   */
  week: number;

  /**
   * 部门id
   */
  deptId: string | number;

  /**
   * 人员明细列表
   */
  personList?: any[];
  personBoList?: any[];

}

export interface DutyManageForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 值班时间
   */
  dutyDate?: string;

  /**
   * 值班班次1=班次一;2=班次二；3=班次三
   */
  dutyNum?: number;

  /**
   * 上岗时间
   */
  startTime?: string;

  /**
   * 离岗时间
   */
  endTime?: string;

  /**
   * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
   */
  week?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 人员明细列表
   */
  personBoList?: any[];

}

export interface DutyManageQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 值班班次1=班次一;2=班次二；3=班次三
   */
  dutyNum?: number;

  /**
   * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
   */
  week?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
