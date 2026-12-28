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
import org.dromara.domain.vo.PrevRiskUnitVo;
import org.dromara.domain.bo.PrevRiskUnitBo;
import org.dromara.service.IPrevRiskUnitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险分析单元
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskUnit")
public class PrevRiskUnitController extends BaseController {

    private final IPrevRiskUnitService prevRiskUnitService;

    /**
     * 查询风险分析单元列表
     */
    @SaCheckPermission("prev:riskUnit:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskUnitVo> list(PrevRiskUnitBo bo, PageQuery pageQuery) {
        return prevRiskUnitService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询风险分析单元列表(不分页)
     */
    @SaCheckPermission("prev:riskUnit:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskUnitVo>> listAll(PrevRiskUnitBo bo) {
        return R.ok(prevRiskUnitService.queryList(bo));
    }

    /**
     * 导出风险分析单元列表
     */
    @SaCheckPermission("prev:riskUnit:export")
    @Log(title = "风险分析单元", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskUnitBo bo, HttpServletResponse response) {
        List<PrevRiskUnitVo> list = prevRiskUnitService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险分析单元", PrevRiskUnitVo.class, response);
    }

    /**
     * 获取风险分析单元详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskUnit:query")
    @GetMapping("/{id}")
    public R<PrevRiskUnitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskUnitService.queryById(id));
    }

    /**
     * 新增风险分析单元
     */
    @SaCheckPermission("prev:riskUnit:add")
    @Log(title = "风险分析单元", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskUnitBo bo) {
        return toAjax(prevRiskUnitService.insertByBo(bo));
    }

    /**
     * 修改风险分析单元
     */
    @SaCheckPermission("prev:riskUnit:edit")
    @Log(title = "风险分析单元", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskUnitBo bo) {
        return toAjax(prevRiskUnitService.updateByBo(bo));
    }

    /**
     * 删除风险分析单元
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskUnit:remove")
    @Log(title = "风险分析单元", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskUnitService.deleteWithValidByIds(List.of(ids), true));
    }
}
