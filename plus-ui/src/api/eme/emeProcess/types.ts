export interface EmeProcessVO {
  /**
   * 主键 ID
   */
  id: string | number;

  /**
   * 重点监管工艺名称
   */
  processName: string;

  /**
   * 反应类型编码
   */
  reactionTypeCode: string;

  /**
   * 重点监控单元
   */
  keyMonitoringUnit: string;

  /**
   * 工艺简介
   */
  processIntroduction: string;

  /**
   * 工艺危险特点
   */
  processHazardInformation: string;

  /**
   * 典型工艺
   */
  typicalProcess: string;

  /**
   * 重点监管工艺参数
   */
  keyMonitoringProcessParameters: string;

  /**
   * 安全控制基本要求
   */
  basicRequiermentsForSafetyControl: string;

  /**
   * 宜采用的控制方式
   */
  acceptableControlMethod: string;

  /**
   * 是否为落后工艺 0：否1：是
   */
  processStatus: number;

  /**
   * 是否预置数据 0：否1：是
   */
  presetDataStatus: number;

}

export interface EmeProcessForm extends BaseEntity {
  /**
   * 主键 ID
   */
  id?: string | number;

  /**
   * 重点监管工艺名称
   */
  processName?: string;

  /**
   * 反应类型编码
   */
  reactionTypeCode?: string;

  /**
   * 重点监控单元
   */
  keyMonitoringUnit?: string;

  /**
   * 工艺简介
   */
  processIntroduction?: string;

  /**
   * 工艺危险特点
   */
  processHazardInformation?: string;

  /**
   * 典型工艺
   */
  typicalProcess?: string;

  /**
   * 重点监管工艺参数
   */
  keyMonitoringProcessParameters?: string;

  /**
   * 安全控制基本要求
   */
  basicRequiermentsForSafetyControl?: string;

  /**
   * 宜采用的控制方式
   */
  acceptableControlMethod?: string;

  /**
   * 是否为落后工艺 0：否1：是
   */
  processStatus?: number;

  /**
   * 是否预置数据 0：否1：是
   */
  presetDataStatus?: number;

}

export interface EmeProcessQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 重点监管工艺名称
   */
  processName?: string;

  /**
   * 是否预置数据 0：否1：是
   */
  presetDataStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
