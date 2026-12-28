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
import org.dromara.domain.vo.BaseDeviceMaintenanceInfoVo;
import org.dromara.domain.bo.BaseDeviceMaintenanceInfoBo;
import org.dromara.service.IBaseDeviceMaintenanceInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 装置大检修备案信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/deviceMaintenanceInfo")
public class BaseDeviceMaintenanceInfoController extends BaseController {

    private final IBaseDeviceMaintenanceInfoService baseDeviceMaintenanceInfoService;

    /**
     * 查询装置大检修备案信息列表
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDeviceMaintenanceInfoVo> list(BaseDeviceMaintenanceInfoBo bo, PageQuery pageQuery) {
        return baseDeviceMaintenanceInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询装置大检修备案信息列表(不分页)
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:list")
    @GetMapping("/listAll")
    public R<List<BaseDeviceMaintenanceInfoVo>> listAll(BaseDeviceMaintenanceInfoBo bo) {
        return R.ok(baseDeviceMaintenanceInfoService.queryList(bo));
    }

    /**
     * 导出装置大检修备案信息列表
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:export")
    @Log(title = "装置大检修备案信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDeviceMaintenanceInfoBo bo, HttpServletResponse response) {
        List<BaseDeviceMaintenanceInfoVo> list = baseDeviceMaintenanceInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "装置大检修备案信息", BaseDeviceMaintenanceInfoVo.class, response);
    }

    /**
     * 获取装置大检修备案信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:query")
    @GetMapping("/{id}")
    public R<BaseDeviceMaintenanceInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDeviceMaintenanceInfoService.queryById(id));
    }

    /**
     * 新增装置大检修备案信息
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:add")
    @Log(title = "装置大检修备案信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDeviceMaintenanceInfoBo bo) {
        return toAjax(baseDeviceMaintenanceInfoService.insertByBo(bo));
    }

    /**
     * 修改装置大检修备案信息
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:edit")
    @Log(title = "装置大检修备案信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDeviceMaintenanceInfoBo bo) {
        return toAjax(baseDeviceMaintenanceInfoService.updateByBo(bo));
    }

    /**
     * 删除装置大检修备案信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:deviceMaintenanceInfo:remove")
    @Log(title = "装置大检修备案信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDeviceMaintenanceInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
