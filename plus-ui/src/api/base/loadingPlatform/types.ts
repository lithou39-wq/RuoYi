export interface LoadingPlatformVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 装卸台名称
   */
  loadingPlatformName: string;

  /**
   * 装卸台编码
   */
  loadingPlatformCode: string;

  /**
   * 所属重大危险源
   */
  dangerId: string | number;

  /**
   * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
   */
  storeType: number;

  /**
   * 投产日期
   */
  startDate: string;

  /**
   * 装卸物质名称
   */
  casName: string;

  /**
   * CAS 号
   */
  casNo: string;

  /**
   * 所在位置
   */
  address: string;

  /**
   * 使用状态0=停用1=在用
   */
  runningStatus: number;

  /**
   * 危险源名称
   */
  hazardName: string;

}

export interface LoadingPlatformForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 装卸台名称
   */
  loadingPlatformName?: string;

  /**
   * 装卸台编码
   */
  loadingPlatformCode?: string;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
   */
  storeType?: number;

  /**
   * 投产日期
   */
  startDate?: string;

  /**
   * 建设日期
   */
  buildDate?: string;

  /**
   * 装卸物质名称
   */
  casName?: string;

  /**
   * CAS 号
   */
  casNo?: string;

  /**
   * 所在位置
   */
  address?: string;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 使用状态0=停用1=在用
   */
  runningStatus?: number;

}

export interface LoadingPlatformQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 装卸台名称
   */
  loadingPlatformName?: string;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
   */
  storeType?: number;

  /**
   * 装卸物质名称
   */
  casName?: string;

  /**
   * CAS 号
   */
  casNo?: string;

  /**
   * 使用状态0=停用1=在用
   */
  runningStatus?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
