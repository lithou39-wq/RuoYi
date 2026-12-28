package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.domain.vo.EmeEmeWarehouseVo;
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
import org.dromara.domain.vo.PlsZoneInfoVo;
import org.dromara.domain.bo.PlsZoneInfoBo;
import org.dromara.service.IPlsZoneInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 区域边界信息
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/zoneInfo")
public class PlsZoneInfoController extends BaseController {

    private final IPlsZoneInfoService plsZoneInfoService;

    /**
     * 查询区域边界信息列表
     */
    @SaCheckPermission("pls:zoneInfo:list")
    @GetMapping("/list")
    public TableDataInfo<PlsZoneInfoVo> list(PlsZoneInfoBo bo, PageQuery pageQuery) {
        return plsZoneInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("pls:zoneInfo:list")
    @GetMapping("/listAll")
    public R<List<PlsZoneInfoVo>> listAll(PlsZoneInfoBo bo) {
        return R.ok(plsZoneInfoService.queryList(bo));
    }

    /**
     * 导出区域边界信息列表
     */
    @SaCheckPermission("pls:zoneInfo:export")
    @Log(title = "区域边界信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsZoneInfoBo bo, HttpServletResponse response) {
        List<PlsZoneInfoVo> list = plsZoneInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "区域边界信息", PlsZoneInfoVo.class, response);
    }

    /**
     * 获取区域边界信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:zoneInfo:query")
    @GetMapping("/{id}")
    public R<PlsZoneInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsZoneInfoService.queryById(id));
    }

    /**
     * 新增区域边界信息
     */
    @SaCheckPermission("pls:zoneInfo:add")
    @Log(title = "区域边界信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsZoneInfoBo bo) {
        return toAjax(plsZoneInfoService.insertByBo(bo));
    }

    /**
     * 修改区域边界信息
     */
    @SaCheckPermission("pls:zoneInfo:edit")
    @Log(title = "区域边界信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsZoneInfoBo bo) {
        return toAjax(plsZoneInfoService.updateByBo(bo));
    }

    /**
     * 删除区域边界信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:zoneInfo:remove")
    @Log(title = "区域边界信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsZoneInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
