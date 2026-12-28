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
import org.dromara.domain.vo.EmeEmeMedicalOrgVo;
import org.dromara.domain.bo.EmeEmeMedicalOrgBo;
import org.dromara.service.IEmeEmeMedicalOrgService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 医疗机构资源
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeMedicalOrg")
public class EmeEmeMedicalOrgController extends BaseController {

    private final IEmeEmeMedicalOrgService emeEmeMedicalOrgService;

    /**
     * 查询医疗机构资源列表
     */
    @SaCheckPermission("eme:emeMedicalOrg:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeMedicalOrgVo> list(EmeEmeMedicalOrgBo bo, PageQuery pageQuery) {
        return emeEmeMedicalOrgService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出医疗机构资源列表
     */
    @SaCheckPermission("eme:emeMedicalOrg:export")
    @Log(title = "医疗机构资源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeMedicalOrgBo bo, HttpServletResponse response) {
        List<EmeEmeMedicalOrgVo> list = emeEmeMedicalOrgService.queryList(bo);
        ExcelUtil.exportExcel(list, "医疗机构资源", EmeEmeMedicalOrgVo.class, response);
    }

    /**
     * 获取医疗机构资源详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeMedicalOrg:query")
    @GetMapping("/{id}")
    public R<EmeEmeMedicalOrgVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeMedicalOrgService.queryById(id));
    }

    /**
     * 新增医疗机构资源
     */
    @SaCheckPermission("eme:emeMedicalOrg:add")
    @Log(title = "医疗机构资源", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeMedicalOrgBo bo) {
        return toAjax(emeEmeMedicalOrgService.insertByBo(bo));
    }

    /**
     * 修改医疗机构资源
     */
    @SaCheckPermission("eme:emeMedicalOrg:edit")
    @Log(title = "医疗机构资源", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeMedicalOrgBo bo) {
        return toAjax(emeEmeMedicalOrgService.updateByBo(bo));
    }

    /**
     * 删除医疗机构资源
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeMedicalOrg:remove")
    @Log(title = "医疗机构资源", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeMedicalOrgService.deleteWithValidByIds(List.of(ids), true));
    }
}
