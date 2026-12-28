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
import org.dromara.domain.vo.BaseCompanyProjectRecordVo;
import org.dromara.domain.bo.BaseCompanyProjectRecordBo;
import org.dromara.service.IBaseCompanyProjectRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 三同时
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/companyProjectRecord")
public class BaseCompanyProjectRecordController extends BaseController {

    private final IBaseCompanyProjectRecordService baseCompanyProjectRecordService;

    /**
     * 查询三同时列表
     */
    @SaCheckPermission("base:companyProjectRecord:list")
    @GetMapping("/list")
    public TableDataInfo<BaseCompanyProjectRecordVo> list(BaseCompanyProjectRecordBo bo, PageQuery pageQuery) {
        return baseCompanyProjectRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询三同时列表(不分页)
     */
    @SaCheckPermission("base:companyProjectRecord:list")
    @GetMapping("/listAll")
    public R<List<BaseCompanyProjectRecordVo>> listAll(BaseCompanyProjectRecordBo bo) {
        return R.ok(baseCompanyProjectRecordService.queryList(bo));
    }

    /**
     * 导出三同时列表
     */
    @SaCheckPermission("base:companyProjectRecord:export")
    @Log(title = "三同时", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseCompanyProjectRecordBo bo, HttpServletResponse response) {
        List<BaseCompanyProjectRecordVo> list = baseCompanyProjectRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "三同时", BaseCompanyProjectRecordVo.class, response);
    }

    /**
     * 获取三同时详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:companyProjectRecord:query")
    @GetMapping("/{id}")
    public R<BaseCompanyProjectRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseCompanyProjectRecordService.queryById(id));
    }

    /**
     * 新增三同时
     */
    @SaCheckPermission("base:companyProjectRecord:add")
    @Log(title = "三同时", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseCompanyProjectRecordBo bo) {
        return toAjax(baseCompanyProjectRecordService.insertByBo(bo));
    }

    /**
     * 修改三同时
     */
    @SaCheckPermission("base:companyProjectRecord:edit")
    @Log(title = "三同时", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseCompanyProjectRecordBo bo) {
        return toAjax(baseCompanyProjectRecordService.updateByBo(bo));
    }

    /**
     * 删除三同时
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:companyProjectRecord:remove")
    @Log(title = "三同时", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseCompanyProjectRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
