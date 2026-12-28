package org.dromara.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.domain.vo.AlarmSensorPushCountVo;
import org.dromara.service.AlarmSensorPushCountService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RequiredArgsConstructor
@RestController
public class AlarmSensorPushCountController {

    private final AlarmSensorPushCountService alarmSensorPushCountService;

    @GetMapping("/alarm/sensorPushCount")
    public R<AlarmSensorPushCountVo> getSensorPushCount() {

        AlarmSensorPushCountVo alarmSensorPushCountVo = alarmSensorPushCountService.getSensorPushCount();

        return R.ok(alarmSensorPushCountVo) ;
    }
}
