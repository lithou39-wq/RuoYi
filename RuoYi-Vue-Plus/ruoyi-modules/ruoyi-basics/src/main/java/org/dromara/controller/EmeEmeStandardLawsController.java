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
import org.dromara.domain.vo.EmeEmeStandardLawsVo;
import org.dromara.domain.bo.EmeEmeStandardLawsBo;
import org.dromara.service.IEmeEmeStandardLawsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 法律法规
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeStandardLaws")
public class EmeEmeStandardLawsController extends BaseController {

    private final IEmeEmeStandardLawsService emeEmeStandardLawsService;

    /**
     * 查询法律法规列表
     */
    @SaCheckPermission("eme:emeStandardLaws:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeStandardLawsVo> list(EmeEmeStandardLawsBo bo, PageQuery pageQuery) {
        return emeEmeStandardLawsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出法律法规列表
     */
    @SaCheckPermission("eme:emeStandardLaws:export")
    @Log(title = "法律法规", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeStandardLawsBo bo, HttpServletResponse response) {
        List<EmeEmeStandardLawsVo> list = emeEmeStandardLawsService.queryList(bo);
        ExcelUtil.exportExcel(list, "法律法规", EmeEmeStandardLawsVo.class, response);
    }

    /**
     * 获取法律法规详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeStandardLaws:query")
    @GetMapping("/{id}")
    public R<EmeEmeStandardLawsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeStandardLawsService.queryById(id));
    }

    /**
     * 新增法律法规
     */
    @SaCheckPermission("eme:emeStandardLaws:add")
    @Log(title = "法律法规", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeStandardLawsBo bo) {
        return toAjax(emeEmeStandardLawsService.insertByBo(bo));
    }

    /**
     * 修改法律法规
     */
    @SaCheckPermission("eme:emeStandardLaws:edit")
    @Log(title = "法律法规", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeStandardLawsBo bo) {
        return toAjax(emeEmeStandardLawsService.updateByBo(bo));
    }

    /**
     * 删除法律法规
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeStandardLaws:remove")
    @Log(title = "法律法规", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeStandardLawsService.deleteWithValidByIds(List.of(ids), true));
    }
}
