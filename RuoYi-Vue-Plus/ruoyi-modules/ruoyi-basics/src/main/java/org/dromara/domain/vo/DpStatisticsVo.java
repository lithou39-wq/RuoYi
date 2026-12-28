package org.dromara.domain.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

/**
 * 大屏统计相关VO对象合集
 */
public class DpStatisticsVo {

    /**
     * 通用的 名称-值-字典值 实体
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NameValueVo {
        /** 名称 */
        private String name;
        /** 数量值 */
        private Long value;
        /** 字典值 */
        private String dictValue;
    }

    /**
     * 资质过期统计实体
     */
    @Data
    public static class QualExpireVo {
        /** 已过期资质数 */
        private Long expired;
        /** 一周内到期资质数 */
        private Long week;
        /** 一个月内到期资质数 */
        private Long month;
    }

    /**
     * 双重预防信息统计实体
     */
    @Data
    public static class DualPreventionVo {
        /** 分析对象数量 */
        private Long analysisObjectCount;
        /** 分析单元数量 */
        private Long analysisUnitCount;
        /** 分析事件数量 */
        private Long analysisEventCount;
        /** 管控措施数量 */
        private Long controlMeasureCount;
        
        /** 分析对象按等级统计列表 */
        private List<NameValueVo> analysisObjectLevels;
        
        /** 隐患总数量 */
        private Long totalTrouble;
        /** 已验收隐患数 */
        private Long acceptedTrouble;
        /** 整改中隐患数 */
        private Long rectifyingTrouble;
        /** 超期未整改隐患数 */
        private Long overdueTrouble;
        
        /** 隐患整改率 (0.0 ~ 1.0) */
        private Double rectificationRate;
        /** 隐患超期率 (0.0 ~ 1.0) */
        private Double overdueRate;
    }

    /**
     * 作业票统计实体
     */
    @Data
    public static class WorkTicketVo {
        /** 总作业票数 */
        private Long total;
        /** 今日作业票数 */
        private Long today;
        /** 超期作业票数 */
        private Long overdue;
        
        /** 动火作业票数量 */
        private Long fire;
        /** 受限空间作业票数量 */
        private Long space;
        /** 盲板抽堵作业票数量 */
        private Long blindDisk;
        /** 断路作业票数量 */
        private Long breaker;
        /** 临时用电作业票数量 */
        private Long temporaryPower;
        /** 动土作业票数量 */
        private Long ground;
        /** 高处作业票数量 */
        private Long elevation;
        /** 吊装作业票数量 */
        private Long hoisting;
    }

    /**
     * 在线监控统计实体
     */
    @Data
    public static class OnlineMonitorVo {
        /** 视频监控总数 */
        private Long totalVideo;
        /** 在线视频监控数 */
        private Long onlineVideo;
        /** 视频在线率 (0.0 ~ 1.0) */
        private Double videoOnlineRate;
        
        /** 传感器总数 */
        private Long totalSensor;
        /** 在线传感器数 */
        private Long onlineSensor;
        /** 传感器在线率 (0.0 ~ 1.0) */
        private Double sensorOnlineRate;
        
        /** 视频报警数量 */
        private Long videoAlarm;
        /** 传感器报警数量 */
        private Long sensorAlarm;
    }

    /**
     * 重点监管化学品统计实体
     */
    @Data
    public static class KeyChemicalsVo {
        /** 危险化学品总数量 */
        private Long totalHazardous;
        /** 重点监管化学品数量 */
        private Long keyRegulated;
        /** 涉及企业数量 */
        private Long involvedEnterprises;
        /** 剧毒化学品数量 */
        private Long highlyToxic;
        /** 易制毒化学品数量 */
        private Long precursor;
        /** 易制爆化学品数量 */
        private Long explosive;
    }

    /**
     * 重点监管工艺统计实体
     */
    @Data
    public static class KeyProcessVo {
        /** 工艺类型名称 */
        private String name;
        /** 工艺类型字典值 */
        private String dictValue;
        /** 涉及该工艺的企业数量 */
        private Long enterpriseCount;
        /** 涉及该工艺的装置数量 */
        private Long equipmentCount;
    }

    /**
     * 装置大检修统计实体
     */
    @Data
    public static class EquipmentOverhaulVo {
        /** 装置开停车总数量 */
        private Long startupShutdownTotal;
        /** 装置大检修总数量 */
        private Long majorOverhaulTotal;
        /** 长期停产企业数量 */
        private Long longTermShutdownEnterprises;
        /** 今日停车企业数量 */
        private Long todayShutdownEnterprises;
    }
    /**
     * 安全许可统计实体
     */
    @Data
    public static class SafetyPermitVo {
        /** 许可证总数 */
        private Long total;
        /** 许可证分类统计列表 */
        private List<NameValueVo> items;
    }

    /**
     * 承诺统计实体
     */
    @Data
    public static class PromiseStatVo {
        /** 公司总数量 */
        private Long totalCompany;
        /** 已承诺数量 */
        private Long promisedCount;
        /** 未承诺数量 */
        private Long unpromisedCount;
    }

    /**
     * 园区人员统计实体
     */
    @Data
    public static class ParkPersonnelVo {
        private Long regulatoryPerson; // 监管人员
        private Long enterprisePerson; // 企业人员
        private Long specialOperationPerson; // 特殊作业人员
        private Long thirdPartyPerson; // 第三方人员
        private Long thirdPartyUnit; // 第三方单位
        private Long thirdPartyProject; // 第三方项目
    }

    /**
     * 设备统计实体
     */
    @Data
    public static class EquipmentStatVo {
        private Long tankArea; // 罐区
        private Long tank; // 储罐
        private Long warehouseArea; // 库区
        private Long warehouse; // 仓库
        private Long loadingPlatform; // 装卸台
        private Long productionFacility; // 生产装置
        private Long equipmentRecord; // 设备台账
    }

    /**
     * 重大危险源下探统计实体
     */
    @Data
    public static class MajorHazardDrillDownVo {
        /** 租户ID */
        private String tenantId;
        /** 企业名称 */
        @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
        private String companyName;
        /** 危险源数量 */
        private Long hazardCount;
        /** 一级危险源数量 */
        private Long level1;
        /** 二级危险源数量 */
        private Long level2;
        /** 三级危险源数量 */
        private Long level3;
        /** 四级危险源数量 */
        private Long level4;
        /** 涉及报警数量 */
        private Long involvedAlarm;
    }

    /**
     * 三类人任务完成率统计实体
     */
    @Data
    public static class ThreePersonTaskVo {
        /** 总体应执行数量 */
        private Long expectedCount;
        /** 总体已执行数量 */
        private Long actualCount;
        /** 总体完成率 (0.0 ~ 1.0) */
        private Double completionRate;

        /** 主要负责人任务完成率 (0.0 ~ 1.0) */
        private Double mainPersonRate;
        /** 技术负责人任务完成率 (0.0 ~ 1.0) */
        private Double techPersonRate;
        /** 操作负责人任务完成率 (0.0 ~ 1.0) */
        private Double opPersonRate;
    }

    /**
     * 19. 企业综合看板 实体
     */
    @Data
    public static class ComprehensiveDashboardVo {
        // 1. 企业相关字段
        /** 所属行业门类 */
        private String industryCaegory;
        /** 所属行业大类 */
        private String industryClass;
        /** 企业风险等级 */
        private Long riskLevel;
        /** 企业法人 */
        private String legalPersonName;
        /** 企业法人电话 */
        private String legalPersonTel;
        /** 企业负责人 */
        private String leaderPersonName;
        /** 企业负责人电话 */
        private String leaderPersonTel;
        /** 企业面积 */
        private java.math.BigDecimal factoryArea;

        // 2. 六个设备信息的数量
        /** 罐区数量 */
        private Long tankAreaCount = 0L;
        /** 储罐数量 */
        private Long tankCount = 0L;
        /** 库区数量 */
        private Long warehouseAreaCount = 0L;
        /** 仓库数量 */
        private Long warehouseCount = 0L;
        /** 生产装置数量 */
        private Long productionFacilityCount = 0L;
        /** 设备数量 */
        private Long equipmentCount = 0L;

        // 3. 人员单位数量
        /** 企业人员数量 */
        private Long enterprisePersonCount = 0L;
        /** 第三方单位数量 */
        private Long thirdPartyUnitCount = 0L;
        /** 第三方人员数量 */
        private Long thirdPartyPersonCount = 0L;

        // 4. 传感器统计
        /** 有毒有害气体传感器数量 */
        private Long toxicGasSensorCount = 0L;
        /** 可燃气体传感器数量 */
        private Long combustibleGasSensorCount = 0L;
        /** 温度传感器数量 */
        private Long temperatureSensorCount = 0L;
        /** 压力传感器数量 */
        private Long pressureSensorCount = 0L;
        /** 液位传感器数量 */
        private Long liquidLevelSensorCount = 0L;
        /** 正在报警的传感器数量 */
        private Long alarmingSensorCount = 0L;
        /** 全部报警数量 */
        private Long totalSensorAlarmCount = 0L;

        // 5. 隐患信息统计
        /** 重大隐患 待整改数量 */
        private Long majorDangerPendingCount = 0L;
        /** 重大隐患 已整改数量 */
        private Long majorDangerRectifiedCount = 0L;
        /** 一般隐患 待整改数量 */
        private Long generalDangerPendingCount = 0L;
        /** 一般隐患 已整改数量 */
        private Long generalDangerRectifiedCount = 0L;

        // 6. 双重预防运行效果
        /** 最新双重预防运行效果 */
        private org.dromara.domain.PrevOperationEffect latestOperationEffect; 

        // 7. 8大作业各类的总数量
        /** 动火作业数量 */
        private Long fireWorkCount = 0L;
        /** 受限空间作业数量 */
        private Long spaceWorkCount = 0L;
        /** 盲板抽堵作业数量 */
        private Long blindWorkCount = 0L;
        /** 断路作业数量 */
        private Long breakerWorkCount = 0L;
        /** 临时用电作业数量 */
        private Long electricWorkCount = 0L;
        /** 动土作业数量 */
        private Long groundWorkCount = 0L;
        /** 高处作业数量 */
        private Long highWorkCount = 0L;
        /** 吊装作业数量 */
        private Long liftWorkCount = 0L;
        /** 8大作业总数量 */
        private Long totalWorkTicketCount = 0L;

        // 8. 重大危险源
        /** 1级重大危险源数量 */
        private Long hazardLevel1Count = 0L;
        /** 2级重大危险源数量 */
        private Long hazardLevel2Count = 0L;
        /** 3级重大危险源数量 */
        private Long hazardLevel3Count = 0L;
        /** 4级重大危险源数量 */
        private Long hazardLevel4Count = 0L;
        /** 重大危险源总数量 */
        private Long totalHazardCount = 0L;

        // 9. 重点监管化学品
        /** 重点监管化学品列表 (无分页) */
        private List<org.dromara.domain.BaseSds> keyChemicals = new java.util.ArrayList<>();

        // 10. 重点监管工艺
        /** 重点监管工艺列表 (无分页) */
        private List<org.dromara.domain.BaseProcess> keyProcesses = new java.util.ArrayList<>();

        // 11. 视频报警
        /** 视频报警列表 */
        private List<org.dromara.domain.AlarmVideoAlarmRecord> videoAlarms = new java.util.ArrayList<>();
        /** 正在报警的视频数量 */
        private Long currentVideoAlarmCount = 0L;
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
