package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.domain.vo.AlarmSensorAlarmRecordVo;
import org.dromara.domain.bo.AlarmSensorAlarmRecordBo;
import org.dromara.service.IAlarmSensorAlarmRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 传感器报警记录
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/alarm/sensorAlarmRecord")
public class AlarmSensorAlarmRecordController extends BaseController {

    private final IAlarmSensorAlarmRecordService alarmSensorAlarmRecordService;

    /**
     * 查询传感器报警记录列表
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:list")
    @GetMapping("/list")
    public TableDataInfo<AlarmSensorAlarmRecordVo> list(AlarmSensorAlarmRecordBo bo, PageQuery pageQuery) {
        return alarmSensorAlarmRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出传感器报警记录列表
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:export")
    @Log(title = "传感器报警记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AlarmSensorAlarmRecordBo bo, HttpServletResponse response) {
        List<AlarmSensorAlarmRecordVo> list = alarmSensorAlarmRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "传感器报警记录", AlarmSensorAlarmRecordVo.class, response);
    }

    /**
     * 获取传感器报警记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:query")
    @GetMapping("/{id}")
    public R<AlarmSensorAlarmRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(alarmSensorAlarmRecordService.queryById(id));
    }

    /**
     * 新增传感器报警记录
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:add")
    @Log(title = "传感器报警记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AlarmSensorAlarmRecordBo bo) {
        return toAjax(alarmSensorAlarmRecordService.insertByBo(bo));
    }

    /**
     * 修改传感器报警记录
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:edit")
    @Log(title = "传感器报警记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmSensorAlarmRecordBo bo) {
        return toAjax(alarmSensorAlarmRecordService.updateByBo(bo));
    }

    /**
     * 删除传感器报警记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("alarm:sensorAlarmRecord:remove")
    @Log(title = "传感器报警记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(alarmSensorAlarmRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
