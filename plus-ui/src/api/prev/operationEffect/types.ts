export interface OperationEffectVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 排查任务得分
   */
  scoreA: number;

  /**
   * 隐患治理得分
   */
  scoreB: number;

  /**
   * 否决因子
   */
  alpha: number;

  /**
   * 总分
   */
  scoreE: number;

  /**
   * 评级
   */
  evaluateLevel: string;

  /**
   * 风险分析完结率
   */
  riskAnalysisRate: number;

  /**
   * 排查任务完成率
   */
  taskCompletionRate: number;

  /**
   * 隐患整改率
   */
  dangerRectificationRate: number;

  /**
   * 统计开始时间
   */
  statStartTime: string;

  /**
   * 统计结束时间
   */
  statEndTime: string;
  /**
   * 租户编号
   */
  tenantId: string | number;

  // --- 风险管控清单 ---
  facilityCount?: number;           // 装置/罐区数量
  analysisUnitCount?: number;       // 分析单元数量
  taskCount?: number;               // 排查任务数量
  riskEventCount?: number;          // 风险事件总数
  measureCount?: number;            // 管控措施总数

  // --- 岗位排查模块 ---
  dutyDangerCount?: number;         // 责任人排查发现隐患数
  dutyMajorRate?: number;           // 主要负责人完成率
  dutyTechRate?: number;            // 技术负责人完成率
  dutyOpRate?: number;              // 操作负责人完成率
  safetyPublicityCount?: number;    // 安全包保公示牌数量

  // --- 隐患治理模块 ---
  totalDangerCount?: number;        // 隐患总数
  acceptedDangerCount?: number;     // 已验收数量
  generalDangerCount?: number;      // 一般隐患数量
  majorDangerCount?: number;        // 重大隐患数量
  thisMonthDangerCount?: number;    // 本月新增隐患
  pendingRectificationCount?: number; // 待整改数量
  pendingMajorDangerCount?: number; // 待整改重大隐患
  overdueDangerCount?: number;      // 超期未整改数量
  dutyPersonCompletionRate?: number; // 重大危险源包保责任人排查
  trendList?: any[];                // 隐患治理趋势数据列表
  // --- 图表数据 (JSON字符串或Any) ---
  trendData: any;                   // 趋势图数据

  // --- 诊断分析详情 ---
  scoreC?: number;                  // 岗位巡检得分
  scoreD?: number;                  // 包保责任得分
  analysisA?: string;               // 风险评估分析
  measureA?: string;                // 风险评估建议
  analysisB?: string;               // 隐患治理分析
  measureB?: string;                // 隐患治理建议
  analysisC?: string;               // 岗位巡检分析
  measureC?: string;                // 岗位巡检建议
  analysisD?: string;               // 包保责任分析
  measureD?: string;                // 包保责任建议

  // --- 新增诊断分析字段 ---
  deductionAnalysisA?: string;      // 排查任务扣分分析
  rectificationMeasuresA?: string;  // 排查任务整改措施
  deductionAnalysisB?: string;      // 隐患治理扣分分析
  rectificationMeasuresB?: string;  // 隐患治理整改措施
  vetoReason?: string;              // 否决原因
  majorHazardList?: any[];          // 重大危险源列表
  dutyPersonDetails?: string;       // 包保责任人排查明细(JSON)
}

export interface OperationEffectForm extends BaseEntity {
}

export interface OperationEffectQuery extends PageQuery {
  tenantId?: string | number;

  /**
   * 评级
   */
  evaluateLevel?: string;

  /**
   * 统计开始时间
   */
  statStartTime?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
