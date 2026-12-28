package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeSdsBo;
import org.dromara.domain.vo.EmeEmeSdsVo;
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
import org.dromara.domain.vo.EmeEmePlanInfoVo;
import org.dromara.domain.bo.EmeEmePlanInfoBo;
import org.dromara.service.IEmeEmePlanInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急预案管理
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emePlanInfo")
public class EmeEmePlanInfoController extends BaseController {

    private final IEmeEmePlanInfoService emeEmePlanInfoService;

    /**
     * 查询应急预案管理列表
     */
    @SaCheckPermission("eme:emePlanInfo:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmePlanInfoVo> list(EmeEmePlanInfoBo bo, PageQuery pageQuery) {
        return emeEmePlanInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emePlanInfo:list")
    @GetMapping("/listAll")
    public R<List<EmeEmePlanInfoVo>> listAll(EmeEmePlanInfoBo bo) {
        return R.ok(emeEmePlanInfoService.queryList(bo));
    }

    /**
     * 导出应急预案管理列表
     */
    @SaCheckPermission("eme:emePlanInfo:export")
    @Log(title = "应急预案管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmePlanInfoBo bo, HttpServletResponse response) {
        List<EmeEmePlanInfoVo> list = emeEmePlanInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急预案管理", EmeEmePlanInfoVo.class, response);
    }

    /**
     * 获取应急预案管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emePlanInfo:query")
    @GetMapping("/{id}")
    public R<EmeEmePlanInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmePlanInfoService.queryById(id));
    }

    /**
     * 新增应急预案管理
     */
    @SaCheckPermission("eme:emePlanInfo:add")
    @Log(title = "应急预案管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmePlanInfoBo bo) {
        return toAjax(emeEmePlanInfoService.insertByBo(bo));
    }

    /**
     * 修改应急预案管理
     */
    @SaCheckPermission("eme:emePlanInfo:edit")
    @Log(title = "应急预案管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmePlanInfoBo bo) {
        return toAjax(emeEmePlanInfoService.updateByBo(bo));
    }

    /**
     * 删除应急预案管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emePlanInfo:remove")
    @Log(title = "应急预案管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmePlanInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
