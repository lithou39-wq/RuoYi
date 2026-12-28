package org.dromara.domain.vo;

import lombok.Data;
import java.util.List;

/**
 * 实时获取的前端大屏运作情况数据
 */
@Data
public class DashboardOperationVo {

    // ===== 风险管控清单 =====
    private Long facilityCount; // 生产装置/罐区数
    private Long analysisUnitCount; // 分析单元数
    private Long taskCount; // 排查任务数
    private Long riskEventCount; // 风险事件数
    private Long measureCount; // 管控措施数

    // ===== 重大危险源包保责任人排查情况 =====
    private Long dutyDangerCount; // 隐患总数 (包含主要/技术/操作负责人登记部分)

    // ===== 隐患治理 =====
    private Double dangerRectificationRate; // 隐患整改率 (%)
    private Long totalDangerCount; // 隐患总数
    private Long acceptedDangerCount; // 已验收数
    private Long generalDangerCount; // 一般隐患数
    private Long majorDangerCount; // 重大隐患数
    private Long thisMonthDangerCount; // 本月新增隐患数
    private Long pendingRectificationCount; // 待整改数
    private Long pendingMajorDangerCount; // 待整改重大隐患数
    private Long overdueDangerCount; // 超期未整改数

    // ===== 隐患治理趋势 =====
    private List<DangerTrendVo> trendList;

    // ===== 重大危险源列表 =====
    private List<BaseDangerVo> majorHazardList;

    @Data
    public static class DangerTrendVo {
        private String month; // 格式 "YYYY-MM"
        private Long newCount; // 新增数
        private Long acceptedCount; // 已验收数
    }

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
