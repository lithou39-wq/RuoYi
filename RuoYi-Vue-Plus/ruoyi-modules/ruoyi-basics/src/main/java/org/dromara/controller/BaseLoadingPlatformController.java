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
import org.dromara.domain.vo.BaseLoadingPlatformVo;
import org.dromara.domain.bo.BaseLoadingPlatformBo;
import org.dromara.service.IBaseLoadingPlatformService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 装卸台信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/loadingPlatform")
public class BaseLoadingPlatformController extends BaseController {

    private final IBaseLoadingPlatformService baseLoadingPlatformService;

    /**
     * 查询装卸台信息列表
     */
    @SaCheckPermission("base:loadingPlatform:list")
    @GetMapping("/list")
    public TableDataInfo<BaseLoadingPlatformVo> list(BaseLoadingPlatformBo bo, PageQuery pageQuery) {
        return baseLoadingPlatformService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询装卸台信息列表(不分页)
     */
    @SaCheckPermission("base:loadingPlatform:list")
    @GetMapping("/listAll")
    public R<List<BaseLoadingPlatformVo>> listAll(BaseLoadingPlatformBo bo) {
        return R.ok(baseLoadingPlatformService.queryList(bo));
    }

    /**
     * 导出装卸台信息列表
     */
    @SaCheckPermission("base:loadingPlatform:export")
    @Log(title = "装卸台信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseLoadingPlatformBo bo, HttpServletResponse response) {
        List<BaseLoadingPlatformVo> list = baseLoadingPlatformService.queryList(bo);
        ExcelUtil.exportExcel(list, "装卸台信息", BaseLoadingPlatformVo.class, response);
    }

    /**
     * 获取装卸台信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:loadingPlatform:query")
    @GetMapping("/{id}")
    public R<BaseLoadingPlatformVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseLoadingPlatformService.queryById(id));
    }

    /**
     * 新增装卸台信息
     */
    @SaCheckPermission("base:loadingPlatform:add")
    @Log(title = "装卸台信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseLoadingPlatformBo bo) {
        return toAjax(baseLoadingPlatformService.insertByBo(bo));
    }

    /**
     * 修改装卸台信息
     */
    @SaCheckPermission("base:loadingPlatform:edit")
    @Log(title = "装卸台信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseLoadingPlatformBo bo) {
        return toAjax(baseLoadingPlatformService.updateByBo(bo));
    }

    /**
     * 删除装卸台信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:loadingPlatform:remove")
    @Log(title = "装卸台信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseLoadingPlatformService.deleteWithValidByIds(List.of(ids), true));
    }
}
