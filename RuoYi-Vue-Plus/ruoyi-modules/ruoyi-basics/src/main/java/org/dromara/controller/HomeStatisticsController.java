package org.dromara.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.web.core.BaseController;
import org.dromara.domain.PrevDangerInvestigation;
import org.dromara.domain.PrevRiskObject;
import org.dromara.domain.BaseSds;
import org.dromara.domain.BaseProcess;
import org.dromara.domain.BasePersonRecord;
import org.dromara.domain.BaseCompanyRecord;
import org.dromara.domain.BaseDanger;
import org.dromara.domain.TiktTitkFire;
import org.dromara.domain.TiktTitkSpace;
import org.dromara.domain.TiktTitkBlind;
import org.dromara.domain.TiktTitkBreaker;
import org.dromara.domain.TiktTitkElectric;
import org.dromara.domain.TiktTitkGround;
import org.dromara.domain.TiktTitkHigh;
import org.dromara.domain.TiktTitkLift;
import org.dromara.domain.AlarmSensorAlarmRecord;
import org.dromara.domain.AlarmVideoAlarmRecord;
import org.dromara.domain.BaseSensor;
import org.dromara.domain.BaseVideo;
import org.dromara.domain.vo.HomeEntStatisticsVo;
import org.dromara.domain.vo.HomeGovStatisticsVo;
import org.dromara.mapper.*;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 首页统计
 *
 * @author codebuddy
 * @date 2026-05-19
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/homeStatistics")
public class HomeStatisticsController extends BaseController {

    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final PrevRiskEventMapper prevRiskEventMapper;
    private final PrevRiskEventMeasuresMapper prevRiskEventMeasuresMapper;
    private final PrevRiskTaskMapper prevRiskTaskMapper;
    private final PrevDangerInvestigationMapper prevDangerInvestigationMapper;
    private final BaseDangerMapper baseDangerMapper;
    private final BaseSdsMapper baseSdsMapper;
    private final BaseProcessMapper baseProcessMapper;
    private final BasePersonRecordMapper basePersonRecordMapper;
    private final BaseTankMapper baseTankMapper;
    private final BaseWarehouseMapper baseWarehouseMapper;
    private final BaseTankAreaMapper baseTankAreaMapper;
    private final BaseWarehouseAreaMapper baseWarehouseAreaMapper;
    private final BaseProductionFacilityMapper baseProductionFacilityMapper;
    private final BaseEquipmentRecordMapper baseEquipmentRecordMapper;
    private final ThirdUnitsMapper thirdUnitsMapper;
    private final TiktTitkFireMapper tiktTitkFireMapper;
    private final TiktTitkSpaceMapper tiktTitkSpaceMapper;
    private final TiktTitkBlindMapper tiktTitkBlindMapper;
    private final TiktTitkBreakerMapper tiktTitkBreakerMapper;
    private final TiktTitkElectricMapper tiktTitkElectricMapper;
    private final TiktTitkGroundMapper tiktTitkGroundMapper;
    private final TiktTitkHighMapper tiktTitkHighMapper;
    private final TiktTitkLiftMapper tiktTitkLiftMapper;
    private final EmeEmeExpertMapper emeEmeExpertMapper;
    private final EmeEmeTeamMapper emeEmeTeamMapper;
    private final EmeEmeConsumptionFacilityMapper emeEmeConsumptionFacilityMapper;
    private final EmeEmePlanInfoMapper emeEmePlanInfoMapper;
    private final EmeEmeDrillPlanMapper emeEmeDrillPlanMapper;
    private final EmeEmeMaterialMapper emeEmeMaterialMapper;
    private final BaseCompanyRecordMapper baseCompanyRecordMapper;
    private final AlarmSensorAlarmRecordMapper alarmSensorAlarmRecordMapper;
    private final AlarmVideoAlarmRecordMapper alarmVideoAlarmRecordMapper;
    private final BaseSensorMapper baseSensorMapper;
    private final BaseVideoMapper baseVideoMapper;

