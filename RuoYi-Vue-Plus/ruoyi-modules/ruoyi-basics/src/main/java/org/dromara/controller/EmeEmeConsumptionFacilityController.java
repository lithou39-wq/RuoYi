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
import org.dromara.domain.vo.EmeEmeConsumptionFacilityVo;
import org.dromara.domain.bo.EmeEmeConsumptionFacilityBo;
import org.dromara.service.IEmeEmeConsumptionFacilityService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急消防设施
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeConsumptionFacility")
public class EmeEmeConsumptionFacilityController extends BaseController {

    private final IEmeEmeConsumptionFacilityService emeEmeConsumptionFacilityService;

    /**
     * 查询应急消防设施列表
     */
    @SaCheckPermission("eme:emeConsumptionFacility:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeConsumptionFacilityVo> list(EmeEmeConsumptionFacilityBo bo, PageQuery pageQuery) {
        return emeEmeConsumptionFacilityService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急消防设施列表
     */
    @SaCheckPermission("eme:emeConsumptionFacility:export")
    @Log(title = "应急消防设施", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeConsumptionFacilityBo bo, HttpServletResponse response) {
        List<EmeEmeConsumptionFacilityVo> list = emeEmeConsumptionFacilityService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急消防设施", EmeEmeConsumptionFacilityVo.class, response);
    }

    /**
     * 获取应急消防设施详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeConsumptionFacility:query")
    @GetMapping("/{id}")
    public R<EmeEmeConsumptionFacilityVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeConsumptionFacilityService.queryById(id));
    }

    /**
     * 新增应急消防设施
     */
    @SaCheckPermission("eme:emeConsumptionFacility:add")
    @Log(title = "应急消防设施", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeConsumptionFacilityBo bo) {
        return toAjax(emeEmeConsumptionFacilityService.insertByBo(bo));
    }

    /**
     * 修改应急消防设施
     */
    @SaCheckPermission("eme:emeConsumptionFacility:edit")
    @Log(title = "应急消防设施", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeConsumptionFacilityBo bo) {
        return toAjax(emeEmeConsumptionFacilityService.updateByBo(bo));
    }

    /**
     * 删除应急消防设施
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeConsumptionFacility:remove")
    @Log(title = "应急消防设施", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeConsumptionFacilityService.deleteWithValidByIds(List.of(ids), true));
    }
}
