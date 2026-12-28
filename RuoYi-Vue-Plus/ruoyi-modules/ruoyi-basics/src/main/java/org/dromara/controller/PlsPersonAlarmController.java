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
import org.dromara.domain.vo.PlsPersonAlarmVo;
import org.dromara.domain.bo.PlsPersonAlarmBo;
import org.dromara.service.IPlsPersonAlarmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员报警数据
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/personAlarm")
public class PlsPersonAlarmController extends BaseController {

    private final IPlsPersonAlarmService plsPersonAlarmService;

    /**
     * 查询人员报警数据列表
     */
    @SaCheckPermission("pls:personAlarm:list")
    @GetMapping("/list")
    public TableDataInfo<PlsPersonAlarmVo> list(PlsPersonAlarmBo bo, PageQuery pageQuery) {
        return plsPersonAlarmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出人员报警数据列表
     */
    @SaCheckPermission("pls:personAlarm:export")
    @Log(title = "人员报警数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsPersonAlarmBo bo, HttpServletResponse response) {
        List<PlsPersonAlarmVo> list = plsPersonAlarmService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员报警数据", PlsPersonAlarmVo.class, response);
    }

    /**
     * 获取人员报警数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:personAlarm:query")
    @GetMapping("/{id}")
    public R<PlsPersonAlarmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsPersonAlarmService.queryById(id));
    }

    /**
     * 新增人员报警数据
     */
    @SaCheckPermission("pls:personAlarm:add")
    @Log(title = "人员报警数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsPersonAlarmBo bo) {
        return toAjax(plsPersonAlarmService.insertByBo(bo));
    }

    /**
     * 修改人员报警数据
     */
    @SaCheckPermission("pls:personAlarm:edit")
    @Log(title = "人员报警数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsPersonAlarmBo bo) {
        return toAjax(plsPersonAlarmService.updateByBo(bo));
    }

    /**
     * 删除人员报警数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:personAlarm:remove")
    @Log(title = "人员报警数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsPersonAlarmService.deleteWithValidByIds(List.of(ids), true));
    }
}
