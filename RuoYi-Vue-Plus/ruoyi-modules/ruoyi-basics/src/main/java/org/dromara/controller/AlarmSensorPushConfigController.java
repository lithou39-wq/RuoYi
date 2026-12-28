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
import org.dromara.domain.vo.AlarmSensorPushConfigVo;
import org.dromara.domain.bo.AlarmSensorPushConfigBo;
import org.dromara.service.IAlarmSensorPushConfigService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 感知报警推送配置
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/alarm/sensorPushConfig")
public class AlarmSensorPushConfigController extends BaseController {

    private final IAlarmSensorPushConfigService alarmSensorPushConfigService;

    /**
     * 查询感知报警推送配置列表
     */
    @SaCheckPermission("alarm:sensorPushConfig:list")
    @GetMapping("/list")
    public TableDataInfo<AlarmSensorPushConfigVo> list(AlarmSensorPushConfigBo bo, PageQuery pageQuery) {
        return alarmSensorPushConfigService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出感知报警推送配置列表
     */
    @SaCheckPermission("alarm:sensorPushConfig:export")
    @Log(title = "感知报警推送配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AlarmSensorPushConfigBo bo, HttpServletResponse response) {
        List<AlarmSensorPushConfigVo> list = alarmSensorPushConfigService.queryList(bo);
        ExcelUtil.exportExcel(list, "感知报警推送配置", AlarmSensorPushConfigVo.class, response);
    }

    /**
     * 获取感知报警推送配置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("alarm:sensorPushConfig:query")
    @GetMapping("/{id}")
    public R<AlarmSensorPushConfigVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(alarmSensorPushConfigService.queryById(id));
    }

    /**
     * 新增感知报警推送配置
     */
    @SaCheckPermission("alarm:sensorPushConfig:add")
    @Log(title = "感知报警推送配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AlarmSensorPushConfigBo bo) {
        return toAjax(alarmSensorPushConfigService.insertByBo(bo));
    }

    /**
     * 修改感知报警推送配置
     */
    @SaCheckPermission("alarm:sensorPushConfig:edit")
    @Log(title = "感知报警推送配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmSensorPushConfigBo bo) {
        return toAjax(alarmSensorPushConfigService.updateByBo(bo));
    }

    /**
     * 删除感知报警推送配置
     *
     * @param ids 主键串
     */
    @SaCheckPermission("alarm:sensorPushConfig:remove")
    @Log(title = "感知报警推送配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(alarmSensorPushConfigService.deleteWithValidByIds(List.of(ids), true));
    }
}
