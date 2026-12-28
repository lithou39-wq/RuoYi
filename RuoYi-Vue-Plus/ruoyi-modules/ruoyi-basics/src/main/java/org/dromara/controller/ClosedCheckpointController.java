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
import org.dromara.domain.vo.ClosedCheckpointVo;
import org.dromara.domain.bo.ClosedCheckpointBo;
import org.dromara.service.IClosedCheckpointService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 卡口管理
 *
 * @author Lion Li
 * @date 2026-06-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/closed/checkpoint")
public class ClosedCheckpointController extends BaseController {

    private final IClosedCheckpointService closedCheckpointService;

    /**
     * 查询卡口管理列表
     */
    @SaCheckPermission("closed:checkpoint:list")
    @GetMapping("/list")
    public TableDataInfo<ClosedCheckpointVo> list(ClosedCheckpointBo bo, PageQuery pageQuery) {
        return closedCheckpointService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出卡口管理列表
     */
    @SaCheckPermission("closed:checkpoint:export")
    @Log(title = "卡口管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ClosedCheckpointBo bo, HttpServletResponse response) {
        List<ClosedCheckpointVo> list = closedCheckpointService.queryList(bo);
        ExcelUtil.exportExcel(list, "卡口管理", ClosedCheckpointVo.class, response);
    }

    /**
     * 获取卡口管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("closed:checkpoint:query")
    @GetMapping("/{id}")
    public R<ClosedCheckpointVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(closedCheckpointService.queryById(id));
    }

    /**
     * 新增卡口管理
     */
    @SaCheckPermission("closed:checkpoint:add")
    @Log(title = "卡口管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ClosedCheckpointBo bo) {
        return toAjax(closedCheckpointService.insertByBo(bo));
    }

    /**
     * 修改卡口管理
     */
    @SaCheckPermission("closed:checkpoint:edit")
    @Log(title = "卡口管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ClosedCheckpointBo bo) {
        return toAjax(closedCheckpointService.updateByBo(bo));
    }

    /**
     * 删除卡口管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("closed:checkpoint:remove")
    @Log(title = "卡口管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(closedCheckpointService.deleteWithValidByIds(List.of(ids), true));
    }
}
