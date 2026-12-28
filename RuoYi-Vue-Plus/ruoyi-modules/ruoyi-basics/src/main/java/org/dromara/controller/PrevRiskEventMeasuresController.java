package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.service.impl.PrevRiskEventServiceImpl;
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
import org.dromara.domain.vo.PrevRiskEventMeasuresVo;
import org.dromara.domain.bo.PrevRiskEventMeasuresBo;
import org.dromara.service.IPrevRiskEventMeasuresService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险管控措施数据
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskEventMeasures")
public class PrevRiskEventMeasuresController extends BaseController {

    private final IPrevRiskEventMeasuresService prevRiskEventMeasuresService;

    /**
     * 查询风险管控措施数据列表
     */
    @SaCheckPermission("prev:riskEventMeasures:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskEventMeasuresVo> list(PrevRiskEventMeasuresBo bo, PageQuery pageQuery) {
        return prevRiskEventMeasuresService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询风险管控措施数据列表(不分页)
     */
    @SaCheckPermission("prev:riskEventMeasures:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskEventMeasuresVo>> listAll(PrevRiskEventMeasuresBo bo) {
        return R.ok(prevRiskEventMeasuresService.queryList(bo));
    }

    /**
     * 导出风险管控措施数据列表
     */
    @SaCheckPermission("prev:riskEventMeasures:export")
    @Log(title = "风险管控措施数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskEventMeasuresBo bo, HttpServletResponse response) {
        List<PrevRiskEventMeasuresVo> list = prevRiskEventMeasuresService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险管控措施数据", PrevRiskEventMeasuresVo.class, response);
    }

    /**
     * 获取风险管控措施数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskEventMeasures:query")
    @GetMapping("/{id}")
    public R<PrevRiskEventMeasuresVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskEventMeasuresService.queryById(id));
    }

    /**
     * 新增风险管控措施数据
     */
    @SaCheckPermission("prev:riskEventMeasures:add")
    @Log(title = "风险管控措施数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskEventMeasuresBo bo) {
        return toAjax(prevRiskEventMeasuresService.insertByBo(bo));
    }

    /**
     * 修改风险管控措施数据
     */
    @SaCheckPermission("prev:riskEventMeasures:edit")
    @Log(title = "风险管控措施数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskEventMeasuresBo bo) {
        return toAjax(prevRiskEventMeasuresService.updateByBo(bo));
    }

    /**
     * 删除风险管控措施数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskEventMeasures:remove")
    @Log(title = "风险管控措施数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskEventMeasuresService.deleteWithValidByIds(List.of(ids), true));
    }
}
