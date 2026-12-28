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
import org.dromara.domain.vo.ClosedCarBlackVo;
import org.dromara.domain.bo.ClosedCarBlackBo;
import org.dromara.service.IClosedCarBlackService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 车辆黑名单信息
 *
 * @author Lion Li
 * @date 2026-06-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/closed/carBlack")
public class ClosedCarBlackController extends BaseController {

    private final IClosedCarBlackService closedCarBlackService;

    /**
     * 查询车辆黑名单信息列表
     */
    @SaCheckPermission("closed:carBlack:list")
    @GetMapping("/list")
    public TableDataInfo<ClosedCarBlackVo> list(ClosedCarBlackBo bo, PageQuery pageQuery) {
        return closedCarBlackService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出车辆黑名单信息列表
     */
    @SaCheckPermission("closed:carBlack:export")
    @Log(title = "车辆黑名单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ClosedCarBlackBo bo, HttpServletResponse response) {
        List<ClosedCarBlackVo> list = closedCarBlackService.queryList(bo);
        ExcelUtil.exportExcel(list, "车辆黑名单信息", ClosedCarBlackVo.class, response);
    }

    /**
     * 获取车辆黑名单信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("closed:carBlack:query")
    @GetMapping("/{id}")
    public R<ClosedCarBlackVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(closedCarBlackService.queryById(id));
    }

    /**
     * 新增车辆黑名单信息
     */
    @SaCheckPermission("closed:carBlack:add")
    @Log(title = "车辆黑名单信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ClosedCarBlackBo bo) {
        return toAjax(closedCarBlackService.insertByBo(bo));
    }

    /**
     * 修改车辆黑名单信息
     */
    @SaCheckPermission("closed:carBlack:edit")
    @Log(title = "车辆黑名单信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ClosedCarBlackBo bo) {
        return toAjax(closedCarBlackService.updateByBo(bo));
    }

    /**
     * 删除车辆黑名单信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("closed:carBlack:remove")
    @Log(title = "车辆黑名单信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(closedCarBlackService.deleteWithValidByIds(List.of(ids), true));
    }
}
