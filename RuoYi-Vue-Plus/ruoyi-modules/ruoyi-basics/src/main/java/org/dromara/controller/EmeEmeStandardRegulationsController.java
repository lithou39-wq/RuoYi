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
import org.dromara.domain.vo.EmeEmeStandardRegulationsVo;
import org.dromara.domain.bo.EmeEmeStandardRegulationsBo;
import org.dromara.service.IEmeEmeStandardRegulationsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 规章制度
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeStandardRegulations")
public class EmeEmeStandardRegulationsController extends BaseController {

    private final IEmeEmeStandardRegulationsService emeEmeStandardRegulationsService;

    /**
     * 查询规章制度列表
     */
    @SaCheckPermission("eme:emeStandardRegulations:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeStandardRegulationsVo> list(EmeEmeStandardRegulationsBo bo, PageQuery pageQuery) {
        return emeEmeStandardRegulationsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出规章制度列表
     */
    @SaCheckPermission("eme:emeStandardRegulations:export")
    @Log(title = "规章制度", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeStandardRegulationsBo bo, HttpServletResponse response) {
        List<EmeEmeStandardRegulationsVo> list = emeEmeStandardRegulationsService.queryList(bo);
        ExcelUtil.exportExcel(list, "规章制度", EmeEmeStandardRegulationsVo.class, response);
    }

    /**
     * 获取规章制度详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeStandardRegulations:query")
    @GetMapping("/{id}")
    public R<EmeEmeStandardRegulationsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeStandardRegulationsService.queryById(id));
    }

    /**
     * 新增规章制度
     */
    @SaCheckPermission("eme:emeStandardRegulations:add")
    @Log(title = "规章制度", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeStandardRegulationsBo bo) {
        return toAjax(emeEmeStandardRegulationsService.insertByBo(bo));
    }

    /**
     * 修改规章制度
     */
    @SaCheckPermission("eme:emeStandardRegulations:edit")
    @Log(title = "规章制度", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeStandardRegulationsBo bo) {
        return toAjax(emeEmeStandardRegulationsService.updateByBo(bo));
    }

    /**
     * 删除规章制度
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeStandardRegulations:remove")
    @Log(title = "规章制度", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeStandardRegulationsService.deleteWithValidByIds(List.of(ids), true));
    }
}
