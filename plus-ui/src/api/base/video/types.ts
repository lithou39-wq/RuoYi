export interface VideoVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 摄像头名称
   */
  videoName: string | number;

  /**
   * 摄像头编码
   */
  videoCode: string | number;

  /**
   * 所属重大危险源
   */
  dangerId: string | number;

  /**
   * 设备类型1=储罐2=仓库3=生产装置4=设备设施
   */
  poiType: number;

  /**
   * 所属设备ID
   */
  poiId: string | number;

  /**
   * 设备名称
   */
  poiName: string;

  /**
   * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
   */
  videoType: string | number;

  /**
   * 布控区域
   */
  distributionControlArea: string;

  /**
   * 信号类型1=模拟信号（CVBS）2=网络信号（IP）3=SDI 信号（HD-SDI/3G-SDI）4=AHD / CVI / TVI（同轴高清）5=其他
   */
  signalTypes: number;

  /**
   * 是否高清 0:否 1：是
   */
  highDefinition: number;

  /**
   * 是否在线，0:离线 1:在线
   */
  onLine: number;

  /**
   * 部门id
   */
  deptId: string | number;

}

export interface VideoForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 摄像头名称
   */
  videoName?: string | number;

  /**
   * 摄像头编码
   */
  videoCode?: string | number;

  /**
   * 所属重大危险源
   */
  dangerId?: string | number;

  /**
   * 设备类型1=储罐2=仓库3=生产装置4=设备设施
   */
  poiType?: number;

  /**
   * 所属设备ID
   */
  poiId?: string | number;

  /**
   * 设备名称
   */
  poiName?: string;

  /**
   * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
   */
  videoType?: string | number;

  /**
   * 拍摄像素
   */
  picturePixel?: string;

  /**
   * 图像分辨率
   */
  resolutionRatio?: string;

  /**
   * 布控区域
   */
  distributionControlArea?: string;

  /**
   * 生产厂家
   */
  manufacturer?: string;

  /**
   * 主要技术参数
   */
  mainTechnicalParameters?: string;

  /**
   * 视频设备ip地址
   */
  videoIpAddr?: string | number;

  /**
   * 视频播放地址
   */
  serverAddr?: string;

  /**
   * 硬盘刻录机地址
   */
  nvrAddr?: string;

  /**
   * 信号类型1=模拟信号（CVBS）2=网络信号（IP）3=SDI 信号（HD-SDI/3G-SDI）4=AHD / CVI / TVI（同轴高清）5=其他
   */
  signalTypes?: number;

  /**
   * 是否高清 0:否 1：是
   */
  highDefinition?: number;

  /**
   * 通道地址
   */
  channelNo?: string;

  /**
   * 是否在线，0:离线 1:在线
   */
  onLine?: number;

  /**
   * 坐标点
   */
  geo?: string;

  /**
   * 部门id
   */
  deptId?: string | number;

}

export interface VideoQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 摄像头名称
   */
  videoName?: string | number;

  /**
   * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
   */
  videoType?: string | number;

  /**
   * 是否在线，0:离线 1:在线
   */
  onLine?: number;

  /**
   * 部门id
   */
  deptId?: string | number;

  /**
   * 日期范围参数
   */
  params?: any;
}