    /**
     * 企业端首页统计
     */
    @GetMapping("/ent")
    public R<HomeEntStatisticsVo> entStatistics() {
        HomeEntStatisticsVo vo = new HomeEntStatisticsVo();

        // 1) 风险分析对象统计
        vo.setRiskObjectCount(prevRiskObjectMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setRiskUnitCount(prevRiskUnitMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setRiskEventCount(prevRiskEventMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setRiskMeasureCount(prevRiskEventMeasuresMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setRiskTaskCount(prevRiskTaskMapper.selectCount(Wrappers.emptyWrapper()));
        // 风险等级: 1=低风险,2=一般风险,3=较大风险,4=重大风险
        vo.setMajorRiskCount(prevRiskObjectMapper.selectCount(
            Wrappers.<PrevRiskObject>lambdaQuery().eq(PrevRiskObject::getRiskLevel, 4)));
        vo.setLargeRiskCount(prevRiskObjectMapper.selectCount(
            Wrappers.<PrevRiskObject>lambdaQuery().eq(PrevRiskObject::getRiskLevel, 3)));
        vo.setGeneralRiskCount(prevRiskObjectMapper.selectCount(
            Wrappers.<PrevRiskObject>lambdaQuery().eq(PrevRiskObject::getRiskLevel, 2)));
        vo.setLowRiskCount(prevRiskObjectMapper.selectCount(
            Wrappers.<PrevRiskObject>lambdaQuery().eq(PrevRiskObject::getRiskLevel, 1)));

        // 2) 隐患信息统计
        // 隐患状态: 0=整改中, 1=待验收, 9=已验收
        vo.setDangerRectifyingCount(prevDangerInvestigationMapper.selectCount(
            Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getDangerState, 0)));
        vo.setDangerPendingAcceptCount(prevDangerInvestigationMapper.selectCount(
            Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getDangerState, 1)));
        vo.setDangerAcceptedCount(prevDangerInvestigationMapper.selectCount(
            Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getDangerState, 9)));

        // 3) 特殊作业票统计（8大作业已签发数量, ticketStatus=1）
        vo.setFireTicketCount(tiktTitkFireMapper.selectCount(
            Wrappers.<TiktTitkFire>lambdaQuery().eq(TiktTitkFire::getTicketStatus, 1)));
        vo.setSpaceTicketCount(tiktTitkSpaceMapper.selectCount(
            Wrappers.<TiktTitkSpace>lambdaQuery().eq(TiktTitkSpace::getTicketStatus, 1)));
        vo.setBlindTicketCount(tiktTitkBlindMapper.selectCount(
            Wrappers.<TiktTitkBlind>lambdaQuery().eq(TiktTitkBlind::getTicketStatus, 1)));
        vo.setBreakerTicketCount(tiktTitkBreakerMapper.selectCount(
            Wrappers.<TiktTitkBreaker>lambdaQuery().eq(TiktTitkBreaker::getTicketStatus, 1)));
        vo.setElectricTicketCount(tiktTitkElectricMapper.selectCount(
            Wrappers.<TiktTitkElectric>lambdaQuery().eq(TiktTitkElectric::getTicketStatus, 1)));
        vo.setGroundTicketCount(tiktTitkGroundMapper.selectCount(
            Wrappers.<TiktTitkGround>lambdaQuery().eq(TiktTitkGround::getTicketStatus, 1)));
        vo.setHighTicketCount(tiktTitkHighMapper.selectCount(
            Wrappers.<TiktTitkHigh>lambdaQuery().eq(TiktTitkHigh::getTicketStatus, 1)));
        vo.setLiftTicketCount(tiktTitkLiftMapper.selectCount(
            Wrappers.<TiktTitkLift>lambdaQuery().eq(TiktTitkLift::getTicketStatus, 1)));

        // 4) 基础信息统计
        vo.setDangerSourceCount(baseDangerMapper.selectCount(Wrappers.emptyWrapper()));
        // 重点监管化学品: keySupervisionStatus=1
        vo.setKeyChemicalCount(baseSdsMapper.selectCount(
            Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getKeySupervisionStatus, 1)));
        vo.setThirdUnitCount(thirdUnitsMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setPersonCount(basePersonRecordMapper.selectCount(Wrappers.emptyWrapper()));
        // 注册安全工程师: isRegisterSecurityPeople=1
        vo.setSecurityEngineerCount(basePersonRecordMapper.selectCount(
            Wrappers.<BasePersonRecord>lambdaQuery().eq(BasePersonRecord::getIsRegisterSecurityPeople, 1)));
        // 重点监管工艺: isKeyCrafts=1
        vo.setKeyProcessCount(baseProcessMapper.selectCount(
            Wrappers.<BaseProcess>lambdaQuery().eq(BaseProcess::getIsKeyCrafts, 1)));

        // 5) 应急资源统计
        vo.setExpertCount(emeEmeExpertMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setRescueTeamCount(emeEmeTeamMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setEmergencyEquipCount(emeEmeConsumptionFacilityMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setPlanCount(emeEmePlanInfoMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setDrillCount(emeEmeDrillPlanMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setMaterialCount(emeEmeMaterialMapper.selectCount(Wrappers.emptyWrapper()));

        // 6) 设施设备统计
        vo.setTankCount(baseTankMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setWarehouseCount(baseWarehouseMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setTankAreaCount(baseTankAreaMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setWarehouseAreaCount(baseWarehouseAreaMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setProductionFacilityCount(baseProductionFacilityMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setEquipmentRecordCount(baseEquipmentRecordMapper.selectCount(Wrappers.emptyWrapper()));

        // 7) 点位报警/视频报警
        vo.setPointOnlineCount(baseSensorMapper.selectCount(
            Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getRunningStatus, 1)));
        vo.setPointOfflineCount(baseSensorMapper.selectCount(
            Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getRunningStatus, 0)));
        vo.setPointAlarmingDeduplicatedCount(alarmSensorAlarmRecordMapper.selectList(
            Wrappers.<AlarmSensorAlarmRecord>lambdaQuery()
                .select(AlarmSensorAlarmRecord::getIndicatorId)
                .eq(AlarmSensorAlarmRecord::getAlarmState, 0)
        ).stream().map(AlarmSensorAlarmRecord::getIndicatorId).filter(java.util.Objects::nonNull).distinct().count());

        vo.setVideoOnlineCount(baseVideoMapper.selectCount(
            Wrappers.<BaseVideo>lambdaQuery().eq(BaseVideo::getOnLine, 1)));
        vo.setVideoOfflineCount(baseVideoMapper.selectCount(
            Wrappers.<BaseVideo>lambdaQuery().eq(BaseVideo::getOnLine, 0)));
        vo.setVideoAlarmingDeduplicatedCount(alarmVideoAlarmRecordMapper.selectList(
            Wrappers.<AlarmVideoAlarmRecord>lambdaQuery()
                .select(AlarmVideoAlarmRecord::getVideoId)
                .eq(AlarmVideoAlarmRecord::getAlarmStatus, 0)
        ).stream().map(AlarmVideoAlarmRecord::getVideoId).filter(java.util.Objects::nonNull).distinct().count());

        return R.ok(vo);
    }

    /**
     * 监管方首页统计
     */
    @GetMapping("/gov")
    public R<HomeGovStatisticsVo> govStatistics() {
        HomeGovStatisticsVo vo = new HomeGovStatisticsVo();

        // 1) 企业统计（按企业类型 companyType）
        // companyType: 1=生产,2=经营,3=使用,4=化工,5=医药,6=其他
        vo.setCompanyTypeProduce(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 1)));
        vo.setCompanyTypeBusiness(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 2)));
        vo.setCompanyTypeUse(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 3)));
        vo.setCompanyTypeChemical(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 4)));
        vo.setCompanyTypeMedicine(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 5)));
        vo.setCompanyTypeOther(baseCompanyRecordMapper.selectCount(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getCompanyType, 6)));

        // 2) 设备统计（同企业端）
        vo.setTankCount(baseTankMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setWarehouseCount(baseWarehouseMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setTankAreaCount(baseTankAreaMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setWarehouseAreaCount(baseWarehouseAreaMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setProductionFacilityCount(baseProductionFacilityMapper.selectCount(Wrappers.emptyWrapper()));
        vo.setEquipmentRecordCount(baseEquipmentRecordMapper.selectCount(Wrappers.emptyWrapper()));

        // 3) 重大危险源统计（按级别 levelCode）
        // levelCode: 1=一级,2=二级,3=三级,4=四级,9=非重大危险源
        vo.setDangerLevel1(baseDangerMapper.selectCount(
            Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getLevelCode, 1)));
        vo.setDangerLevel2(baseDangerMapper.selectCount(
            Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getLevelCode, 2)));
        vo.setDangerLevel3(baseDangerMapper.selectCount(
            Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getLevelCode, 3)));
        vo.setDangerLevel4(baseDangerMapper.selectCount(
            Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getLevelCode, 4)));
        vo.setDangerLevel9(baseDangerMapper.selectCount(
            Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getLevelCode, 9)));

        // 4) 特殊作业票统计（当日已签发数量, ticketStatus=1 AND issueTime=当天）
        Date todayStart = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date todayEnd = Date.from(LocalDate.now().atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        vo.setFireTicketToday(tiktTitkFireMapper.selectCount(
            Wrappers.<TiktTitkFire>lambdaQuery()
                .ge(TiktTitkFire::getStartTime, todayStart).le(TiktTitkFire::getStartTime, todayEnd)));
        vo.setSpaceTicketToday(tiktTitkSpaceMapper.selectCount(
            Wrappers.<TiktTitkSpace>lambdaQuery()
                .ge(TiktTitkSpace::getStartTime, todayStart).le(TiktTitkSpace::getStartTime, todayEnd)));
        vo.setBlindTicketToday(tiktTitkBlindMapper.selectCount(
            Wrappers.<TiktTitkBlind>lambdaQuery()
                .ge(TiktTitkBlind::getStartTime, todayStart).le(TiktTitkBlind::getStartTime, todayEnd)));
        vo.setBreakerTicketToday(tiktTitkBreakerMapper.selectCount(
            Wrappers.<TiktTitkBreaker>lambdaQuery()
                .ge(TiktTitkBreaker::getStartTime, todayStart).le(TiktTitkBreaker::getStartTime, todayEnd)));
        vo.setElectricTicketToday(tiktTitkElectricMapper.selectCount(
            Wrappers.<TiktTitkElectric>lambdaQuery()
                .ge(TiktTitkElectric::getStartTime, todayStart).le(TiktTitkElectric::getStartTime, todayEnd)));
        vo.setGroundTicketToday(tiktTitkGroundMapper.selectCount(
            Wrappers.<TiktTitkGround>lambdaQuery()
                .ge(TiktTitkGround::getStartTime, todayStart).le(TiktTitkGround::getStartTime, todayEnd)));
        vo.setHighTicketToday(tiktTitkHighMapper.selectCount(
            Wrappers.<TiktTitkHigh>lambdaQuery()
                .ge(TiktTitkHigh::getStartTime, todayStart).le(TiktTitkHigh::getStartTime, todayEnd)));
        vo.setLiftTicketToday(tiktTitkLiftMapper.selectCount(
            Wrappers.<TiktTitkLift>lambdaQuery()
                .ge(TiktTitkLift::getStartTime, todayStart).le(TiktTitkLift::getStartTime, todayEnd)));

        // 5) 按租户统计化学品数量（企业名称 + 数量）
        List<Map<String, Object>> tenantCountMaps = baseSdsMapper.selectMaps(
            Wrappers.<BaseSds>query()
                .select("tenant_id, count(1) as cnt")
                .ne("tenant_id", "000000")
                .groupBy("tenant_id")
                .orderByDesc("cnt"));
        Map<String, String> tenantCompanyMap = baseCompanyRecordMapper.selectList(
                Wrappers.<BaseCompanyRecord>lambdaQuery()
                    .select(BaseCompanyRecord::getTenantId, BaseCompanyRecord::getCompanyName))
            .stream()
            .collect(Collectors.toMap(
                BaseCompanyRecord::getTenantId, BaseCompanyRecord::getCompanyName,
                (v1, v2) -> v1));
        List<HomeGovStatisticsVo.TenantChemicalStat> statsList = new ArrayList<>();
        for (Map<String, Object> row : tenantCountMaps) {
            String tenantId = (String) row.get("tenant_id");
            Long cnt = ((Number) row.get("cnt")).longValue();
            HomeGovStatisticsVo.TenantChemicalStat stat = new HomeGovStatisticsVo.TenantChemicalStat();
            stat.setCompanyName(tenantCompanyMap.getOrDefault(tenantId, tenantId));
            stat.setCount(cnt);
            statsList.add(stat);
        }
        vo.setTenantChemicalStats(statsList);

        // 6) 点位报警/视频报警
        vo.setPointOnlineCount(baseSensorMapper.selectCount(
            Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getRunningStatus, 1)));
        vo.setPointOfflineCount(baseSensorMapper.selectCount(
            Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getRunningStatus, 0)));
        vo.setPointAlarmingDeduplicatedCount(alarmSensorAlarmRecordMapper.selectList(
            Wrappers.<AlarmSensorAlarmRecord>lambdaQuery()
                .select(AlarmSensorAlarmRecord::getIndicatorId)
                .eq(AlarmSensorAlarmRecord::getAlarmState, 0)
        ).stream().map(AlarmSensorAlarmRecord::getIndicatorId).filter(java.util.Objects::nonNull).distinct().count());

        vo.setVideoOnlineCount(baseVideoMapper.selectCount(
            Wrappers.<BaseVideo>lambdaQuery().eq(BaseVideo::getOnLine, 1)));
        vo.setVideoOfflineCount(baseVideoMapper.selectCount(
            Wrappers.<BaseVideo>lambdaQuery().eq(BaseVideo::getOnLine, 0)));
        vo.setVideoAlarmingDeduplicatedCount(alarmVideoAlarmRecordMapper.selectList(
            Wrappers.<AlarmVideoAlarmRecord>lambdaQuery()
                .select(AlarmVideoAlarmRecord::getVideoId)
                .eq(AlarmVideoAlarmRecord::getAlarmStatus, 0)
        ).stream().map(AlarmVideoAlarmRecord::getVideoId).filter(java.util.Objects::nonNull).distinct().count());

        return R.ok(vo);
    }

}
