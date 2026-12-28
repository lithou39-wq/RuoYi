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
import org.dromara.domain.vo.ClosePersonAccessRecordVo;
import org.dromara.domain.bo.ClosePersonAccessRecordBo;
import org.dromara.service.IClosePersonAccessRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员通行记录
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/close/personAccessRecord")
public class ClosePersonAccessRecordController extends BaseController {

    private final IClosePersonAccessRecordService closePersonAccessRecordService;

    /**
     * 查询人员通行记录列表
     */
    @SaCheckPermission("close:personAccessRecord:list")
    @GetMapping("/list")
    public TableDataInfo<ClosePersonAccessRecordVo> list(ClosePersonAccessRecordBo bo, PageQuery pageQuery) {
        return closePersonAccessRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出人员通行记录列表
     */
    @SaCheckPermission("close:personAccessRecord:export")
    @Log(title = "人员通行记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ClosePersonAccessRecordBo bo, HttpServletResponse response) {
        List<ClosePersonAccessRecordVo> list = closePersonAccessRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员通行记录", ClosePersonAccessRecordVo.class, response);
    }

    /**
     * 获取人员通行记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("close:personAccessRecord:query")
    @GetMapping("/{id}")
    public R<ClosePersonAccessRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(closePersonAccessRecordService.queryById(id));
    }

    /**
     * 新增人员通行记录
     */
    @SaCheckPermission("close:personAccessRecord:add")
    @Log(title = "人员通行记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ClosePersonAccessRecordBo bo) {
        return toAjax(closePersonAccessRecordService.insertByBo(bo));
    }

    /**
     * 修改人员通行记录
     */
    @SaCheckPermission("close:personAccessRecord:edit")
    @Log(title = "人员通行记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ClosePersonAccessRecordBo bo) {
        return toAjax(closePersonAccessRecordService.updateByBo(bo));
    }

    /**
     * 删除人员通行记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("close:personAccessRecord:remove")
    @Log(title = "人员通行记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(closePersonAccessRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
