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
import org.dromara.domain.vo.EnforcementRecordVo;
import org.dromara.domain.bo.EnforcementRecordBo;
import org.dromara.service.IEnforcementRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 执法检查记录内容
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/enforcement/record")
public class EnforcementRecordController extends BaseController {

    private final IEnforcementRecordService enforcementRecordService;

    /**
     * 查询执法检查记录内容列表
     */
    @SaCheckPermission("enforcement:record:list")
    @GetMapping("/list")
    public TableDataInfo<EnforcementRecordVo> list(EnforcementRecordBo bo, PageQuery pageQuery) {
        return enforcementRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出执法检查记录内容列表
     */
    @SaCheckPermission("enforcement:record:export")
    @Log(title = "执法检查记录内容", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EnforcementRecordBo bo, HttpServletResponse response) {
        List<EnforcementRecordVo> list = enforcementRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "执法检查记录内容", EnforcementRecordVo.class, response);
    }

    /**
     * 获取执法检查记录内容详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("enforcement:record:query")
    @GetMapping("/{id}")
    public R<EnforcementRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(enforcementRecordService.queryById(id));
    }

    /**
     * 新增执法检查记录内容
     */
    @SaCheckPermission("enforcement:record:add")
    @Log(title = "执法检查记录内容", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EnforcementRecordBo bo) {
        return toAjax(enforcementRecordService.insertByBo(bo));
    }

    /**
     * 修改执法检查记录内容
     */
    @SaCheckPermission("enforcement:record:edit")
    @Log(title = "执法检查记录内容", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EnforcementRecordBo bo) {
        return toAjax(enforcementRecordService.updateByBo(bo));
    }

    /**
     * 删除执法检查记录内容
     *
     * @param ids 主键串
     */
    @SaCheckPermission("enforcement:record:remove")
    @Log(title = "执法检查记录内容", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(enforcementRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
