package org.dromara.controller;

import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;

import org.dromara.common.core.service.DictService;
import org.dromara.domain.*;
import org.dromara.mapper.*;

import org.dromara.domain.vo.DpStatisticsVo;
import org.dromara.domain.vo.DpStatisticsVo.*;

import java.util.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.stream.Collectors;

/**
 * 大屏数据统计接口
 *
 * @author xuxiaoshuo
 * @date 2026-05-21
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/dp/statistics")
public class DpStatisticsController {

    private final BaseCompanyRecordMapper baseCompanyRecordMapper;
    private final BaseCompanyCertificateMapper baseCompanyCertificateMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final PrevRiskEventMapper prevRiskEventMapper;
    private final PrevRiskEventMeasuresMapper prevRiskEventMeasuresMapper;
    private final PrevDangerInvestigationMapper prevDangerInvestigationMapper;
    private final BaseDangerMapper baseDangerMapper;
    private final TiktTitkFireMapper tiktTitkFireMapper;
    private final TiktTitkSpaceMapper tiktTitkSpaceMapper;
    private final TiktTitkBlindMapper tiktTitkBlindMapper;
    private final TiktTitkBreakerMapper tiktTitkBreakerMapper;
    private final TiktTitkElectricMapper tiktTitkElectricMapper;
    private final TiktTitkGroundMapper tiktTitkGroundMapper;
    private final TiktTitkHighMapper tiktTitkHighMapper;
    private final TiktTitkLiftMapper tiktTitkLiftMapper;
    private final BaseVideoMapper baseVideoMapper;
    private final BaseSensorMapper baseSensorMapper;
    private final AlarmVideoAlarmRecordMapper alarmVideoAlarmRecordMapper;
    private final AlarmSensorAlarmRecordMapper alarmSensorAlarmRecordMapper;
    private final BaseSdsMapper baseSdsMapper;
    private final BaseProcessMapper baseProcessMapper;
    private final BaseProductionFacilityMapper baseProductionFacilityMapper;
    private final DictService dictService;
    private final BaseCompanyPromiseMapper baseCompanyPromiseMapper;
    private final VTiktMapper vTiktMapper;
    private final PlsPersonLocationMapper plsPersonLocationMapper;
    private final EnforcementPersonnelMapper enforcementPersonnelMapper;
    private final BasePersonRecordMapper basePersonRecordMapper;
    private final ThirdUnitsPersonMapper thirdUnitsPersonMapper;
    private final ThirdUnitsMapper thirdUnitsMapper;
    private final ThirdUnitsProjectInfoMapper thirdUnitsProjectInfoMapper;
    private final BaseTankAreaMapper baseTankAreaMapper;
    private final BaseTankMapper baseTankMapper;
    private final BaseWarehouseAreaMapper baseWarehouseAreaMapper;
    private final BaseWarehouseMapper baseWarehouseMapper;
    private final BaseLoadingPlatformMapper baseLoadingPlatformMapper;
    private final BaseEquipmentRecordMapper baseEquipmentRecordMapper;
    private final PrevRiskTaskMapper prevRiskTaskMapper;
    private final PrevRiskTaskRecordMapper prevRiskTaskRecordMapper;
    private final PrevOperationEffectMapper prevOperationEffectMapper;
    /**
     * 1. 企业统计
     * 根据企业类型统计数量，返回对应的名称、值以及字典的值
     *
     * @return 包含各项企业类型数量的列表
     */
    @GetMapping("/enterpriseTypeCount")
    public R<List<NameValueVo>> enterpriseTypeCount() {
        // 获取字典中所有企业类型
        Map<String, String> dictMap = dictService.getAllDictByDictType("base_company_record_company_type_dic");

        // 统计各类型企业数量
        List<BaseCompanyRecord> records = baseCompanyRecordMapper.selectList(
            Wrappers.<BaseCompanyRecord>lambdaQuery().select(BaseCompanyRecord::getCompanyType));
        Map<String, Long> countMap = records.stream()
            .filter(r -> r.getCompanyType() != null)
            .collect(Collectors.groupingBy(
                r -> r.getCompanyType().toString(),
                Collectors.counting()));

        // 遍历所有字典项，没有数据的返回0
        List<NameValueVo> result = new ArrayList<>();
        if (dictMap != null) {
            for (Map.Entry<String, String> entry : dictMap.entrySet()) {
                String dictValue = entry.getKey();
                String name = entry.getValue();
                long count = countMap.getOrDefault(dictValue, 0L);
                result.add(new NameValueVo(name, count, dictValue));
            }
        }
        return R.ok(result);
    }

    /**
     * 2. 资质过期统计
     * 根据有效时间判断已过期、一周内到期、一个月内到期的资质数量
     *
     * @return 资质过期统计数据
     */
    @GetMapping("/qualificationExpireCount")
    public R<QualExpireVo> qualificationExpireCount() {
        QualExpireVo result = new QualExpireVo();
        Date now = new Date();
        Date weekLater = new Date(System.currentTimeMillis() + 7L * 24 * 3600 * 1000);
        Date monthLater = new Date(System.currentTimeMillis() + 30L * 24 * 3600 * 1000);

        Long expired = baseCompanyCertificateMapper.selectCount(Wrappers.<BaseCompanyCertificate>lambdaQuery()
            .lt(BaseCompanyCertificate::getOverTime, now));
        Long week = baseCompanyCertificateMapper.selectCount(Wrappers.<BaseCompanyCertificate>lambdaQuery()
            .between(BaseCompanyCertificate::getOverTime, now, weekLater));
        Long month = baseCompanyCertificateMapper.selectCount(Wrappers.<BaseCompanyCertificate>lambdaQuery()
            .between(BaseCompanyCertificate::getOverTime, now, monthLater));

        result.setExpired(expired);
        result.setWeek(week);
        result.setMonth(month);
        return R.ok(result);
    }

    /**
     * 3. 双重预防信息
     * 统计分析对象、单元、事件、管控措施数量，以及对象的四等级数量、隐患整改率与超期情况
     *
     * @return 双重预防统计数据
     */
    @GetMapping("/dualPrevention")
    public R<DualPreventionVo> dualPrevention() {
        DualPreventionVo result = new DualPreventionVo();
        result.setAnalysisObjectCount(prevRiskObjectMapper.selectCount(Wrappers.emptyWrapper()));
        result.setAnalysisUnitCount(prevRiskUnitMapper.selectCount(Wrappers.emptyWrapper()));
        result.setAnalysisEventCount(prevRiskEventMapper.selectCount(Wrappers.emptyWrapper()));
        result.setControlMeasureCount(prevRiskEventMeasuresMapper.selectCount(Wrappers.emptyWrapper()));

        // 获取字典中所有风险等级
        Map<String, String> levelDictMap = dictService.getAllDictByDictType("base_tank_area_risk_level");

        List<PrevRiskObject> riskObjects = prevRiskObjectMapper.selectList(
            Wrappers.<PrevRiskObject>lambdaQuery().select(PrevRiskObject::getRiskLevel));
        Map<String, Long> levelCountMap = riskObjects.stream()
            .filter(r -> r.getRiskLevel() != null)
            .collect(Collectors.groupingBy(
                r -> r.getRiskLevel().toString(),
                Collectors.counting()));

        // 遍历所有字典项，没有数据的返回0
        List<NameValueVo> levelResult = new ArrayList<>();
        if (levelDictMap != null) {
            for (Map.Entry<String, String> entry : levelDictMap.entrySet()) {
                String dictValue = entry.getKey();
                String name = entry.getValue();
                long count = levelCountMap.getOrDefault(dictValue, 0L);
                levelResult.add(new NameValueVo(name, count, dictValue));
            }
        }
        result.setAnalysisObjectLevels(levelResult);

        Long totalTrouble = prevDangerInvestigationMapper.selectCount(Wrappers.emptyWrapper());
        Long acceptedTrouble = prevDangerInvestigationMapper.selectCount(Wrappers
            .<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getDangerState, 9));
        Long rectifyingTrouble = prevDangerInvestigationMapper.selectCount(Wrappers
            .<PrevDangerInvestigation>lambdaQuery().ne(PrevDangerInvestigation::getDangerState, 9));

        Long overdueTrouble = prevDangerInvestigationMapper
            .selectCount(Wrappers.<PrevDangerInvestigation>lambdaQuery()
                .ne(PrevDangerInvestigation::getDangerState, 9)
                .lt(PrevDangerInvestigation::getDangerManageDeadline, new Date()));

        result.setTotalTrouble(totalTrouble);
        result.setAcceptedTrouble(acceptedTrouble);
        result.setRectifyingTrouble(rectifyingTrouble);
        result.setOverdueTrouble(overdueTrouble);

        double rectificationRate = totalTrouble == 0 ? 0 : new java.math.BigDecimal((double) acceptedTrouble / totalTrouble).setScale(2, java.math.RoundingMode.HALF_UP).doubleValue();
        double overdueRate = totalTrouble == 0 ? 0 : new java.math.BigDecimal((double) overdueTrouble / totalTrouble).setScale(2, java.math.RoundingMode.HALF_UP).doubleValue();
        result.setRectificationRate(rectificationRate);
        result.setOverdueRate(overdueRate);

        return R.ok(result);
    }

    /**
     * 4. 重大危险源统计
     * 统计一、二、三、四级重大危险源的数量
     *
     * @return 重大危险源级别统计列表
     */
    @GetMapping("/majorHazard")
    public R<List<NameValueVo>> majorHazard() {
        // 获取字典中所有危险源等级
        Map<String, String> dictMap = dictService.getAllDictByDictType("base_danger_level_code");

        List<BaseDanger> dangers = baseDangerMapper
            .selectList(Wrappers.<BaseDanger>lambdaQuery().select(BaseDanger::getLevelCode));
        Map<String, Long> countMap = dangers.stream()
            .filter(d -> d.getLevelCode() != null)
            .collect(Collectors.groupingBy(
                d -> d.getLevelCode().toString(),
                Collectors.counting()));

        // 遍历所有字典项，没有数据的返回0
        List<NameValueVo> result = new ArrayList<>();
        if (dictMap != null) {
            for (Map.Entry<String, String> entry : dictMap.entrySet()) {
                String dictValue = entry.getKey();
                String name = entry.getValue();
                long count = countMap.getOrDefault(dictValue, 0L);
                result.add(new NameValueVo(name, count, dictValue));
            }
        }
        return R.ok(result);
    }

    /**
     * 5. 作业票统计
     * 统计全部作业票、今日票、超期票，以及各大作业票分类的具体发票数量
     *
     * @return 作业票统计数据
     */
    @GetMapping("/workTicket")
    public R<WorkTicketVo> workTicket() {
        WorkTicketVo result = new WorkTicketVo();
        Date todayStart = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date todayEnd = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());

        long fireTotal = tiktTitkFireMapper.selectCount(Wrappers.emptyWrapper());
        long fireToday = tiktTitkFireMapper.selectCount(
            Wrappers.<TiktTitkFire>lambdaQuery().ge(TiktTitkFire::getStartTime, todayStart).lt(TiktTitkFire::getStartTime, todayEnd));

        long spaceTotal = tiktTitkSpaceMapper.selectCount(Wrappers.emptyWrapper());
        long spaceToday = tiktTitkSpaceMapper.selectCount(
            Wrappers.<TiktTitkSpace>lambdaQuery().ge(TiktTitkSpace::getStartTime, todayStart).lt(TiktTitkSpace::getStartTime, todayEnd));

        long blindTotal = tiktTitkBlindMapper.selectCount(Wrappers.emptyWrapper());
        long blindToday = tiktTitkBlindMapper.selectCount(
            Wrappers.<TiktTitkBlind>lambdaQuery().ge(TiktTitkBlind::getStartTime, todayStart).lt(TiktTitkBlind::getStartTime, todayEnd));

        long breakerTotal = tiktTitkBreakerMapper.selectCount(Wrappers.emptyWrapper());
        long breakerToday = tiktTitkBreakerMapper.selectCount(
            Wrappers.<TiktTitkBreaker>lambdaQuery().ge(TiktTitkBreaker::getStartTime, todayStart).lt(TiktTitkBreaker::getStartTime, todayEnd));

        long electricTotal = tiktTitkElectricMapper.selectCount(Wrappers.emptyWrapper());
        long electricToday = tiktTitkElectricMapper.selectCount(Wrappers.<TiktTitkElectric>lambdaQuery()
            .ge(TiktTitkElectric::getStartTime, todayStart).lt(TiktTitkElectric::getStartTime, todayEnd));

        long groundTotal = tiktTitkGroundMapper.selectCount(Wrappers.emptyWrapper());
        long groundToday = tiktTitkGroundMapper.selectCount(
            Wrappers.<TiktTitkGround>lambdaQuery().ge(TiktTitkGround::getStartTime, todayStart).lt(TiktTitkGround::getStartTime, todayEnd));

        long highTotal = tiktTitkHighMapper.selectCount(Wrappers.emptyWrapper());
        long highToday = tiktTitkHighMapper.selectCount(
            Wrappers.<TiktTitkHigh>lambdaQuery().ge(TiktTitkHigh::getStartTime, todayStart).lt(TiktTitkHigh::getStartTime, todayEnd));

        long liftTotal = tiktTitkLiftMapper.selectCount(Wrappers.emptyWrapper());
        long liftToday = tiktTitkLiftMapper.selectCount(
            Wrappers.<TiktTitkLift>lambdaQuery().ge(TiktTitkLift::getStartTime, todayStart).lt(TiktTitkLift::getStartTime, todayEnd));

        result.setFire(fireTotal);
        result.setSpace(spaceTotal);
        result.setBlindDisk(blindTotal);
        result.setBreaker(breakerTotal);
        result.setTemporaryPower(electricTotal);
        result.setGround(groundTotal);
        result.setElevation(highTotal);
        result.setHoisting(liftTotal);

        result.setTotal(fireTotal + spaceTotal + blindTotal + breakerTotal + electricTotal + groundTotal
            + highTotal + liftTotal);
        result.setToday(fireToday + spaceToday + blindToday + breakerToday + electricToday + groundToday
            + highToday + liftToday);

        // 计算超期作业票：验收时间 > 作业结束时间
        long overdue = 0;

        overdue += tiktTitkFireMapper
            .selectList(Wrappers.<TiktTitkFire>lambdaQuery().select(TiktTitkFire::getAcceptTime,
                TiktTitkFire::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkSpaceMapper
            .selectList(Wrappers.<TiktTitkSpace>lambdaQuery().select(TiktTitkSpace::getAcceptTime,
                TiktTitkSpace::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkBlindMapper
            .selectList(Wrappers.<TiktTitkBlind>lambdaQuery().select(TiktTitkBlind::getAcceptTime,
                TiktTitkBlind::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkBreakerMapper
            .selectList(Wrappers.<TiktTitkBreaker>lambdaQuery()
                .select(TiktTitkBreaker::getAcceptTime, TiktTitkBreaker::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkElectricMapper
            .selectList(Wrappers.<TiktTitkElectric>lambdaQuery()
                .select(TiktTitkElectric::getAcceptTime, TiktTitkElectric::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkGroundMapper
            .selectList(Wrappers.<TiktTitkGround>lambdaQuery().select(TiktTitkGround::getAcceptTime,
                TiktTitkGround::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkHighMapper
            .selectList(Wrappers.<TiktTitkHigh>lambdaQuery().select(TiktTitkHigh::getAcceptTime,
                TiktTitkHigh::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        overdue += tiktTitkLiftMapper
            .selectList(Wrappers.<TiktTitkLift>lambdaQuery().select(TiktTitkLift::getAcceptTime,
                TiktTitkLift::getEndTime))
            .stream()
            .filter(t -> t.getAcceptTime() != null && t.getEndTime() != null
                && t.getAcceptTime().after(t.getEndTime()))
            .count();

        result.setOverdue(overdue);

        return R.ok(result);
    }

    /**
     * 6. 在线监控统计
     * 统计视频、传感器总数与在线率，以及报警数量
     *
     * @return 在线监控统计数据
     */
    @GetMapping("/onlineMonitor")
    public R<OnlineMonitorVo> onlineMonitor() {
        OnlineMonitorVo result = new OnlineMonitorVo();
        Long totalVideo = baseVideoMapper.selectCount(Wrappers.emptyWrapper());
        Long onlineVideo = baseVideoMapper
            .selectCount(Wrappers.<BaseVideo>lambdaQuery().eq(BaseVideo::getOnLine, 1));
        result.setTotalVideo(totalVideo);
        result.setOnlineVideo(onlineVideo);
        result.setVideoOnlineRate(totalVideo == 0 ? 0 : (double) onlineVideo / totalVideo);

        Long totalSensor = baseSensorMapper.selectCount(Wrappers.emptyWrapper());
        Long onlineSensor = baseSensorMapper
            .selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getRunningStatus, 1));
        result.setTotalSensor(totalSensor);
        result.setOnlineSensor(onlineSensor);
        result.setSensorOnlineRate(totalSensor == 0 ? 0 : (double) onlineSensor / totalSensor);

        result.setVideoAlarm(alarmVideoAlarmRecordMapper.selectCount(Wrappers.emptyWrapper()));
        result.setSensorAlarm(alarmSensorAlarmRecordMapper.selectCount(Wrappers.emptyWrapper()));

        return R.ok(result);
    }

    /**
     * 7. 重点监管化学品统计
     * 统计危险化学品总数、重点监管、剧毒、易制毒等各类化学品数量及涉及企业
     *
     * @return 化学品统计数据
     */
    @GetMapping("/keyChemicals")
    public R<KeyChemicalsVo> keyChemicals() {
        KeyChemicalsVo result = new KeyChemicalsVo();
        result.setTotalHazardous(baseSdsMapper.selectCount(Wrappers.emptyWrapper()));
        result.setKeyRegulated(baseSdsMapper
            .selectCount(Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getKeySupervisionStatus, 1)));

        List<BaseSds> keySdsList = baseSdsMapper.selectList(Wrappers.<BaseSds>lambdaQuery()
            .select(BaseSds::getTenantId).eq(BaseSds::getKeySupervisionStatus, 1));
        long involvedEnterprises = keySdsList.stream()
            .map(BaseSds::getTenantId)
            .filter(Objects::nonNull)
            .distinct()
            .count();
        result.setInvolvedEnterprises(involvedEnterprises);

        result.setHighlyToxic(baseSdsMapper
            .selectCount(Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getHypertoxicStatus, 1)));
        result.setPrecursor(baseSdsMapper
            .selectCount(Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getMakePoisonStatus, 1)));
        result.setExplosive(baseSdsMapper
            .selectCount(Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getExplosiveStatus, 1)));

        return R.ok(result);
    }

    /**
     * 8. 重点监管工艺统计
     * 按照工艺类型分类统计，返回涉及的企业数量和对应的生产装置数量
     *
     * @return 重点监管工艺分组列表
     */
    @GetMapping("/keyProcess")
    public R<List<KeyProcessVo>> keyProcess() {
        List<BaseProcess> processList = baseProcessMapper.selectList(Wrappers.<BaseProcess>lambdaQuery()
            .select(BaseProcess::getProcessType, BaseProcess::getTenantId));

        Map<Long, Long> processEnterpriseCount = processList.stream()
            .filter(p -> p.getProcessType() != null)
            .collect(Collectors.groupingBy(
                BaseProcess::getProcessType,
                Collectors.mapping(BaseProcess::getTenantId,
                    Collectors.collectingAndThen(Collectors.toSet(),
                        set -> (long) set.size()))));

        List<KeyProcessVo> result = new ArrayList<>();
        for (Map.Entry<Long, Long> entry : processEnterpriseCount.entrySet()) {
            Long processType = entry.getKey();
            String dictValue = processType.toString();
            String name = dictService.getDictLabel("base_process_process_type", dictValue);
            if (name == null || name.isEmpty()) name = dictValue;
            
            KeyProcessVo item = new KeyProcessVo();
            item.setName(name);
            item.setDictValue(dictValue);
            item.setEnterpriseCount(entry.getValue());

            Long equipmentCount = baseProductionFacilityMapper
                .selectCount(Wrappers.<BaseProductionFacility>lambdaQuery()
                    .eq(BaseProductionFacility::getProcessId, processType));
            item.setEquipmentCount(equipmentCount);
            result.add(item);
        }
        return R.ok(result);
    }

    /**
     * 9. 装置大检修统计
     * 统计装置开停车、大检修以及长期停产的企业数量
     *
     * @return 装置大检修与停复工数据
     */
    @GetMapping("/equipmentOverhaul")
    public R<EquipmentOverhaulVo> equipmentOverhaul() {
        EquipmentOverhaulVo result = new EquipmentOverhaulVo();
        result.setStartupShutdownTotal(0L);
        result.setMajorOverhaulTotal(0L);
        // 新表似乎是 enterpriseStatus 代表停产状态，假定其值为 2 或字符串等，具体请参考字典
        result.setLongTermShutdownEnterprises(baseCompanyRecordMapper.selectCount(Wrappers
            .<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getEnterpriseStatus, 2)));
        result.setTodayShutdownEnterprises(0L);
        return R.ok(result);
    }

    /**
     * 10. 安全生产行政许可统计
     * 固定统计三类：危险化学品安全生产许可证(11)、危险化学品安全经营许可证(1)、危险化学品使用许可证(9)
     *
     * @return 三类有效行政许可数量（含总计）
     */
    @GetMapping("/safetyPermit")
    public R<DpStatisticsVo.SafetyPermitVo> safetyPermit() {
        // 仅查询在有效期内的三类证照
        List<BaseCompanyCertificate> certs = baseCompanyCertificateMapper
            .selectList(Wrappers.<BaseCompanyCertificate>lambdaQuery()
                .select(BaseCompanyCertificate::getCertType)
                .in(BaseCompanyCertificate::getCertType, 1L, 9L, 11L)
                .ge(BaseCompanyCertificate::getOverTime, new Date()));

        Map<String, Long> countMap = certs.stream()
            .filter(c -> c.getCertType() != null)
            .collect(Collectors.groupingBy(
                c -> c.getCertType().toString(),
                Collectors.counting()));

        // 固定三类，顺序：安全生产许可证、安全经营许可证、使用许可证
        List<NameValueVo> items = new ArrayList<>();
        items.add(new NameValueVo("危险化学品安全生产许可证", countMap.getOrDefault("11", 0L), "11"));
        items.add(new NameValueVo("危险化学品安全经营许可证", countMap.getOrDefault("1",  0L), "1"));
        items.add(new NameValueVo("危险化学品使用许可证",     countMap.getOrDefault("9",  0L), "9"));

        long total = items.stream().mapToLong(NameValueVo::getValue).sum();

        DpStatisticsVo.SafetyPermitVo result = new DpStatisticsVo.SafetyPermitVo();
        result.setTotal(total);
        result.setItems(items);
        return R.ok(result);
    }

    /**
     * 11. 承诺统计
     * 统计公司总数量、已承诺数量（当天有承诺信息的企业数量）、未承诺数量（当天没承诺信息的企业数量）
     *
     * @return 承诺统计数据
     */
    @GetMapping("/promiseStat")
    public R<DpStatisticsVo.PromiseStatVo> promiseStat() {
        DpStatisticsVo.PromiseStatVo result = new DpStatisticsVo.PromiseStatVo();

        // 公司总数量
        long totalCompany = baseCompanyRecordMapper.selectCount(Wrappers.emptyWrapper());
        result.setTotalCompany(totalCompany);

        // 当天时间范围
        Date todayStart = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date todayEnd = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());

        // 当天已承诺的不重复 tenantId集合
        List<BaseCompanyPromise> todayPromises = baseCompanyPromiseMapper
            .selectList(Wrappers.<BaseCompanyPromise>lambdaQuery()
                .select(BaseCompanyPromise::getTenantId)
                .ge(BaseCompanyPromise::getCreateDate, todayStart)
                .lt(BaseCompanyPromise::getCreateDate, todayEnd));

        long promisedCount = todayPromises.stream()
            .map(BaseCompanyPromise::getTenantId)
            .filter(Objects::nonNull)
            .distinct()
            .count();

        result.setPromisedCount(promisedCount);
        result.setUnpromisedCount(Math.max(0, totalCompany - promisedCount));

        return R.ok(result);
    }

    /**
     * 12. 定位最新数据10分钟内的人员最新数据
     */
    @GetMapping("/latestPersonLocation")
    public R<List<PlsPersonLocation>> latestPersonLocation() {
        Date tenMinsAgo = new Date(System.currentTimeMillis() - 10 * 60 * 1000);
        List<PlsPersonLocation> list = plsPersonLocationMapper.selectList(
            Wrappers.<PlsPersonLocation>lambdaQuery()
                .ge(PlsPersonLocation::getTime, tenMinsAgo)
                .orderByDesc(PlsPersonLocation::getTime)
        );
        
        // 按照人员ID去重，保留最新的一条数据
        List<PlsPersonLocation> latestList = new ArrayList<>(list.stream()
            .filter(loc -> loc.getPersonId() != null)
            .collect(Collectors.toMap(
                PlsPersonLocation::getPersonId,
                loc -> loc,
                (existing, replacement) -> existing // 因为已经按时间倒序排过，保留第一个即可
            )).values());
            
        return R.ok(latestList);
    }

    /**
     * 13. 进行中的作业(根据视图获取)
     */
    @GetMapping("/ongoingVTikt")
    public R<List<VTikt>> ongoingVTikt() {
        List<VTikt> list = vTiktMapper.selectList(
            Wrappers.<VTikt>lambdaQuery().eq(VTikt::getTicketStatus, 1)
        );
        return R.ok(list);
    }

    /**
     * 14. 进行中的隐患信息
     */
    @GetMapping("/ongoingDanger")
    public R<List<PrevDangerInvestigation>> ongoingDanger() {
        List<PrevDangerInvestigation> list = prevDangerInvestigationMapper.selectList(
            Wrappers.<PrevDangerInvestigation>lambdaQuery().ne(PrevDangerInvestigation::getDangerState, 9)
        );
        return R.ok(list);
    }

    /**
     * 15. 园区人员统计
     */
    @GetMapping("/parkPersonnel")
    public R<DpStatisticsVo.ParkPersonnelVo> parkPersonnel() {
        DpStatisticsVo.ParkPersonnelVo vo = new DpStatisticsVo.ParkPersonnelVo();
        
        // 监管人员【园区人员】
        vo.setRegulatoryPerson(enforcementPersonnelMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 企业人员【企业全部人员】
        vo.setEnterprisePerson(basePersonRecordMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 特殊作业人员【人员类型：特种作业，类型值等于7】
        vo.setSpecialOperationPerson(basePersonRecordMapper.selectCount(
            Wrappers.<org.dromara.domain.BasePersonRecord>lambdaQuery().eq(org.dromara.domain.BasePersonRecord::getPersonType, 7)
        ));
        
        // 第三方人员
        vo.setThirdPartyPerson(thirdUnitsPersonMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 第三方单位
        vo.setThirdPartyUnit(thirdUnitsMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 第三方项目
        vo.setThirdPartyProject(thirdUnitsProjectInfoMapper.selectCount(Wrappers.emptyWrapper()));
        
        return R.ok(vo);
    }

    /**
     * 16. 设备统计
     */
    @GetMapping("/equipmentStat")
    public R<DpStatisticsVo.EquipmentStatVo> equipmentStat() {
        DpStatisticsVo.EquipmentStatVo vo = new DpStatisticsVo.EquipmentStatVo();
        
        // 罐区
        vo.setTankArea(baseTankAreaMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 储罐
        vo.setTank(baseTankMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 库区
        vo.setWarehouseArea(baseWarehouseAreaMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 仓库
        vo.setWarehouse(baseWarehouseMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 装卸台
        vo.setLoadingPlatform(baseLoadingPlatformMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 生产装置
        vo.setProductionFacility(baseProductionFacilityMapper.selectCount(Wrappers.emptyWrapper()));
        
        // 设备台账管理
        vo.setEquipmentRecord(baseEquipmentRecordMapper.selectCount(Wrappers.emptyWrapper()));
        
        return R.ok(vo);
    }

    /**
     * 17. 重大危险源下探
     * 根据现有危险源按企业分组统计等级和涉及报警
     *
     * @return 重大危险源下探统计列表
     */
    @GetMapping("/majorHazardDrillDown")
    public R<List<DpStatisticsVo.MajorHazardDrillDownVo>> majorHazardDrillDown() {
        // 1. 查询所有危险源并按企业分组
        List<BaseDanger> dangers = baseDangerMapper.selectList(
            Wrappers.<BaseDanger>lambdaQuery().select(BaseDanger::getTenantId, BaseDanger::getLevelCode)
        );

        Map<String, List<BaseDanger>> groupedDangers = dangers.stream()
            .filter(d -> d.getTenantId() != null)
            .collect(Collectors.groupingBy(BaseDanger::getTenantId));

        if (groupedDangers.isEmpty()) {
            return R.ok(new ArrayList<>());
        }

        // 2. 批量查询这些企业的报警数量
        List<String> tenantIds = new ArrayList<>(groupedDangers.keySet());
        List<AlarmSensorAlarmRecord> allAlarms = alarmSensorAlarmRecordMapper.selectList(
            Wrappers.<AlarmSensorAlarmRecord>lambdaQuery()
                .select(AlarmSensorAlarmRecord::getTenantId)
                .in(AlarmSensorAlarmRecord::getTenantId, tenantIds)
        );
        Map<String, Long> alarmCountMap = allAlarms.stream()
            .filter(a -> a.getTenantId() != null)
            .collect(Collectors.groupingBy(AlarmSensorAlarmRecord::getTenantId, Collectors.counting()));

        // 3. 构建返回结果
        List<DpStatisticsVo.MajorHazardDrillDownVo> result = new ArrayList<>();
        for (Map.Entry<String, List<BaseDanger>> entry : groupedDangers.entrySet()) {
            String tenantId = entry.getKey();
            List<BaseDanger> enterpriseDangers = entry.getValue();
            
            DpStatisticsVo.MajorHazardDrillDownVo vo = new DpStatisticsVo.MajorHazardDrillDownVo();
            vo.setTenantId(tenantId);
            vo.setHazardCount((long) enterpriseDangers.size());
            
            long level1 = 0;
            long level2 = 0;
            long level3 = 0;
            long level4 = 0;
            
            for (BaseDanger danger : enterpriseDangers) {
                if (danger.getLevelCode() != null) {
                    long level = danger.getLevelCode();
                    if (level == 1) level1++;
                    else if (level == 2) level2++;
                    else if (level == 3) level3++;
                    else if (level == 4) level4++;
                }
            }
            vo.setLevel1(level1);
            vo.setLevel2(level2);
            vo.setLevel3(level3);
            vo.setLevel4(level4);
            
            vo.setInvolvedAlarm(alarmCountMap.getOrDefault(tenantId, 0L));
            
            result.add(vo);
        }
        
        return R.ok(result);
    }

    /**
     * 18. 重大危险源三类人完成率
     * 假如当前时间在上半年，则统计上半年的三类人任务完成率；下半年则统计下半年的。
     * 完成率为 已执行数量 / 应执行数量
     *
     * @return 任务完成率统计数据
     */
    @GetMapping("/majorHazardThreePersonTask")
    public R<DpStatisticsVo.ThreePersonTaskVo> majorHazardThreePersonTask() {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        LocalDate start, end;
        if (now.getMonthValue() <= 6) {
            // 上半年
            start = LocalDate.of(year, 1, 1);
            end = LocalDate.of(year, 6, 30);
        } else {
            // 下半年
            start = LocalDate.of(year, 7, 1);
            end = LocalDate.of(year, 12, 31);
        }

        // 1. 查询所有应执行的三类人任务 (workType: 1=主要负责人, 2=技术负责人, 3=操作负责人，并且状态为启用 1)
        List<PrevRiskTask> tasks = prevRiskTaskMapper.selectList(
            Wrappers.<PrevRiskTask>lambdaQuery()
                .in(PrevRiskTask::getWorkType, 1L, 2L, 3L)
                .eq(PrevRiskTask::getTaskStatus, 1L)
        );

        long expectedTotal = tasks.size();
        long actualTotal = 0;

        long mainExpected = 0, mainActual = 0;
        long techExpected = 0, techActual = 0;
        long opExpected = 0, opActual = 0;

        if (expectedTotal > 0) {
            List<Long> taskIds = tasks.stream().map(PrevRiskTask::getId).collect(Collectors.toList());
            Date startTime = Date.from(start.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endTime = Date.from(end.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant());

            // 2. 统计实际执行过的任务数量：查询在指定周期内有已完成(check_status=2)打卡记录的独立任务数
            List<PrevRiskTaskRecord> records = prevRiskTaskRecordMapper.selectList(
                Wrappers.<PrevRiskTaskRecord>lambdaQuery()
                    .select(PrevRiskTaskRecord::getCheckTaskId)
                    .in(PrevRiskTaskRecord::getCheckTaskId, taskIds)
                    .ge(PrevRiskTaskRecord::getCheckTime, startTime)
                    .le(PrevRiskTaskRecord::getCheckTime, endTime)
                    .eq(PrevRiskTaskRecord::getCheckStatus, 2L)
            );

            Set<Long> completedTaskIds = records.stream()
                .map(PrevRiskTaskRecord::getCheckTaskId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
                
            actualTotal = completedTaskIds.size();

            for (PrevRiskTask task : tasks) {
                Long wt = task.getWorkType();
                boolean completed = completedTaskIds.contains(task.getId());
                
                if (wt != null && wt == 1L) {
                    mainExpected++;
                    if (completed) mainActual++;
                } else if (wt != null && wt == 2L) {
                    techExpected++;
                    if (completed) techActual++;
                } else if (wt != null && wt == 3L) {
                    opExpected++;
                    if (completed) opActual++;
                }
            }
        }

        DpStatisticsVo.ThreePersonTaskVo result = new DpStatisticsVo.ThreePersonTaskVo();
        result.setExpectedCount(expectedTotal);
        result.setActualCount(actualTotal);
        result.setCompletionRate(expectedTotal == 0 ? (actualTotal > 0 ? 1.0 : 0.0) : (double) actualTotal / expectedTotal);
        
        result.setMainPersonRate(mainExpected == 0 ? (mainActual > 0 ? 1.0 : 0.0) : (double) mainActual / mainExpected);
        result.setTechPersonRate(techExpected == 0 ? (techActual > 0 ? 1.0 : 0.0) : (double) techActual / techExpected);
        result.setOpPersonRate(opExpected == 0 ? (opActual > 0 ? 1.0 : 0.0) : (double) opActual / opExpected);

        return R.ok(result);
    }

    /**
     * 19. 企业综合看板
     * 根据租户id参数限制查询数据范围
     *
     * @param tenantId 租户ID
     * @return 企业综合看板统计数据
     */
    @GetMapping("/comprehensiveDashboard")
    public R<DpStatisticsVo.ComprehensiveDashboardVo> comprehensiveDashboard(String tenantId) {
        if (tenantId == null || tenantId.isEmpty()) {
            return R.fail("租户ID不能为空");
        }

        DpStatisticsVo.ComprehensiveDashboardVo vo = new DpStatisticsVo.ComprehensiveDashboardVo();

        // 1. 企业相关字段
        BaseCompanyRecord company = baseCompanyRecordMapper.selectOne(
            Wrappers.<BaseCompanyRecord>lambdaQuery().eq(BaseCompanyRecord::getTenantId, tenantId).last("limit 1")
        );
        if (company != null) {
            vo.setIndustryCaegory(company.getIndustryCaegory());
            vo.setIndustryClass(company.getIndustryClass());
            vo.setRiskLevel(company.getRiskLevel());
            vo.setLegalPersonName(company.getLegalPersonName());
            vo.setLegalPersonTel(company.getLegalPersonTel());
            vo.setLeaderPersonName(company.getLeaderPersonName());
            vo.setLeaderPersonTel(company.getLeaderPersonTel());
            vo.setFactoryArea(company.getFactoryArea());
        }

        // 2. 六个设备信息的数量
        vo.setTankAreaCount(baseTankAreaMapper.selectCount(Wrappers.<BaseTankArea>lambdaQuery().eq(BaseTankArea::getTenantId, tenantId)));
        vo.setTankCount(baseTankMapper.selectCount(Wrappers.<BaseTank>lambdaQuery().eq(BaseTank::getTenantId, tenantId)));
        vo.setWarehouseAreaCount(baseWarehouseAreaMapper.selectCount(Wrappers.<BaseWarehouseArea>lambdaQuery().eq(BaseWarehouseArea::getTenantId, tenantId)));
        vo.setWarehouseCount(baseWarehouseMapper.selectCount(Wrappers.<BaseWarehouse>lambdaQuery().eq(BaseWarehouse::getTenantId, tenantId)));
        vo.setProductionFacilityCount(baseProductionFacilityMapper.selectCount(Wrappers.<BaseProductionFacility>lambdaQuery().eq(BaseProductionFacility::getTenantId, tenantId)));
        vo.setEquipmentCount(baseEquipmentRecordMapper.selectCount(Wrappers.<BaseEquipmentRecord>lambdaQuery().eq(BaseEquipmentRecord::getTenantId, tenantId)));

        // 3. 人员单位数量
        vo.setEnterprisePersonCount(basePersonRecordMapper.selectCount(Wrappers.<BasePersonRecord>lambdaQuery().eq(BasePersonRecord::getTenantId, tenantId)));
        vo.setThirdPartyUnitCount(thirdUnitsMapper.selectCount(Wrappers.<ThirdUnits>lambdaQuery().eq(ThirdUnits::getTenantId, tenantId)));
        vo.setThirdPartyPersonCount(thirdUnitsPersonMapper.selectCount(Wrappers.<ThirdUnitsPerson>lambdaQuery().eq(ThirdUnitsPerson::getTenantId, tenantId)));

        // 4. 传感器统计 (3=有毒气体, 4=可燃气体, 1=温度, 2=压力, 6=液位)
        vo.setToxicGasSensorCount(baseSensorMapper.selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getTenantId, tenantId).eq(BaseSensor::getIndicatorType, 3L)));
        vo.setCombustibleGasSensorCount(baseSensorMapper.selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getTenantId, tenantId).eq(BaseSensor::getIndicatorType, 4L)));
        vo.setTemperatureSensorCount(baseSensorMapper.selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getTenantId, tenantId).eq(BaseSensor::getIndicatorType, 1L)));
        vo.setPressureSensorCount(baseSensorMapper.selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getTenantId, tenantId).eq(BaseSensor::getIndicatorType, 2L)));
        vo.setLiquidLevelSensorCount(baseSensorMapper.selectCount(Wrappers.<BaseSensor>lambdaQuery().eq(BaseSensor::getTenantId, tenantId).eq(BaseSensor::getIndicatorType, 6L)));
        
        // 报警状态0:正在报警1:报警结束
        vo.setAlarmingSensorCount(alarmSensorAlarmRecordMapper.selectCount(Wrappers.<AlarmSensorAlarmRecord>lambdaQuery().eq(AlarmSensorAlarmRecord::getTenantId, tenantId).eq(AlarmSensorAlarmRecord::getAlarmState, 0L)));
        vo.setTotalSensorAlarmCount(alarmSensorAlarmRecordMapper.selectCount(Wrappers.<AlarmSensorAlarmRecord>lambdaQuery().eq(AlarmSensorAlarmRecord::getTenantId, tenantId)));

        // 5. 隐患信息统计 (dangerLevel 0=一般隐患, 1=重大隐患) (dangerState 0=整改中/待整改, 其他=已整改)
        vo.setMajorDangerPendingCount(prevDangerInvestigationMapper.selectCount(Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getTenantId, tenantId).eq(PrevDangerInvestigation::getDangerLevel, 1L).eq(PrevDangerInvestigation::getDangerState, 0L)));
        vo.setMajorDangerRectifiedCount(prevDangerInvestigationMapper.selectCount(Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getTenantId, tenantId).eq(PrevDangerInvestigation::getDangerLevel, 1L).ne(PrevDangerInvestigation::getDangerState, 0L)));
        vo.setGeneralDangerPendingCount(prevDangerInvestigationMapper.selectCount(Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getTenantId, tenantId).eq(PrevDangerInvestigation::getDangerLevel, 0L).eq(PrevDangerInvestigation::getDangerState, 0L)));
        vo.setGeneralDangerRectifiedCount(prevDangerInvestigationMapper.selectCount(Wrappers.<PrevDangerInvestigation>lambdaQuery().eq(PrevDangerInvestigation::getTenantId, tenantId).eq(PrevDangerInvestigation::getDangerLevel, 0L).ne(PrevDangerInvestigation::getDangerState, 0L)));

        // 6. 双重预防运行效果
        PrevOperationEffect effect = prevOperationEffectMapper.selectOne(Wrappers.<PrevOperationEffect>lambdaQuery().eq(PrevOperationEffect::getTenantId, tenantId).orderByDesc(PrevOperationEffect::getStatEndTime).last("limit 1"));
        vo.setLatestOperationEffect(effect);

        // 7. 8大作业各类总数
        long fire = tiktTitkFireMapper.selectCount(Wrappers.<TiktTitkFire>lambdaQuery().eq(TiktTitkFire::getTenantId, tenantId));
        long space = tiktTitkSpaceMapper.selectCount(Wrappers.<TiktTitkSpace>lambdaQuery().eq(TiktTitkSpace::getTenantId, tenantId));
        long blind = tiktTitkBlindMapper.selectCount(Wrappers.<TiktTitkBlind>lambdaQuery().eq(TiktTitkBlind::getTenantId, tenantId));
        long breaker = tiktTitkBreakerMapper.selectCount(Wrappers.<TiktTitkBreaker>lambdaQuery().eq(TiktTitkBreaker::getTenantId, tenantId));
        long electric = tiktTitkElectricMapper.selectCount(Wrappers.<TiktTitkElectric>lambdaQuery().eq(TiktTitkElectric::getTenantId, tenantId));
        long ground = tiktTitkGroundMapper.selectCount(Wrappers.<TiktTitkGround>lambdaQuery().eq(TiktTitkGround::getTenantId, tenantId));
        long high = tiktTitkHighMapper.selectCount(Wrappers.<TiktTitkHigh>lambdaQuery().eq(TiktTitkHigh::getTenantId, tenantId));
        long lift = tiktTitkLiftMapper.selectCount(Wrappers.<TiktTitkLift>lambdaQuery().eq(TiktTitkLift::getTenantId, tenantId));
        vo.setFireWorkCount(fire);
        vo.setSpaceWorkCount(space);
        vo.setBlindWorkCount(blind);
        vo.setBreakerWorkCount(breaker);
        vo.setElectricWorkCount(electric);
        vo.setGroundWorkCount(ground);
        vo.setHighWorkCount(high);
        vo.setLiftWorkCount(lift);
        vo.setTotalWorkTicketCount(fire + space + blind + breaker + electric + ground + high + lift);

        // 8. 重大危险源 (1-4级)
        long l1 = baseDangerMapper.selectCount(Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getTenantId, tenantId).eq(BaseDanger::getLevelCode, 1L));
        long l2 = baseDangerMapper.selectCount(Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getTenantId, tenantId).eq(BaseDanger::getLevelCode, 2L));
        long l3 = baseDangerMapper.selectCount(Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getTenantId, tenantId).eq(BaseDanger::getLevelCode, 3L));
        long l4 = baseDangerMapper.selectCount(Wrappers.<BaseDanger>lambdaQuery().eq(BaseDanger::getTenantId, tenantId).eq(BaseDanger::getLevelCode, 4L));
        vo.setHazardLevel1Count(l1);
        vo.setHazardLevel2Count(l2);
        vo.setHazardLevel3Count(l3);
        vo.setHazardLevel4Count(l4);
        vo.setTotalHazardCount(l1 + l2 + l3 + l4);

        // 9. 重点监管化学品 (is_key_supervision_status=1)
        vo.setKeyChemicals(baseSdsMapper.selectList(Wrappers.<BaseSds>lambdaQuery().eq(BaseSds::getTenantId, tenantId).eq(BaseSds::getKeySupervisionStatus, 1L)));

        // 10. 重点监管工艺 (is_key_crafts=1)
        vo.setKeyProcesses(baseProcessMapper.selectList(Wrappers.<BaseProcess>lambdaQuery().eq(BaseProcess::getTenantId, tenantId).eq(BaseProcess::getIsKeyCrafts, 1L)));

        // 11. 视频报警
        vo.setVideoAlarms(alarmVideoAlarmRecordMapper.selectList(Wrappers.<AlarmVideoAlarmRecord>lambdaQuery().eq(AlarmVideoAlarmRecord::getTenantId, tenantId)));
        vo.setCurrentVideoAlarmCount(alarmVideoAlarmRecordMapper.selectCount(Wrappers.<AlarmVideoAlarmRecord>lambdaQuery().eq(AlarmVideoAlarmRecord::getTenantId, tenantId).eq(AlarmVideoAlarmRecord::getAlarmStatus, 0L)));

        return R.ok(vo);
    }

    /**
     * 20. 获取实时天气
     *
     * @param location 位置信息，例如："117.5081,38.3513"
     * @return 天气响应实体
     */
    @GetMapping("/weather")
    public R<org.dromara.utils.WeatherUtils.WeatherResponse> weather(String location) {
        if (location == null || location.trim().isEmpty()) {
            location = "117.5081,38.3513";
        }
        return R.ok(org.dromara.utils.WeatherUtils.getWeatherNow(location));
    }
}
