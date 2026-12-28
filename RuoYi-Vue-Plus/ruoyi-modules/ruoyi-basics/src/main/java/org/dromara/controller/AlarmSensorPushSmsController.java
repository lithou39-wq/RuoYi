package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.AlarmSensorPushSmsBo;
import org.dromara.domain.vo.AlarmSensorPushSmsVo;
import org.dromara.service.IAlarmSensorPushSmsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 感知报警推送记录
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/alarm/sensorPushSms")
public class AlarmSensorPushSmsController extends BaseController {

    private final IAlarmSensorPushSmsService alarmSensorPushSmsService;

    /**
     * 查询感知报警推送记录列表
     */
    @SaCheckPermission("alarm:sensorPushSms:list")
    @GetMapping("/list")
    public TableDataInfo<AlarmSensorPushSmsVo> list(AlarmSensorPushSmsBo bo, PageQuery pageQuery) {
        return alarmSensorPushSmsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出感知报警推送记录列表
     */
    @SaCheckPermission("alarm:sensorPushSms:export")
    @Log(title = "感知报警推送记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AlarmSensorPushSmsBo bo, HttpServletResponse response) {
        List<AlarmSensorPushSmsVo> list = alarmSensorPushSmsService.queryList(bo);
        ExcelUtil.exportExcel(list, "感知报警推送记录", AlarmSensorPushSmsVo.class, response);
    }

    /**
     * 获取感知报警推送记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("alarm:sensorPushSms:query")
    @GetMapping("/{id}")
    public R<AlarmSensorPushSmsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(alarmSensorPushSmsService.queryById(id));
    }

    /**
     * 新增感知报警推送记录
     */
    @SaCheckPermission("alarm:sensorPushSms:add")
    @Log(title = "感知报警推送记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AlarmSensorPushSmsBo bo) {
        return toAjax(alarmSensorPushSmsService.insertByBo(bo));
    }

    /**
     * 修改感知报警推送记录
     */
    @SaCheckPermission("alarm:sensorPushSms:edit")
    @Log(title = "感知报警推送记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmSensorPushSmsBo bo) {
        return toAjax(alarmSensorPushSmsService.updateByBo(bo));
    }

    /**
     * 删除感知报警推送记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("alarm:sensorPushSms:remove")
    @Log(title = "感知报警推送记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(alarmSensorPushSmsService.deleteWithValidByIds(List.of(ids), true));
    }
}
