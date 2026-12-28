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
import org.dromara.domain.vo.CloseCarAccessRecordVo;
import org.dromara.domain.bo.CloseCarAccessRecordBo;
import org.dromara.service.ICloseCarAccessRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 车辆通行记录
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/close/carAccessRecord")
public class CloseCarAccessRecordController extends BaseController {

    private final ICloseCarAccessRecordService closeCarAccessRecordService;

    /**
     * 查询车辆通行记录列表
     */
    @SaCheckPermission("close:carAccessRecord:list")
    @GetMapping("/list")
    public TableDataInfo<CloseCarAccessRecordVo> list(CloseCarAccessRecordBo bo, PageQuery pageQuery) {
        return closeCarAccessRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出车辆通行记录列表
     */
    @SaCheckPermission("close:carAccessRecord:export")
    @Log(title = "车辆通行记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(CloseCarAccessRecordBo bo, HttpServletResponse response) {
        List<CloseCarAccessRecordVo> list = closeCarAccessRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "车辆通行记录", CloseCarAccessRecordVo.class, response);
    }

    /**
     * 获取车辆通行记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("close:carAccessRecord:query")
    @GetMapping("/{id}")
    public R<CloseCarAccessRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(closeCarAccessRecordService.queryById(id));
    }

    /**
     * 新增车辆通行记录
     */
    @SaCheckPermission("close:carAccessRecord:add")
    @Log(title = "车辆通行记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody CloseCarAccessRecordBo bo) {
        return toAjax(closeCarAccessRecordService.insertByBo(bo));
    }

    /**
     * 修改车辆通行记录
     */
    @SaCheckPermission("close:carAccessRecord:edit")
    @Log(title = "车辆通行记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody CloseCarAccessRecordBo bo) {
        return toAjax(closeCarAccessRecordService.updateByBo(bo));
    }

    /**
     * 删除车辆通行记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("close:carAccessRecord:remove")
    @Log(title = "车辆通行记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(closeCarAccessRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
