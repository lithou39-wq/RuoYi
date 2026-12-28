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
import org.dromara.domain.vo.AlarmDealAlarmRecordVo;
import org.dromara.domain.bo.AlarmDealAlarmRecordBo;
import org.dromara.service.IAlarmDealAlarmRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 报警处理记录
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/alarm/dealAlarmRecord")
public class AlarmDealAlarmRecordController extends BaseController {

    private final IAlarmDealAlarmRecordService alarmDealAlarmRecordService;

    /**
     * 查询报警处理记录列表
     */
    @SaCheckPermission("alarm:dealAlarmRecord:list")
    @GetMapping("/list")
    public TableDataInfo<AlarmDealAlarmRecordVo> list(AlarmDealAlarmRecordBo bo, PageQuery pageQuery) {
        return alarmDealAlarmRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出报警处理记录列表
     */
    @SaCheckPermission("alarm:dealAlarmRecord:export")
    @Log(title = "报警处理记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AlarmDealAlarmRecordBo bo, HttpServletResponse response) {
        List<AlarmDealAlarmRecordVo> list = alarmDealAlarmRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "报警处理记录", AlarmDealAlarmRecordVo.class, response);
    }

    /**
     * 获取报警处理记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("alarm:dealAlarmRecord:query")
    @GetMapping("/{id}")
    public R<AlarmDealAlarmRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(alarmDealAlarmRecordService.queryById(id));
    }

    /**
     * 根据类型和关联alarmId获取报警处理记录详细信息
     */
    @SaCheckPermission("alarm:dealAlarmRecord:query")
    @GetMapping("/getByAlarmId")
    public R<AlarmDealAlarmRecordVo> getByAlarmId(@NotNull(message = "类型不能为空") Long alarmType,
                                                  @NotNull(message = "报警ID不能为空") Long alarmId) {
        return R.ok(alarmDealAlarmRecordService.queryByAlarmId(alarmType, alarmId));
    }

    /**
     * 新增报警处理记录
     */
    @SaCheckPermission("alarm:dealAlarmRecord:add")
    @Log(title = "报警处理记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AlarmDealAlarmRecordBo bo) {
        return toAjax(alarmDealAlarmRecordService.insertByBo(bo));
    }

    /**
     * 修改报警处理记录
     */
    @SaCheckPermission("alarm:dealAlarmRecord:edit")
    @Log(title = "报警处理记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AlarmDealAlarmRecordBo bo) {
        return toAjax(alarmDealAlarmRecordService.updateByBo(bo));
    }

    /**
     * 删除报警处理记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("alarm:dealAlarmRecord:remove")
    @Log(title = "报警处理记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(alarmDealAlarmRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
