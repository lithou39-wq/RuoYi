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
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.service.ITiktTiktApprovalRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 审批流转记录
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktApprovalRecord")
public class TiktTiktApprovalRecordController extends BaseController {

    private final ITiktTiktApprovalRecordService tiktTiktApprovalRecordService;

    /**
     * 查询审批流转记录列表
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktApprovalRecordVo> list(TiktTiktApprovalRecordBo bo, PageQuery pageQuery) {
        return tiktTiktApprovalRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出审批流转记录列表
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:export")
    @Log(title = "审批流转记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktApprovalRecordBo bo, HttpServletResponse response) {
        List<TiktTiktApprovalRecordVo> list = tiktTiktApprovalRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "审批流转记录", TiktTiktApprovalRecordVo.class, response);
    }

    /**
     * 获取审批流转记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:query")
    @GetMapping("/{id}")
    public R<TiktTiktApprovalRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktApprovalRecordService.queryById(id));
    }

    /**
     * 新增审批流转记录
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:add")
    @Log(title = "审批流转记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktApprovalRecordBo bo) {
        return toAjax(tiktTiktApprovalRecordService.insertByBo(bo));
    }

    /**
     * 批量新增审批流转记录
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:add")
    @Log(title = "审批流转记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/batchAdd")
    public R<Boolean> batchAdd(@Validated(AddGroup.class) @RequestBody List<TiktTiktApprovalRecordBo> bo) {
        return R.ok(tiktTiktApprovalRecordService.batchAdd(bo));
    }

    /**
     * 修改审批流转记录
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:edit")
    @Log(title = "审批流转记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktApprovalRecordBo bo) {
        return toAjax(tiktTiktApprovalRecordService.updateByBo(bo));
    }

    /**
     * 删除审批流转记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktApprovalRecord:remove")
    @Log(title = "审批流转记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktApprovalRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
