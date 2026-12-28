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
import org.dromara.domain.vo.BaseDeviceStartStopInfoVo;
import org.dromara.domain.bo.BaseDeviceStartStopInfoBo;
import org.dromara.service.IBaseDeviceStartStopInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 装置开停车管理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/deviceStartStopInfo")
public class BaseDeviceStartStopInfoController extends BaseController {

    private final IBaseDeviceStartStopInfoService baseDeviceStartStopInfoService;

    /**
     * 查询装置开停车管理列表
     */
    @SaCheckPermission("base:deviceStartStopInfo:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDeviceStartStopInfoVo> list(BaseDeviceStartStopInfoBo bo, PageQuery pageQuery) {
        return baseDeviceStartStopInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询装置开停车管理列表(不分页)
     */
    @SaCheckPermission("base:deviceStartStopInfo:list")
    @GetMapping("/listAll")
    public R<List<BaseDeviceStartStopInfoVo>> listAll(BaseDeviceStartStopInfoBo bo) {
        return R.ok(baseDeviceStartStopInfoService.queryList(bo));
    }

    /**
     * 导出装置开停车管理列表
     */
    @SaCheckPermission("base:deviceStartStopInfo:export")
    @Log(title = "装置开停车管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDeviceStartStopInfoBo bo, HttpServletResponse response) {
        List<BaseDeviceStartStopInfoVo> list = baseDeviceStartStopInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "装置开停车管理", BaseDeviceStartStopInfoVo.class, response);
    }

    /**
     * 获取装置开停车管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:deviceStartStopInfo:query")
    @GetMapping("/{id}")
    public R<BaseDeviceStartStopInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDeviceStartStopInfoService.queryById(id));
    }

    /**
     * 新增装置开停车管理
     */
    @SaCheckPermission("base:deviceStartStopInfo:add")
    @Log(title = "装置开停车管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDeviceStartStopInfoBo bo) {
        return toAjax(baseDeviceStartStopInfoService.insertByBo(bo));
    }

    /**
     * 修改装置开停车管理
     */
    @SaCheckPermission("base:deviceStartStopInfo:edit")
    @Log(title = "装置开停车管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDeviceStartStopInfoBo bo) {
        return toAjax(baseDeviceStartStopInfoService.updateByBo(bo));
    }

    /**
     * 删除装置开停车管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:deviceStartStopInfo:remove")
    @Log(title = "装置开停车管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDeviceStartStopInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
