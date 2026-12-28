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
import org.dromara.domain.vo.BaseCompanyCertificateVo;
import org.dromara.domain.bo.BaseCompanyCertificateBo;
import org.dromara.service.IBaseCompanyCertificateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 企业资质信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/companyCertificate")
public class BaseCompanyCertificateController extends BaseController {

    private final IBaseCompanyCertificateService baseCompanyCertificateService;

    /**
     * 查询企业资质信息列表
     */
    @SaCheckPermission("base:companyCertificate:list")
    @GetMapping("/list")
    public TableDataInfo<BaseCompanyCertificateVo> list(BaseCompanyCertificateBo bo, PageQuery pageQuery) {
        return baseCompanyCertificateService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询企业资质信息列表(不分页)
     */
    @SaCheckPermission("base:companyCertificate:list")
    @GetMapping("/listAll")
    public R<List<BaseCompanyCertificateVo>> listAll(BaseCompanyCertificateBo bo) {
        return R.ok(baseCompanyCertificateService.queryList(bo));
    }

    /**
     * 导出企业资质信息列表
     */
    @SaCheckPermission("base:companyCertificate:export")
    @Log(title = "企业资质信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseCompanyCertificateBo bo, HttpServletResponse response) {
        List<BaseCompanyCertificateVo> list = baseCompanyCertificateService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业资质信息", BaseCompanyCertificateVo.class, response);
    }

    /**
     * 获取企业资质信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:companyCertificate:query")
    @GetMapping("/{id}")
    public R<BaseCompanyCertificateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseCompanyCertificateService.queryById(id));
    }

    /**
     * 新增企业资质信息
     */
    @SaCheckPermission("base:companyCertificate:add")
    @Log(title = "企业资质信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseCompanyCertificateBo bo) {
        return toAjax(baseCompanyCertificateService.insertByBo(bo));
    }

    /**
     * 修改企业资质信息
     */
    @SaCheckPermission("base:companyCertificate:edit")
    @Log(title = "企业资质信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseCompanyCertificateBo bo) {
        return toAjax(baseCompanyCertificateService.updateByBo(bo));
    }

    /**
     * 删除企业资质信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:companyCertificate:remove")
    @Log(title = "企业资质信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseCompanyCertificateService.deleteWithValidByIds(List.of(ids), true));
    }
}
