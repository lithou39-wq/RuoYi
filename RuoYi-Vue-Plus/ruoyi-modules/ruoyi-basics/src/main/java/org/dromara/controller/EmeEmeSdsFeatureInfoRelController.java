package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeSdsBaseInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsBaseInfoRelVo;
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
import org.dromara.domain.vo.EmeEmeSdsFeatureInfoRelVo;
import org.dromara.domain.bo.EmeEmeSdsFeatureInfoRelBo;
import org.dromara.service.IEmeEmeSdsFeatureInfoRelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 危化品特性信息
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeSdsFeatureInfoRel")
public class EmeEmeSdsFeatureInfoRelController extends BaseController {

    private final IEmeEmeSdsFeatureInfoRelService emeEmeSdsFeatureInfoRelService;

    /**
     * 查询危化品特性信息列表
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeSdsFeatureInfoRelVo> list(EmeEmeSdsFeatureInfoRelBo bo, PageQuery pageQuery) {
        return emeEmeSdsFeatureInfoRelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeSdsFeatureInfoRelVo>> listAll(EmeEmeSdsFeatureInfoRelBo bo) {
        return R.ok(emeEmeSdsFeatureInfoRelService.queryList(bo));
    }

    /**
     * 导出危化品特性信息列表
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:export")
    @Log(title = "危化品特性信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeSdsFeatureInfoRelBo bo, HttpServletResponse response) {
        List<EmeEmeSdsFeatureInfoRelVo> list = emeEmeSdsFeatureInfoRelService.queryList(bo);
        ExcelUtil.exportExcel(list, "危化品特性信息", EmeEmeSdsFeatureInfoRelVo.class, response);
    }

    /**
     * 获取危化品特性信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:query")
    @GetMapping("/{id}")
    public R<EmeEmeSdsFeatureInfoRelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeSdsFeatureInfoRelService.queryById(id));
    }

    /**
     * 新增危化品特性信息
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:add")
    @Log(title = "危化品特性信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeSdsFeatureInfoRelBo bo) {
        return toAjax(emeEmeSdsFeatureInfoRelService.insertByBo(bo));
    }

    /**
     * 修改危化品特性信息
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:edit")
    @Log(title = "危化品特性信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeSdsFeatureInfoRelBo bo) {
        return toAjax(emeEmeSdsFeatureInfoRelService.updateByBo(bo));
    }

    /**
     * 删除危化品特性信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeSdsFeatureInfoRel:remove")
    @Log(title = "危化品特性信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeSdsFeatureInfoRelService.deleteWithValidByIds(List.of(ids), true));
    }
}
