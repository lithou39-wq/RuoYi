package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EnforcementPersonnelBo;
import org.dromara.domain.vo.EnforcementPersonnelVo;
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
import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.bo.EnforcementPlanBo;
import org.dromara.service.IEnforcementPlanService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 执法检查计划
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/enforcement/plan")
public class EnforcementPlanController extends BaseController {

    private final IEnforcementPlanService enforcementPlanService;

    /**
     * 查询执法检查计划列表
     */
    @SaCheckPermission("enforcement:plan:list")
    @GetMapping("/list")
    public TableDataInfo<EnforcementPlanVo> list(EnforcementPlanBo bo, PageQuery pageQuery) {
        return enforcementPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("enforcement:plan:list")
    @GetMapping("/listAll")
    public R<List<EnforcementPlanVo>> listAll(EnforcementPlanBo bo) {
        return R.ok(enforcementPlanService.queryList(bo));
    }

    /**
     * 导出执法检查计划列表
     */
    @SaCheckPermission("enforcement:plan:export")
    @Log(title = "执法检查计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EnforcementPlanBo bo, HttpServletResponse response) {
        List<EnforcementPlanVo> list = enforcementPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "执法检查计划", EnforcementPlanVo.class, response);
    }

    /**
     * 获取执法检查计划详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("enforcement:plan:query")
    @GetMapping("/{id}")
    public R<EnforcementPlanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(enforcementPlanService.queryById(id));
    }

    /**
     * 新增执法检查计划
     */
    @SaCheckPermission("enforcement:plan:add")
    @Log(title = "执法检查计划", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EnforcementPlanBo bo) {
        return toAjax(enforcementPlanService.insertByBo(bo));
    }

    /**
     * 修改执法检查计划
     */
    @SaCheckPermission("enforcement:plan:edit")
    @Log(title = "执法检查计划", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EnforcementPlanBo bo) {
        return toAjax(enforcementPlanService.updateByBo(bo));
    }

    /**
     * 删除执法检查计划
     *
     * @param ids 主键串
     */
    @SaCheckPermission("enforcement:plan:remove")
    @Log(title = "执法检查计划", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(enforcementPlanService.deleteWithValidByIds(List.of(ids), true));
    }
}
