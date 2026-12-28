export interface EquipmentVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 设备名称
   */
  name: string;

  /**
   * 设备编码
   */
  code: string;

  /**
   * 在线状态:0=离线1=在线
   */
  onlineStatus: number;

  /**
   * 所属卡口
   */
  checkpointId: string | number;

  /**
   * 设备类型:1=道路摄像头2=卡口摄像头3=违章抓拍
   */
  type: number;

  /**
   * 坐标点
   */
  geo: string;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface EquipmentForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 设备名称
   */
  name?: string;

  /**
   * 设备编码
   */
  code?: string;

  /**
   * 在线状态:0=离线1=在线
   */
  onlineStatus?: number;

  /**
   * 所属卡口
   */
  checkpointId?: string | number;

  /**
   * 设备类型:1=道路摄像头2=卡口摄像头3=违章抓拍
   */
  type?: number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface EquipmentQuery extends PageQuery {

  /**
   * 设备名称
   */
  name?: string;

  /**
   * 设备编码
   */
  code?: string;

  /**
   * 在线状态:0=离线1=在线
   */
  onlineStatus?: number;

  /**
   * 所属卡口
   */
  checkpointId?: string | number;

  /**
   * 设备类型:1=道路摄像头2=卡口摄像头3=违章抓拍
   */
  type?: number;

  /**
   * 创建部门
   */
  createDept?: number;

  /**
   * 创建人
   */
  createBy?: number;

  /**
   * 日期范围参数
   */
  params?: any;
}
