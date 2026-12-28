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
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.service.ITiktTiktGasAnalysisService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 气体分析数据
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktGasAnalysis")
public class TiktTiktGasAnalysisController extends BaseController {

    private final ITiktTiktGasAnalysisService tiktTiktGasAnalysisService;

    /**
     * 查询气体分析数据列表
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktGasAnalysisVo> list(TiktTiktGasAnalysisBo bo, PageQuery pageQuery) {
        return tiktTiktGasAnalysisService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:list")
    @GetMapping("/listAll")
    public R<List<TiktTiktGasAnalysisVo>> listAll(TiktTiktGasAnalysisBo bo) {
        return R.ok(tiktTiktGasAnalysisService.queryList(bo));
    }

    /**
     * 导出气体分析数据列表
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:export")
    @Log(title = "气体分析数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktGasAnalysisBo bo, HttpServletResponse response) {
        List<TiktTiktGasAnalysisVo> list = tiktTiktGasAnalysisService.queryList(bo);
        ExcelUtil.exportExcel(list, "气体分析数据", TiktTiktGasAnalysisVo.class, response);
    }

    /**
     * 获取气体分析数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:query")
    @GetMapping("/{id}")
    public R<TiktTiktGasAnalysisVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktGasAnalysisService.queryById(id));
    }

    /**
     * 新增气体分析数据
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:add")
    @Log(title = "气体分析数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktGasAnalysisBo bo) {
        return toAjax(tiktTiktGasAnalysisService.insertByBo(bo));
    }

    /**
     * 批量新增体分析数据
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:add")
    @Log(title = "气体分析数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/batchAdd")
    public R<Boolean> batchAdd(@Validated(AddGroup.class) @RequestBody List<TiktTiktGasAnalysisBo> bo) {
        return R.ok(tiktTiktGasAnalysisService.batchAdd(bo));
    }

    /**
     * 修改气体分析数据
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:edit")
    @Log(title = "气体分析数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktGasAnalysisBo bo) {
        return toAjax(tiktTiktGasAnalysisService.updateByBo(bo));
    }

    /**
     * 删除气体分析数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktGasAnalysis:remove")
    @Log(title = "气体分析数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktGasAnalysisService.deleteWithValidByIds(List.of(ids), true));
    }
}
