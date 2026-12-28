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
import org.dromara.domain.vo.AlarmVideoAlarmRecordVo;
import org.dromara.domain.bo.AlarmVideoAlarmRecordBo;
import org.dromara.service.IAlarmVideoAlarmRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 视频报警记录
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/alarm/videoAlarmRecord")
public class AlarmVideoAlarmRecordController extends BaseController {

    private final IAlarmVideoAlarmRecordService alarmVideoAlarmRecordService;

    /**
     * 查询视频报警记录列表
     */
    @SaCheckPermission("alarm:videoAlarmRecord:list")
    @GetMapping("/list")
    public TableDataInfo<AlarmVideoAlarmRecordVo> list(AlarmVideoAlarmRecordBo bo, PageQuery pageQuery) {
        return alarmVideoAlarmRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出视频报警记录列表
     */
    @SaCheckPermission("alarm:videoAlarmRecord:export")
    @Log(title = "视频报警记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AlarmVideoAlarmRecordBo bo, HttpServletResponse response) {
        List<AlarmVideoAlarmRecordVo> list = alarmVideoAlarmRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "视频报警记录", AlarmVideoAlarmRecordVo.class, response);
    }

    /**
     * 获取视频报警记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("alarm:videoAlarmRecord:query")
    @GetMapping("/{id}")
    public R<AlarmVideoAlarmRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(alarmVideoAlarmRecordService.queryById(id));
    }

    /**
     * 新增视频报警记录
     */
    @SaCheckPermission("alarm:videoAlarmRecord:add")
    @Log(title = "视频报警记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AlarmVideoAlarmRecordBo bo) {
        return toAjax(alarmVideoAlarmRecordService.insertByBo(bo));
    }

    /**
     * 修改视频报警记录
     */
    @SaCheckPermission("alarm:videoAlarmRecord:edit")
    @Log(title = "视频报警记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmVideoAlarmRecordBo bo) {
        return toAjax(alarmVideoAlarmRecordService.updateByBo(bo));
    }

    /**
     * 删除视频报警记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("alarm:videoAlarmRecord:remove")
    @Log(title = "视频报警记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(alarmVideoAlarmRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
