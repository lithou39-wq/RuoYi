export interface SafetySystemVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 小组名称
   */
  groupName: string;

  /**
   * 层级：1=政府；2=企业
   */
  level: number;

  /**
   * 编号
   */
  serialNumber: number;

  /**
   * 文件名称
   */
  fileName: string;

  /**
   * 附件【5个,pdf】
   */
  attachment: string;

}

export interface SafetySystemForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 小组名称
   */
  groupName?: string;

  /**
   * 层级：1=政府；2=企业
   */
  level?: number;

  /**
   * 编号
   */
  serialNumber?: number;

  /**
   * 文件名称
   */
  fileName?: string;

  /**
   * 附件【5个,pdf】
   */
  attachment?: string;

}

export interface SafetySystemQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 小组名称
   */
  groupName?: string;

  /**
   * 层级：1=政府；2=企业
   */
  level?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
