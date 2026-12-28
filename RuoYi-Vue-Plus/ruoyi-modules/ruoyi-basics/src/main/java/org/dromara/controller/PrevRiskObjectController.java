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
import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.domain.bo.PrevRiskObjectBo;
import org.dromara.service.IPrevRiskObjectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险分析对象
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskObject")
public class PrevRiskObjectController extends BaseController {

    private final IPrevRiskObjectService prevRiskObjectService;

    /**
     * 查询风险分析对象列表
     */
    @SaCheckPermission("prev:riskObject:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskObjectVo> list(PrevRiskObjectBo bo, PageQuery pageQuery) {
        return prevRiskObjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询风险分析对象列表(不分页)
     */
    @SaCheckPermission("prev:riskObject:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskObjectVo>> listAll(PrevRiskObjectBo bo) {
        return R.ok(prevRiskObjectService.queryList(bo));
    }

    /**
     * 导出风险分析对象列表
     */
    @SaCheckPermission("prev:riskObject:export")
    @Log(title = "风险分析对象", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskObjectBo bo, HttpServletResponse response) {
        List<PrevRiskObjectVo> list = prevRiskObjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险分析对象", PrevRiskObjectVo.class, response);
    }

    /**
     * 获取风险分析对象详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskObject:query")
    @GetMapping("/{id}")
    public R<PrevRiskObjectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskObjectService.queryById(id));
    }

    /**
     * 新增风险分析对象
     */
    @SaCheckPermission("prev:riskObject:add")
    @Log(title = "风险分析对象", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskObjectBo bo) {
        return toAjax(prevRiskObjectService.insertByBo(bo));
    }

    /**
     * 修改风险分析对象
     */
    @SaCheckPermission("prev:riskObject:edit")
    @Log(title = "风险分析对象", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskObjectBo bo) {
        return toAjax(prevRiskObjectService.updateByBo(bo));
    }

    /**
     * 删除风险分析对象
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskObject:remove")
    @Log(title = "风险分析对象", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskObjectService.deleteWithValidByIds(List.of(ids), true));
    }
}
