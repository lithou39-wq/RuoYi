package org.dromara.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.dromara.domain.AlarmSensorAlarmRecord;

import org.dromara.domain.vo.AlarmSensorPushCountVo;
import org.dromara.mapper.AlarmSensorAlarmRecordMapper;
import org.dromara.service.AlarmSensorPushCountService;
import org.dromara.translation.TenantIdToCompanyNameTranslationImpl;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmSensorPushCountServiceImpl implements AlarmSensorPushCountService {

    private final AlarmSensorAlarmRecordMapper baseMapper;
    private final TenantIdToCompanyNameTranslationImpl tenantIdToCompanyNameTranslation;

    @Override
    public AlarmSensorPushCountVo getSensorPushCount() {

        AlarmSensorPushCountVo vo = new AlarmSensorPushCountVo();

        LambdaQueryWrapper<AlarmSensorAlarmRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AlarmSensorAlarmRecord::getAlarmState, 0);
        List<AlarmSensorAlarmRecord> alarmSensorAlarmRecords = baseMapper.selectList(wrapper);

        int count1 = 0, count2 = 0, count3 = 0, count;

        List<AlarmSensorPushCountVo.AlarmSensor> listAlarmSensor = new ArrayList<>();


        Map<String, Long> companyCount = new HashMap<>();

        for (AlarmSensorAlarmRecord alarmSensorAlarmRecord : alarmSensorAlarmRecords) {
            AlarmSensorPushCountVo.AlarmSensor alarmSensor = new AlarmSensorPushCountVo.AlarmSensor();
            if (alarmSensorAlarmRecord.getAlarmType() == 2 || alarmSensorAlarmRecord.getAlarmType() == 5) {
                count1++;
                alarmSensor.setAlarmLeve(1);
            }
            if (alarmSensorAlarmRecord.getAlarmType() == 4) {
                count2++;
                alarmSensor.setAlarmLeve(2);
            }
            if (alarmSensorAlarmRecord.getAlarmType() == 1) {
                count3++;
                alarmSensor.setAlarmLeve(3);
            }
            companyCount.put(alarmSensorAlarmRecord.getTenantId(), companyCount.getOrDefault(alarmSensorAlarmRecord.getTenantId(), 0L) + 1);
            alarmSensor.setId(alarmSensorAlarmRecord.getId());
            alarmSensor.setCompanyName(tenantIdToCompanyNameTranslation.translation(alarmSensorAlarmRecord.getTenantId(), null));
            alarmSensor.setIndicatorName(alarmSensorAlarmRecord.getIndicatorName());
            alarmSensor.setIndicatorId(alarmSensorAlarmRecord.getIndicatorId());
            alarmSensor.setPoiNameAddNum(alarmSensorAlarmRecord.getPoiName()+"/"+alarmSensorAlarmRecord.getNum());
            alarmSensor.setIndicatorValue(alarmSensorAlarmRecord.getIndicatorValue());
            alarmSensor.setIndicatorUnit(alarmSensorAlarmRecord.getIndicatorUnit());
            alarmSensor.setAlarmType(alarmSensorAlarmRecord.getAlarmType());
            alarmSensor.setAlarmStartTime(alarmSensorAlarmRecord.getAlarmStartTime());
            alarmSensor.setAlarmState(alarmSensorAlarmRecord.getAlarmState());

            listAlarmSensor.add(alarmSensor);
        }

        List<AlarmSensorPushCountVo.CompanyAlarm> top3Company = companyCount.entrySet()
            .stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(3)
            .map(entry -> {
                AlarmSensorPushCountVo.CompanyAlarm companyAlarm = new AlarmSensorPushCountVo.CompanyAlarm();
                companyAlarm.setCompanyName(tenantIdToCompanyNameTranslation.translation(entry.getKey(), null));
                companyAlarm.setAlarmCount(entry.getValue());  // 修正：直接传入 Long 类型
                return companyAlarm;
            })
            .collect(Collectors.toList());


        count = count1 + count2 + count3;
        vo.setCount1(count1);
        vo.setCount1Percentage(count1 * 100.0 / count);
        vo.setCount2(count2);
        vo.setCount2Percentage(count2 * 100.0 / count);
        vo.setCount3(count3);
        vo.setCount3Percentage(count3 * 100.0 / count);
        vo.setTop3Company(top3Company);
        vo.setListAlarmSensor(listAlarmSensor);


        return vo;
    }
}
