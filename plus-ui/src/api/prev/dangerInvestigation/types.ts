export interface DangerInvestigationVO {
  /** 主键 */
  id: string | number;
  /** 隐患名称 */
  dangerName: string;
  /** 隐患等级 */
  dangerLevel: number;
  /** 隐患来源 */
  dangerSrc: number;
  /** 治理类型 */
  dangerManageType: number;
  /** 隐患描述 */
  dangerDesc: string;
  /** 隐患详情内容 */
  dangerReason: string;
  /** 隐患状态 */
  dangerState: number;
  /** 隐患类型 */
  hazardDangerType: number;
  /** 隐患类别 */
  hazardCategory: number;
  /** 整改责任人 */
  liablePerson: string;
  /** 验收人姓名 */
  checkAcceptPerson: string;
  /** 验收时间 */
  checkAcceptTime: string;
  /** 登记人 */
  registrant: string;
  /** 登记时间 */
  registTime: string;
  /** 部门id */
  deptId: string | number;
}

export interface DangerInvestigationForm extends BaseEntity {
  id?: string | number;
  hazardCode?: string;
  dangerId?: string | number;
  riskMeasureId?: string | number;
  checkRecordId?: string | number;
  dangerName?: string;
  dangerLevel?: number;
  dangerSrc?: number;
  dangerManageType?: number;
  dangerDesc?: string;
  dangerReason?: string;
  controlMeasures?: string;
  cost?: number;
  dangerManageDeadline?: string;
  dangerState?: number;
  hazardDangerType?: number;
  hazardCategory?: number;
  registrantId?: string | number;
  registrant?: string;
  registTime?: string;
  liablePersonId?: string | number;
  liablePerson?: string;
  checkAcceptPersonId?: string | number;
  checkAcceptPerson?: string;
  checkAcceptTime?: string;
  checkAcceptComment?: string;
  dangerPic?: string;
  dangerRectPic?: string;
  deptId?: string | number;
  geo?: string;
}

export interface DangerInvestigationQuery extends PageQuery {
  tenantId?: string | number;
  dangerName?: string;
  dangerLevel?: string | number;
  dangerSrc?: string | number;
  dangerState?: string | number;
  dangerManageType?: number;
  hazardCategory?: number;
  params?: any;
}
