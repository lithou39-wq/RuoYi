package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeTeamBo;
import org.dromara.domain.vo.EmeEmeTeamVo;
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
import org.dromara.domain.vo.EmeEmeSdsBaseInfoRelVo;
import org.dromara.domain.bo.EmeEmeSdsBaseInfoRelBo;
import org.dromara.service.IEmeEmeSdsBaseInfoRelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 危化品基础信息
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeSdsBaseInfoRel")
public class EmeEmeSdsBaseInfoRelController extends BaseController {

    private final IEmeEmeSdsBaseInfoRelService emeEmeSdsBaseInfoRelService;

    /**
     * 查询危化品基础信息列表
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeSdsBaseInfoRelVo> list(EmeEmeSdsBaseInfoRelBo bo, PageQuery pageQuery) {
        return emeEmeSdsBaseInfoRelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeSdsBaseInfoRelVo>> listAll(EmeEmeSdsBaseInfoRelBo bo) {
        return R.ok(emeEmeSdsBaseInfoRelService.queryList(bo));
    }


    /**
     * 导出危化品基础信息列表
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:export")
    @Log(title = "危化品基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeSdsBaseInfoRelBo bo, HttpServletResponse response) {
        List<EmeEmeSdsBaseInfoRelVo> list = emeEmeSdsBaseInfoRelService.queryList(bo);
        ExcelUtil.exportExcel(list, "危化品基础信息", EmeEmeSdsBaseInfoRelVo.class, response);
    }

    /**
     * 获取危化品基础信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:query")
    @GetMapping("/{id}")
    public R<EmeEmeSdsBaseInfoRelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeSdsBaseInfoRelService.queryById(id));
    }

    /**
     * 新增危化品基础信息
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:add")
    @Log(title = "危化品基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeSdsBaseInfoRelBo bo) {
        return toAjax(emeEmeSdsBaseInfoRelService.insertByBo(bo));
    }

    /**
     * 修改危化品基础信息
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:edit")
    @Log(title = "危化品基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeSdsBaseInfoRelBo bo) {
        return toAjax(emeEmeSdsBaseInfoRelService.updateByBo(bo));
    }

    /**
     * 删除危化品基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeSdsBaseInfoRel:remove")
    @Log(title = "危化品基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeSdsBaseInfoRelService.deleteWithValidByIds(List.of(ids), true));
    }
}
