package base.controller;

import java.util.List;

import base.domain.bo.BaseCompanyRecordBo;
import base.domain.vo.BaseCompanyRecordVo;
import base.service.IBaseCompanyRecordService;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 企业信息
 *
 * @author Lion Li
 * @date 2026-04-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/companyRecord")
public class BaseCompanyRecordController extends BaseController {

    private final IBaseCompanyRecordService baseCompanyRecordService;

    /**
     * 查询企业信息列表
     */
    @SaCheckPermission("system:companyRecord:list")
    @GetMapping("/list")
    public TableDataInfo<BaseCompanyRecordVo> list(BaseCompanyRecordBo bo, PageQuery pageQuery) {
        return baseCompanyRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出企业信息列表
     */
    @SaCheckPermission("system:companyRecord:export")
    @Log(title = "企业信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseCompanyRecordBo bo, HttpServletResponse response) {
        List<BaseCompanyRecordVo> list = baseCompanyRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "企业信息", BaseCompanyRecordVo.class, response);
    }

    /**
     * 获取企业信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:companyRecord:query")
    @GetMapping("/{id}")
    public R<BaseCompanyRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseCompanyRecordService.queryById(id));
    }

    /**
     * 新增企业信息
     */
    @SaCheckPermission("system:companyRecord:add")
    @Log(title = "企业信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseCompanyRecordBo bo) {
        return toAjax(baseCompanyRecordService.insertByBo(bo));
    }

    /**
     * 修改企业信息
     */
    @SaCheckPermission("system:companyRecord:edit")
    @Log(title = "企业信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseCompanyRecordBo bo) {
        return toAjax(baseCompanyRecordService.updateByBo(bo));
    }

    /**
     * 删除企业信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:companyRecord:remove")
    @Log(title = "企业信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseCompanyRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
