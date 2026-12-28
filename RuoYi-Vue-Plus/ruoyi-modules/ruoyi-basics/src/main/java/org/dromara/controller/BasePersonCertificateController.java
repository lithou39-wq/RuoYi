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
import org.dromara.domain.vo.BasePersonCertificateVo;
import org.dromara.domain.bo.BasePersonCertificateBo;
import org.dromara.service.IBasePersonCertificateService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员资质信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/personCertificate")
public class BasePersonCertificateController extends BaseController {

    private final IBasePersonCertificateService basePersonCertificateService;

    /**
     * 查询人员资质信息列表
     */
    @SaCheckPermission("base:personCertificate:list")
    @GetMapping("/list")
    public TableDataInfo<BasePersonCertificateVo> list(BasePersonCertificateBo bo, PageQuery pageQuery) {
        return basePersonCertificateService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询人员资质信息列表(不分页)
     */
    @SaCheckPermission("base:personCertificate:list")
    @GetMapping("/listAll")
    public R<List<BasePersonCertificateVo>> listAll(BasePersonCertificateBo bo) {
        return R.ok(basePersonCertificateService.queryList(bo));
    }

    /**
     * 导出人员资质信息列表
     */
    @SaCheckPermission("base:personCertificate:export")
    @Log(title = "人员资质信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePersonCertificateBo bo, HttpServletResponse response) {
        List<BasePersonCertificateVo> list = basePersonCertificateService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员资质信息", BasePersonCertificateVo.class, response);
    }

    /**
     * 获取人员资质信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:personCertificate:query")
    @GetMapping("/{id}")
    public R<BasePersonCertificateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePersonCertificateService.queryById(id));
    }

    /**
     * 新增人员资质信息
     */
    @SaCheckPermission("base:personCertificate:add")
    @Log(title = "人员资质信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePersonCertificateBo bo) {
        return toAjax(basePersonCertificateService.insertByBo(bo));
    }

    /**
     * 修改人员资质信息
     */
    @SaCheckPermission("base:personCertificate:edit")
    @Log(title = "人员资质信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePersonCertificateBo bo) {
        return toAjax(basePersonCertificateService.updateByBo(bo));
    }

    /**
     * 删除人员资质信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:personCertificate:remove")
    @Log(title = "人员资质信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePersonCertificateService.deleteWithValidByIds(List.of(ids), true));
    }
}
