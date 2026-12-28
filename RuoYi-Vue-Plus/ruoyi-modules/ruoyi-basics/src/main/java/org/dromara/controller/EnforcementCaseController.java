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
import org.dromara.domain.vo.EnforcementCaseVo;
import org.dromara.domain.bo.EnforcementCaseBo;
import org.dromara.service.IEnforcementCaseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 执法案件管理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/enforcement/case")
public class EnforcementCaseController extends BaseController {

    private final IEnforcementCaseService enforcementCaseService;

    /**
     * 查询执法案件管理列表
     */
    @SaCheckPermission("enforcement:case:list")
    @GetMapping("/list")
    public TableDataInfo<EnforcementCaseVo> list(EnforcementCaseBo bo, PageQuery pageQuery) {
        return enforcementCaseService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出执法案件管理列表
     */
    @SaCheckPermission("enforcement:case:export")
    @Log(title = "执法案件管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EnforcementCaseBo bo, HttpServletResponse response) {
        List<EnforcementCaseVo> list = enforcementCaseService.queryList(bo);
        ExcelUtil.exportExcel(list, "执法案件管理", EnforcementCaseVo.class, response);
    }

    /**
     * 获取执法案件管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("enforcement:case:query")
    @GetMapping("/{id}")
    public R<EnforcementCaseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(enforcementCaseService.queryById(id));
    }

    /**
     * 新增执法案件管理
     */
    @SaCheckPermission("enforcement:case:add")
    @Log(title = "执法案件管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EnforcementCaseBo bo) {
        return toAjax(enforcementCaseService.insertByBo(bo));
    }

    /**
     * 修改执法案件管理
     */
    @SaCheckPermission("enforcement:case:edit")
    @Log(title = "执法案件管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EnforcementCaseBo bo) {
        return toAjax(enforcementCaseService.updateByBo(bo));
    }

    /**
     * 删除执法案件管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("enforcement:case:remove")
    @Log(title = "执法案件管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(enforcementCaseService.deleteWithValidByIds(List.of(ids), true));
    }
}
