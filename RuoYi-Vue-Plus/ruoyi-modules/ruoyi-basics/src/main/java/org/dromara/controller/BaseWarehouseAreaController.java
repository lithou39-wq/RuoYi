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
import org.dromara.domain.vo.BaseWarehouseAreaVo;
import org.dromara.domain.bo.BaseWarehouseAreaBo;
import org.dromara.service.IBaseWarehouseAreaService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 库区
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/warehouseArea")
public class BaseWarehouseAreaController extends BaseController {

    private final IBaseWarehouseAreaService baseWarehouseAreaService;

    /**
     * 查询库区列表
     */
    @SaCheckPermission("base:warehouseArea:list")
    @GetMapping("/list")
    public TableDataInfo<BaseWarehouseAreaVo> list(BaseWarehouseAreaBo bo, PageQuery pageQuery) {
        return baseWarehouseAreaService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询库区列表(不分页)
     */
    @SaCheckPermission("base:warehouseArea:list")
    @GetMapping("/listAll")
    public R<List<BaseWarehouseAreaVo>> listAll(BaseWarehouseAreaBo bo) {
        return R.ok(baseWarehouseAreaService.queryList(bo));
    }

    /**
     * 导出库区列表
     */
    @SaCheckPermission("base:warehouseArea:export")
    @Log(title = "库区", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseWarehouseAreaBo bo, HttpServletResponse response) {
        List<BaseWarehouseAreaVo> list = baseWarehouseAreaService.queryList(bo);
        ExcelUtil.exportExcel(list, "库区", BaseWarehouseAreaVo.class, response);
    }

    /**
     * 获取库区详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:warehouseArea:query")
    @GetMapping("/{id}")
    public R<BaseWarehouseAreaVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseWarehouseAreaService.queryById(id));
    }

    /**
     * 新增库区
     */
    @SaCheckPermission("base:warehouseArea:add")
    @Log(title = "库区", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseWarehouseAreaBo bo) {
        return toAjax(baseWarehouseAreaService.insertByBo(bo));
    }

    /**
     * 修改库区
     */
    @SaCheckPermission("base:warehouseArea:edit")
    @Log(title = "库区", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseWarehouseAreaBo bo) {
        return toAjax(baseWarehouseAreaService.updateByBo(bo));
    }

    /**
     * 删除库区
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:warehouseArea:remove")
    @Log(title = "库区", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseWarehouseAreaService.deleteWithValidByIds(List.of(ids), true));
    }
}
