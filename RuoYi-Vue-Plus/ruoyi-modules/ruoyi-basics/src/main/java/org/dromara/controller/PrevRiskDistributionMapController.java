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
import org.dromara.domain.vo.PrevRiskDistributionMapVo;
import org.dromara.domain.bo.PrevRiskDistributionMapBo;
import org.dromara.service.IPrevRiskDistributionMapService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险分布图
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskDistributionMap")
public class PrevRiskDistributionMapController extends BaseController {

    private final IPrevRiskDistributionMapService prevRiskDistributionMapService;

    /**
     * 查询风险分布图列表
     */
    @SaCheckPermission("prev:riskDistributionMap:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskDistributionMapVo> list(PrevRiskDistributionMapBo bo, PageQuery pageQuery) {
        return prevRiskDistributionMapService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出风险分布图列表
     */
    @SaCheckPermission("prev:riskDistributionMap:export")
    @Log(title = "风险分布图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskDistributionMapBo bo, HttpServletResponse response) {
        List<PrevRiskDistributionMapVo> list = prevRiskDistributionMapService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险分布图", PrevRiskDistributionMapVo.class, response);
    }

    /**
     * 获取风险分布图详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskDistributionMap:query")
    @GetMapping("/{id}")
    public R<PrevRiskDistributionMapVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskDistributionMapService.queryById(id));
    }

    /**
     * 新增风险分布图
     */
    @SaCheckPermission("prev:riskDistributionMap:add")
    @Log(title = "风险分布图", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskDistributionMapBo bo) {
        return toAjax(prevRiskDistributionMapService.insertByBo(bo));
    }

    /**
     * 修改风险分布图
     */
    @SaCheckPermission("prev:riskDistributionMap:edit")
    @Log(title = "风险分布图", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskDistributionMapBo bo) {
        return toAjax(prevRiskDistributionMapService.updateByBo(bo));
    }

    /**
     * 删除风险分布图
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskDistributionMap:remove")
    @Log(title = "风险分布图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskDistributionMapService.deleteWithValidByIds(List.of(ids), true));
    }
}
