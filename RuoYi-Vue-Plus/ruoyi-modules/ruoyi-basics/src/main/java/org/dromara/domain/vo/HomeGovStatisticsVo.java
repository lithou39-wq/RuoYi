package org.dromara.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 监管方首页统计视图对象
 *
 * @author codebuddy
 * @date 2026-05-19
 */
@Data
public class HomeGovStatisticsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // ========== 1) 风险分析对象统计 ==========

    /**
     * 风险分析对象总数
     */
    private Long riskObjectCount;

    /**
     * 分析单元总数
     */
    private Long riskUnitCount;

    /**
     * 重大风险数量（风险等级=4）
     */
    private Long majorRiskCount;

    /**
     * 较大风险数量（风险等级=3）
     */
    private Long largeRiskCount;

    /**
     * 一般风险数量（风险等级=2）
     */
    private Long generalRiskCount;

    /**
     * 低风险数量（风险等级=1）
     */
    private Long lowRiskCount;

    // ========== 2) 隐患信息统计 ==========

    /**
     * 整改中数量（隐患状态=0）
     */
    private Long dangerRectifyingCount;

    /**
     * 待验收数量（隐患状态=1）
     */
    private Long dangerPendingAcceptCount;

    /**
     * 已验收数量（隐患状态=9）
     */
    private Long dangerAcceptedCount;

    // ========== 3) 特殊作业票统计（8大作业已签发数量，ticketStatus=1） ==========

    /**
     * 动火作业已签发数量
     */
    private Long fireTicketCount;

    /**
     * 受限空间作业已签发数量
     */
    private Long spaceTicketCount;

    /**
     * 盲板抽堵作业已签发数量
     */
    private Long blindTicketCount;

    /**
     * 断路作业已签发数量
     */
    private Long breakerTicketCount;

    /**
     * 临时用电作业已签发数量
     */
    private Long electricTicketCount;

    /**
     * 动土作业已签发数量
     */
    private Long groundTicketCount;

    /**
     * 高处作业已签发数量
     */
    private Long highTicketCount;

    /**
     * 吊装作业已签发数量
     */
    private Long liftTicketCount;

    // ========== 4) 基础信息统计 ==========

    /**
     * 重大危险源数量
     */
    private Long dangerSourceCount;

    /**
     * 重点监管化学品数量（keySupervisionStatus=1）
     */
    private Long keyChemicalCount;

    /**
     * 第三方单位数量
     */
    private Long thirdUnitCount;

    /**
     * 人员基础信息数量
     */
    private Long personCount;

    /**
     * 注册安全工程师数量（isRegisterSecurityPeople=1）
     */
    private Long securityEngineerCount;

    /**
     * 重点监管工艺数量（isKeyCrafts=1）
     */
    private Long keyProcessCount;

    // ========== 5) 应急资源统计 ==========

    /**
     * 应急专家数量
     */
    private Long expertCount;

    /**
     * 救援队伍数量
     */
    private Long rescueTeamCount;

    /**
     * 应急装备数量
     */
    private Long emergencyEquipCount;

    /**
     * 应急预案数量
     */
    private Long planCount;

    /**
     * 应急演练数量
     */
    private Long drillCount;

    /**
     * 应急物资数量
     */
    private Long materialCount;

    // ========== 6) 设施设备统计 ==========

    /**
     * 储罐数量
     */
    private Long tankCount;

    /**
     * 仓库数量
     */
    private Long warehouseCount;

    /**
     * 罐区数量
     */
    private Long tankAreaCount;

    /**
     * 库区数量
     */
    private Long warehouseAreaCount;

    /**
     * 生产装置数量
     */
    private Long productionFacilityCount;

    /**
     * 设备台账数量
     */
    private Long equipmentRecordCount;

    // ========== 7) 点位报警/视频报警（预留） ==========

    /**
     * 传感器在线数量
     */
    private Long pointOnlineCount;

    /**
     * 传感器离线数量
     */
    private Long pointOfflineCount;

    /**
     * 正在报警的传感器数量(去重)
     */
    private Long pointAlarmingDeduplicatedCount;

    /**
     * 视频在线数量
     */
    private Long videoOnlineCount;

    /**
     * 视频离线数量
     */
    private Long videoOfflineCount;

    /**
     * 正在报警的视频数量(去重)
     */
    private Long videoAlarmingDeduplicatedCount;

    // ========== 1) 企业统计（按企业类型） ==========
    private Long companyTypeProduce;
    private Long companyTypeBusiness;
    private Long companyTypeUse;
    private Long companyTypeChemical;
    private Long companyTypeMedicine;
    private Long companyTypeOther;

    // ========== 3) 重大危险源统计 ==========
    private Long dangerLevel1;
    private Long dangerLevel2;
    private Long dangerLevel3;
    private Long dangerLevel4;
    private Long dangerLevel9;

    // ========== 4) 特殊作业票统计当日已签发数量 ==========
    private Long fireTicketToday;
    private Long spaceTicketToday;
    private Long blindTicketToday;
    private Long breakerTicketToday;
    private Long electricTicketToday;
    private Long groundTicketToday;
    private Long highTicketToday;
    private Long liftTicketToday;

    // ========== 5) 租户化学品统计 ==========
    private java.util.List<TenantChemicalStat> tenantChemicalStats;

    @Data
    public static class TenantChemicalStat {
        private String companyName;
        private Long count;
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
