export interface InputTaskCheckItemVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 省厅下发专项检测项ID
   */
  govCheckId: string | number;

  /**
   * 任务ID 
   */
  taskId: string | number;

  /**
   * 检查序号,与专项检查细则一致
   */
  checkName: string;

  /**
   * 检查内容
   */
  checkContent: string;

  /**
   * 检查方式
   */
  checkWay: string;

  /**
   * 检查依据
   */
  checkBasis: string;

  /**
   * 适用场所
   */
  applicablePlace: string;

}

export interface InputTaskCheckItemForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 省厅下发专项检测项ID
   */
  govCheckId?: string | number;

  /**
   * 任务ID 
   */
  taskId?: string | number;

  /**
   * 检查序号,与专项检查细则一致
   */
  checkName?: string;

  /**
   * 检查内容
   */
  checkContent?: string;

  /**
   * 检查方式
   */
  checkWay?: string;

  /**
   * 检查依据
   */
  checkBasis?: string;

  /**
   * 适用场所
   */
  applicablePlace?: string;

}

export interface InputTaskCheckItemQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
