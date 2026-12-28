package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmePlanInfoBo;
import org.dromara.domain.vo.EmeEmePlanInfoVo;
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
import org.dromara.domain.vo.EmeEmeDrillPlanVo;
import org.dromara.domain.bo.EmeEmeDrillPlanBo;
import org.dromara.service.IEmeEmeDrillPlanService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急演练计划信息
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeDrillPlan")
public class EmeEmeDrillPlanController extends BaseController {

    private final IEmeEmeDrillPlanService emeEmeDrillPlanService;

    /**
     * 查询应急演练计划信息列表
     */
    @SaCheckPermission("eme:emeDrillPlan:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeDrillPlanVo> list(EmeEmeDrillPlanBo bo, PageQuery pageQuery) {
        return emeEmeDrillPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeDrillPlan:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeDrillPlanVo>> listAll(EmeEmeDrillPlanBo bo) {
        return R.ok(emeEmeDrillPlanService.queryList(bo));
    }

    /**
     * 导出应急演练计划信息列表
     */
    @SaCheckPermission("eme:emeDrillPlan:export")
    @Log(title = "应急演练计划信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeDrillPlanBo bo, HttpServletResponse response) {
        List<EmeEmeDrillPlanVo> list = emeEmeDrillPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急演练计划信息", EmeEmeDrillPlanVo.class, response);
    }

    /**
     * 获取应急演练计划信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeDrillPlan:query")
    @GetMapping("/{id}")
    public R<EmeEmeDrillPlanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeDrillPlanService.queryById(id));
    }

    /**
     * 新增应急演练计划信息
     */
    @SaCheckPermission("eme:emeDrillPlan:add")
    @Log(title = "应急演练计划信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeDrillPlanBo bo) {
        return toAjax(emeEmeDrillPlanService.insertByBo(bo));
    }

    /**
     * 修改应急演练计划信息
     */
    @SaCheckPermission("eme:emeDrillPlan:edit")
    @Log(title = "应急演练计划信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeDrillPlanBo bo) {
        return toAjax(emeEmeDrillPlanService.updateByBo(bo));
    }

    /**
     * 删除应急演练计划信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeDrillPlan:remove")
    @Log(title = "应急演练计划信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeDrillPlanService.deleteWithValidByIds(List.of(ids), true));
    }
}
