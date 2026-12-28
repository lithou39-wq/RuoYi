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
import org.dromara.domain.vo.EmeEmeStandardNormsVo;
import org.dromara.domain.bo.EmeEmeStandardNormsBo;
import org.dromara.service.IEmeEmeStandardNormsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 标准规范
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeStandardNorms")
public class EmeEmeStandardNormsController extends BaseController {

    private final IEmeEmeStandardNormsService emeEmeStandardNormsService;

    /**
     * 查询标准规范列表
     */
    @SaCheckPermission("eme:emeStandardNorms:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeStandardNormsVo> list(EmeEmeStandardNormsBo bo, PageQuery pageQuery) {
        return emeEmeStandardNormsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出标准规范列表
     */
    @SaCheckPermission("eme:emeStandardNorms:export")
    @Log(title = "标准规范", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeStandardNormsBo bo, HttpServletResponse response) {
        List<EmeEmeStandardNormsVo> list = emeEmeStandardNormsService.queryList(bo);
        ExcelUtil.exportExcel(list, "标准规范", EmeEmeStandardNormsVo.class, response);
    }

    /**
     * 获取标准规范详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeStandardNorms:query")
    @GetMapping("/{id}")
    public R<EmeEmeStandardNormsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeStandardNormsService.queryById(id));
    }

    /**
     * 新增标准规范
     */
    @SaCheckPermission("eme:emeStandardNorms:add")
    @Log(title = "标准规范", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeStandardNormsBo bo) {
        return toAjax(emeEmeStandardNormsService.insertByBo(bo));
    }

    /**
     * 修改标准规范
     */
    @SaCheckPermission("eme:emeStandardNorms:edit")
    @Log(title = "标准规范", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeStandardNormsBo bo) {
        return toAjax(emeEmeStandardNormsService.updateByBo(bo));
    }

    /**
     * 删除标准规范
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeStandardNorms:remove")
    @Log(title = "标准规范", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeStandardNormsService.deleteWithValidByIds(List.of(ids), true));
    }
}
