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
import org.dromara.domain.vo.BaseWarehouseVo;
import org.dromara.domain.bo.BaseWarehouseBo;
import org.dromara.service.IBaseWarehouseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 仓库
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/warehouse")
public class BaseWarehouseController extends BaseController {

    private final IBaseWarehouseService baseWarehouseService;

    /**
     * 查询仓库列表
     */
    @SaCheckPermission("base:warehouse:list")
    @GetMapping("/list")
    public TableDataInfo<BaseWarehouseVo> list(BaseWarehouseBo bo, PageQuery pageQuery) {
        return baseWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询仓库列表(不分页)
     */
    @SaCheckPermission("base:warehouse:list")
    @GetMapping("/listAll")
    public R<List<BaseWarehouseVo>> listAll(BaseWarehouseBo bo) {
        return R.ok(baseWarehouseService.queryList(bo));
    }

    /**
     * 导出仓库列表
     */
    @SaCheckPermission("base:warehouse:export")
    @Log(title = "仓库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseWarehouseBo bo, HttpServletResponse response) {
        List<BaseWarehouseVo> list = baseWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "仓库", BaseWarehouseVo.class, response);
    }

    /**
     * 获取仓库详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:warehouse:query")
    @GetMapping("/{id}")
    public R<BaseWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseWarehouseService.queryById(id));
    }

    /**
     * 新增仓库
     */
    @SaCheckPermission("base:warehouse:add")
    @Log(title = "仓库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseWarehouseBo bo) {
        return toAjax(baseWarehouseService.insertByBo(bo));
    }

    /**
     * 修改仓库
     */
    @SaCheckPermission("base:warehouse:edit")
    @Log(title = "仓库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseWarehouseBo bo) {
        return toAjax(baseWarehouseService.updateByBo(bo));
    }

    /**
     * 删除仓库
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:warehouse:remove")
    @Log(title = "仓库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseWarehouseService.deleteWithValidByIds(List.of(ids), true));
    }
}
