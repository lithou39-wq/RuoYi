export interface CompanyPromiseVO {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 承诺日期
   */
  createDate: string;

  /**
   * 承诺时间
   */
  promiseTime: string;

  /**
   * 承诺人
   */
  commitment: string;

  /**
   * 承诺公告
   */
  promiseNotice: string;

}

export interface CompanyPromiseForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 生产装置套数
   */
  unitsNum?: number;

  /**
   * 运行装置套数
   */
  runNum?: number;

  /**
   * 停产装置套数
   */
  parkNum?: number;

  /**
   * 重点监管工艺种类
   */
  processNum?: number;

  /**
   * 重点监管危化品种类
   */
  dangerNum?: number;

  /**
   * 断路用电数量
   */
  roadWorkNum?: number;

  /**
   * 动土作业数量
   */
  soilWorkNum?: number;

  /**
   * 高处作业数量
   */
  highWorkNum?: number;

  /**
   * 临时用电作业数量
   */
  electricityWorkNum?: number;

  /**
   * 吊装作业数量
   */
  liftingWorkNum?: number;

  /**
   * 盲板作业数量
   */
  blindplateWorkNum?: number;

  /**
   * 特级动火作业数量
   */
  firesWorkNum?: number;

  /**
   * 二级动火作业数量
   */
  fire2WorkNum?: number;

  /**
   * 一级动火作业数量
   */
  fire1WorkNum?: number;

  /**
   * 受限空间作业数量
   */
  spaceWorkNum?: number;

  /**
   * 检维修作业数量
   */
  inspectionWorkNum?: number;

  /**
   * 是否承包商作业，0非管控，1管控
   */
  contractor?: number;

  /**
   * 是否处于开停车状态，0停车，1开车
   */
  openParking?: number;

  /**
   * 正在开停车装置数
   */
  openParkingNum?: number;

  /**
   * 是否处于试生产期，0否，1是
   */
  trialProduction?: number;

  /**
   * 有无重大隐患，0否，1是
   */
  hasHazards?: number;

  /**
   * 一级危险源数量
   */
  hazardRank1?: number;

  /**
   * 二级危险源数量
   */
  hazardRank2?: number;

  /**
   * 三级危险源数量
   */
  hazardRank3?: number;

  /**
   * 四级危险源数量
   */
  hazardRank4?: number;

  /**
   * 非重大危险源数量
   */
  hazardRank5?: number;

  /**
   * 是否处于开展中，0否，1是
   */
  isLaunch?: number;

  /**
   * 风险级别 0未填报 4低风险 3一般风险 2较大风险 1重大风险
   */
  riskGrade?: number;

  /**
   * 承诺日期
   */
  createDate?: string;

  /**
   * 承诺时间
   */
  promiseTime?: string;

  /**
   * 承诺人
   */
  commitment?: string;

  /**
   * 承诺公告
   */
  promiseNotice?: string;

  /**
   * 承诺状态 0待承诺 1已承诺 2同步省平台成功 3同步失败
   */
  status?: number;

  /**
   * 倒灌作业数量
   */
  backflowNum?: number;

  /**
   * 清灌作业数量
   */
  cleanupNum?: number;

  /**
   * 切水作业数量
   */
  cutWaterNum?: number;

  /**
   * 变更作业数量
   */
  changeNum?: number;

  /**
   * 试生产数量
   */
  trialProductionNum?: number;

  /**
   * 承包商作业数量
   */
  contractorNum?: number;

  /**
   * 值班领导
   */
  leader?: string;

  /**
   * 值班领导电话
   */
  leaderPhone?: string;

  /**
   * 开车装置数
   */
  workNumber?: number;

  /**
   * 停车装置数
   */
  notWorkNumber?: number;

  /**
   * 检维修套数
   */
  overhaulNumber?: number;

}

export interface CompanyPromiseQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 承诺人
   */
  commitment?: string;

  /**
   * 承诺公告
   */
  promiseNotice?: string;

  /**
   * 承诺日期
   */
  createDate?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
