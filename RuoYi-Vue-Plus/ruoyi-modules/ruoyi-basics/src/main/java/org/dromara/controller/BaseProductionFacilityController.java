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
import org.dromara.domain.vo.BaseProductionFacilityVo;
import org.dromara.domain.bo.BaseProductionFacilityBo;
import org.dromara.service.IBaseProductionFacilityService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 生产装置
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/productionFacility")
public class BaseProductionFacilityController extends BaseController {

    private final IBaseProductionFacilityService baseProductionFacilityService;

    /**
     * 查询生产装置列表
     */
    @SaCheckPermission("base:productionFacility:list")
    @GetMapping("/list")
    public TableDataInfo<BaseProductionFacilityVo> list(BaseProductionFacilityBo bo, PageQuery pageQuery) {
        return baseProductionFacilityService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询生产装置列表(不分页)
     */
    @SaCheckPermission("base:productionFacility:list")
    @GetMapping("/listAll")
    public R<List<BaseProductionFacilityVo>> listAll(BaseProductionFacilityBo bo) {
        return R.ok(baseProductionFacilityService.queryList(bo));
    }

    /**
     * 导出生产装置列表
     */
    @SaCheckPermission("base:productionFacility:export")
    @Log(title = "生产装置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseProductionFacilityBo bo, HttpServletResponse response) {
        List<BaseProductionFacilityVo> list = baseProductionFacilityService.queryList(bo);
        ExcelUtil.exportExcel(list, "生产装置", BaseProductionFacilityVo.class, response);
    }

    /**
     * 获取生产装置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:productionFacility:query")
    @GetMapping("/{id}")
    public R<BaseProductionFacilityVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseProductionFacilityService.queryById(id));
    }

    /**
     * 新增生产装置
     */
    @SaCheckPermission("base:productionFacility:add")
    @Log(title = "生产装置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseProductionFacilityBo bo) {
        return toAjax(baseProductionFacilityService.insertByBo(bo));
    }

    /**
     * 修改生产装置
     */
    @SaCheckPermission("base:productionFacility:edit")
    @Log(title = "生产装置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseProductionFacilityBo bo) {
        return toAjax(baseProductionFacilityService.updateByBo(bo));
    }

    /**
     * 删除生产装置
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:productionFacility:remove")
    @Log(title = "生产装置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseProductionFacilityService.deleteWithValidByIds(List.of(ids), true));
    }
}
