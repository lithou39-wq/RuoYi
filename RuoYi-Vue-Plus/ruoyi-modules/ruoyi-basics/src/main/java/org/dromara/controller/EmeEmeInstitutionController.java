package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeInstitutionBo;
import org.dromara.domain.vo.EmeEmeInstitutionVo;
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
import org.dromara.service.IEmeEmeInstitutionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急机构
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeInstitution")
public class EmeEmeInstitutionController extends BaseController {

    private final IEmeEmeInstitutionService emeEmeOrgService;

    /**
     * 查询应急机构列表
     */
    @SaCheckPermission("eme:emeInstitution:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeInstitutionVo> list(EmeEmeInstitutionBo bo, PageQuery pageQuery) {
        return emeEmeOrgService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急机构列表
     */
    @SaCheckPermission("eme:emeInstitution:export")
    @Log(title = "应急机构", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeInstitutionBo bo, HttpServletResponse response) {
        List<EmeEmeInstitutionVo> list = emeEmeOrgService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急机构", EmeEmeInstitutionVo.class, response);
    }

    /**
     * 获取应急机构详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeInstitution:query")
    @GetMapping("/{id}")
    public R<EmeEmeInstitutionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeOrgService.queryById(id));
    }

    /**
     * 新增应急机构
     */
    @SaCheckPermission("eme:emeInstitution:add")
    @Log(title = "应急机构", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeInstitutionBo bo) {
        return toAjax(emeEmeOrgService.insertByBo(bo));
    }

    /**
     * 修改应急机构
     */
    @SaCheckPermission("eme:emeInstitution:edit")
    @Log(title = "应急机构", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeInstitutionBo bo) {
        return toAjax(emeEmeOrgService.updateByBo(bo));
    }

    /**
     * 删除应急机构
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeInstitution:remove")
    @Log(title = "应急机构", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeOrgService.deleteWithValidByIds(List.of(ids), true));
    }
}
