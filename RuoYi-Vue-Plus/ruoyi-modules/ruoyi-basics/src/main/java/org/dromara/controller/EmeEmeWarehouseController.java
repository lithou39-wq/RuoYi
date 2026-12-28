package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.BaseWarehouseBo;
import org.dromara.domain.vo.BaseWarehouseVo;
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
import org.dromara.domain.vo.EmeEmeWarehouseVo;
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.service.IEmeEmeWarehouseService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急物资仓库
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeWarehouse")
public class EmeEmeWarehouseController extends BaseController {

    private final IEmeEmeWarehouseService emeEmeWarehouseService;

    /**
     * 查询应急物资仓库列表
     */
    @SaCheckPermission("eme:emeWarehouse:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeWarehouseVo> list(EmeEmeWarehouseBo bo, PageQuery pageQuery) {
        return emeEmeWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeWarehouse:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeWarehouseVo>> listAll(EmeEmeWarehouseBo bo) {
        return R.ok(emeEmeWarehouseService.queryList(bo));
    }

    /**
     * 导出应急物资仓库列表
     */
    @SaCheckPermission("eme:emeWarehouse:export")
    @Log(title = "应急物资仓库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeWarehouseBo bo, HttpServletResponse response) {
        List<EmeEmeWarehouseVo> list = emeEmeWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急物资仓库", EmeEmeWarehouseVo.class, response);
    }

    /**
     * 获取应急物资仓库详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeWarehouse:query")
    @GetMapping("/{id}")
    public R<EmeEmeWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeWarehouseService.queryById(id));
    }

    /**
     * 新增应急物资仓库
     */
    @SaCheckPermission("eme:emeWarehouse:add")
    @Log(title = "应急物资仓库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeWarehouseBo bo) {
        return toAjax(emeEmeWarehouseService.insertByBo(bo));
    }

    /**
     * 修改应急物资仓库
     */
    @SaCheckPermission("eme:emeWarehouse:edit")
    @Log(title = "应急物资仓库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeWarehouseBo bo) {
        return toAjax(emeEmeWarehouseService.updateByBo(bo));
    }

    /**
     * 删除应急物资仓库
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeWarehouse:remove")
    @Log(title = "应急物资仓库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeWarehouseService.deleteWithValidByIds(List.of(ids), true));
    }
}
