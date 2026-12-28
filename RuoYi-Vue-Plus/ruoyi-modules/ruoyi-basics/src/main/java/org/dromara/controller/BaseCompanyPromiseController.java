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
import org.dromara.domain.vo.BaseCompanyPromiseVo;
import org.dromara.domain.bo.BaseCompanyPromiseBo;
import org.dromara.service.IBaseCompanyPromiseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 企业承诺
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/companyPromise")
public class BaseCompanyPromiseController extends BaseController {

    private final IBaseCompanyPromiseService baseCompanyPromiseService;

    /**
     * 查询企业承诺列表
     */
    @SaCheckPermission("base:companyPromise:list")
    @GetMapping("/list")
    public TableDataInfo<BaseCompanyPromiseVo> list(BaseCompanyPromiseBo bo, PageQuery pageQuery) {
        return baseCompanyPromiseService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询企业承诺列表(不分页)
     */
    @SaCheckPermission("base:companyPromise:list")
    @GetMapping("/listAll")
    public R<List<BaseCompanyPromiseVo>> listAll(BaseCompanyPromiseBo bo) {
        return R.ok(baseCompanyPromiseService.queryList(bo));
    }

    /**
     * 导出企业承诺列表
     */
    @SaCheckPermission("base:companyPromise:export")
    @Log(title = "企业承诺", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseCompanyPromiseBo bo, HttpServletResponse response) {
        List<BaseCompanyPromiseVo> list = baseCompanyPromiseService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业承诺", BaseCompanyPromiseVo.class, response);
    }

    /**
     * 获取企业承诺详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:companyPromise:query")
    @GetMapping("/{id}")
    public R<BaseCompanyPromiseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseCompanyPromiseService.queryById(id));
    }

    /**
     * 新增企业承诺
     */
    @SaCheckPermission("base:companyPromise:add")
    @Log(title = "企业承诺", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseCompanyPromiseBo bo) {
        return toAjax(baseCompanyPromiseService.insertByBo(bo));
    }

    /**
     * 修改企业承诺
     */
    @SaCheckPermission("base:companyPromise:edit")
    @Log(title = "企业承诺", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseCompanyPromiseBo bo) {
        return toAjax(baseCompanyPromiseService.updateByBo(bo));
    }

    /**
     * 删除企业承诺
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:companyPromise:remove")
    @Log(title = "企业承诺", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseCompanyPromiseService.deleteWithValidByIds(List.of(ids), true));
    }
}
