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
import org.dromara.domain.vo.EmeEmeMaterialVo;
import org.dromara.domain.bo.EmeEmeMaterialBo;
import org.dromara.service.IEmeEmeMaterialService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急物资信息
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeMaterial")
public class EmeEmeMaterialController extends BaseController {

    private final IEmeEmeMaterialService emeEmeMaterialService;

    /**
     * 查询应急物资信息列表
     */
    @SaCheckPermission("eme:emeMaterial:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeMaterialVo> list(EmeEmeMaterialBo bo, PageQuery pageQuery) {
        return emeEmeMaterialService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急物资信息列表
     */
    @SaCheckPermission("eme:emeMaterial:export")
    @Log(title = "应急物资信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeMaterialBo bo, HttpServletResponse response) {
        List<EmeEmeMaterialVo> list = emeEmeMaterialService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急物资信息", EmeEmeMaterialVo.class, response);
    }

    /**
     * 获取应急物资信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeMaterial:query")
    @GetMapping("/{id}")
    public R<EmeEmeMaterialVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeMaterialService.queryById(id));
    }

    /**
     * 新增应急物资信息
     */
    @SaCheckPermission("eme:emeMaterial:add")
    @Log(title = "应急物资信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeMaterialBo bo) {
        return toAjax(emeEmeMaterialService.insertByBo(bo));
    }

    /**
     * 修改应急物资信息
     */
    @SaCheckPermission("eme:emeMaterial:edit")
    @Log(title = "应急物资信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeMaterialBo bo) {
        return toAjax(emeEmeMaterialService.updateByBo(bo));
    }

    /**
     * 删除应急物资信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeMaterial:remove")
    @Log(title = "应急物资信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeMaterialService.deleteWithValidByIds(List.of(ids), true));
    }
}
