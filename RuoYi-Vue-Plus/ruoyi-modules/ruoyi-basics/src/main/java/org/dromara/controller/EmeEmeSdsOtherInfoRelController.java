package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeSdsFeatureInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsFeatureInfoRelVo;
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
import org.dromara.domain.vo.EmeEmeSdsOtherInfoRelVo;
import org.dromara.domain.bo.EmeEmeSdsOtherInfoRelBo;
import org.dromara.service.IEmeEmeSdsOtherInfoRelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 危化品其他信息
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeSdsOtherInfoRel")
public class EmeEmeSdsOtherInfoRelController extends BaseController {

    private final IEmeEmeSdsOtherInfoRelService emeEmeSdsOtherInfoRelService;

    /**
     * 查询危化品其他信息列表
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeSdsOtherInfoRelVo> list(EmeEmeSdsOtherInfoRelBo bo, PageQuery pageQuery) {
        return emeEmeSdsOtherInfoRelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeSdsOtherInfoRelVo>> listAll(EmeEmeSdsOtherInfoRelBo bo) {
        return R.ok(emeEmeSdsOtherInfoRelService.queryList(bo));
    }

    /**
     * 导出危化品其他信息列表
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:export")
    @Log(title = "危化品其他信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeSdsOtherInfoRelBo bo, HttpServletResponse response) {
        List<EmeEmeSdsOtherInfoRelVo> list = emeEmeSdsOtherInfoRelService.queryList(bo);
        ExcelUtil.exportExcel(list, "危化品其他信息", EmeEmeSdsOtherInfoRelVo.class, response);
    }

    /**
     * 获取危化品其他信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:query")
    @GetMapping("/{id}")
    public R<EmeEmeSdsOtherInfoRelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeSdsOtherInfoRelService.queryById(id));
    }

    /**
     * 新增危化品其他信息
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:add")
    @Log(title = "危化品其他信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeSdsOtherInfoRelBo bo) {
        return toAjax(emeEmeSdsOtherInfoRelService.insertByBo(bo));
    }

    /**
     * 修改危化品其他信息
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:edit")
    @Log(title = "危化品其他信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeSdsOtherInfoRelBo bo) {
        return toAjax(emeEmeSdsOtherInfoRelService.updateByBo(bo));
    }

    /**
     * 删除危化品其他信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeSdsOtherInfoRel:remove")
    @Log(title = "危化品其他信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeSdsOtherInfoRelService.deleteWithValidByIds(List.of(ids), true));
    }
}
