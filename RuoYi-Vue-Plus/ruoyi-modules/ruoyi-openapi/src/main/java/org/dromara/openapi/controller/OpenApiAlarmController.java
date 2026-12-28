package org.dromara.openapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.openapi.service.OpenApiAlarmService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 【3】报警数据同步 Controller
 * 区域报警 / 人员报警 / 聚集报警 / 传感器报警 / 视频报警 / 报警处理
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/openapi/v1/sync/alarm")
public class OpenApiAlarmController {

    private final OpenApiAlarmService alarmService;

    /**
     * 区域报警同步 (超员/缺员/缺岗)
     */
    @PostMapping("/pls-zone-alarm")
    public R<Void> syncPlsZoneAlarm(@RequestHeader("Tenant-Id") String tenantId,
                                    @RequestBody @Valid List<org.dromara.openapi.domain.dto.PlsZoneAlarmSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncPlsZoneAlarmBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 人员报警同步 (SOS/越界/滞留/静止/离场)
     */
    @PostMapping("/pls-person-alarm")
    public R<Void> syncPlsPersonAlarm(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.PlsPersonAlarmSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncPlsPersonAlarmBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 人员聚集报警同步
     */
    @PostMapping("/pls-gather-alarm")
    public R<Void> syncPlsGatherAlarm(@RequestHeader("Tenant-Id") String tenantId,
                                      @RequestBody @Valid List<org.dromara.openapi.domain.dto.PlsGatherAlarmSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncPlsGatherAlarmBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 聚集报警关联人员同步
     */
    @PostMapping("/pls-gather-alarm-person")
    public R<Void> syncPlsGatherAlarmPerson(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<org.dromara.openapi.domain.dto.PlsGatherAlarmPersonSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncPlsGatherAlarmPersonBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 传感器报警记录同步
     */
    @PostMapping("/alarm-sensor-alarm-record")
    public R<Void> syncAlarmSensorAlarmRecord(@RequestHeader("Tenant-Id") String tenantId,
                                              @RequestBody @Valid List<org.dromara.openapi.domain.dto.AlarmSensorAlarmRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncAlarmSensorAlarmRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 视频报警记录同步
     */
    @PostMapping("/alarm-video-alarm-record")
    public R<Void> syncAlarmVideoAlarmRecord(@RequestHeader("Tenant-Id") String tenantId,
                                             @RequestBody @Valid List<org.dromara.openapi.domain.dto.AlarmVideoAlarmRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncAlarmVideoAlarmRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

    /**
     * 报警处理记录同步
     */
    @PostMapping("/alarm-deal-alarm-record")
    public R<Void> syncAlarmDealAlarmRecord(@RequestHeader("Tenant-Id") String tenantId,
                                            @RequestBody @Valid List<org.dromara.openapi.domain.dto.AlarmDealAlarmRecordSyncDto> syncList) {
        try {
            TenantHelper.dynamic(tenantId, () -> alarmService.syncAlarmDealAlarmRecordBatch(tenantId, syncList));
            return R.ok("同步成功，处理条数：" + syncList.size());
        } catch (Exception e) {
            return R.fail("同步失败，请检查数据格式！失败原因：" + e.getMessage());
        }
    }

}
