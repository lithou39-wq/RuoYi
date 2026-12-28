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
import org.dromara.domain.vo.UtilitiesStatisticsVo;
import org.dromara.domain.bo.UtilitiesStatisticsBo;
import org.dromara.service.IUtilitiesStatisticsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公用工程汇总统计数据
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/utilities/statistics")
public class UtilitiesStatisticsController extends BaseController {

    private final IUtilitiesStatisticsService utilitiesStatisticsService;

    /**
     * 查询公用工程汇总统计数据列表
     */
    @SaCheckPermission("utilities:statistics:list")
    @GetMapping("/list")
    public TableDataInfo<UtilitiesStatisticsVo> list(UtilitiesStatisticsBo bo, PageQuery pageQuery) {
        return utilitiesStatisticsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公用工程汇总统计数据列表
     */
    @SaCheckPermission("utilities:statistics:export")
    @Log(title = "公用工程汇总统计数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UtilitiesStatisticsBo bo, HttpServletResponse response) {
        List<UtilitiesStatisticsVo> list = utilitiesStatisticsService.queryList(bo);
        ExcelUtil.exportExcel(list, "公用工程汇总统计数据", UtilitiesStatisticsVo.class, response);
    }

    /**
     * 获取公用工程汇总统计数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("utilities:statistics:query")
    @GetMapping("/{id}")
    public R<UtilitiesStatisticsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(utilitiesStatisticsService.queryById(id));
    }

    /**
     * 新增公用工程汇总统计数据
     */
    @SaCheckPermission("utilities:statistics:add")
    @Log(title = "公用工程汇总统计数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UtilitiesStatisticsBo bo) {
        return toAjax(utilitiesStatisticsService.insertByBo(bo));
    }

    /**
     * 修改公用工程汇总统计数据
     */
    @SaCheckPermission("utilities:statistics:edit")
    @Log(title = "公用工程汇总统计数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UtilitiesStatisticsBo bo) {
        return toAjax(utilitiesStatisticsService.updateByBo(bo));
    }

    /**
     * 删除公用工程汇总统计数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("utilities:statistics:remove")
    @Log(title = "公用工程汇总统计数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(utilitiesStatisticsService.deleteWithValidByIds(List.of(ids), true));
    }
}
