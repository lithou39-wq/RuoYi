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
import org.dromara.domain.vo.PrevOperationEffectVo;
import org.dromara.domain.bo.PrevOperationEffectBo;
import org.dromara.service.IPrevOperationEffectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 双重预防机制运行效果得分
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/operationEffect")
public class PrevOperationEffectController extends BaseController {

    private final IPrevOperationEffectService prevOperationEffectService;

    /**
     * 获取非定时的、实时的前端大屏统计数据 (风险管控清单、隐患治理、隐患趋势等部分)
     */
    @GetMapping("/realTimeDashboard")
    public R<org.dromara.domain.vo.DashboardOperationVo> realTimeDashboard(@RequestParam String tenantId) {
        return R.ok(prevOperationEffectService.getRealTimeDashboard(tenantId));
    }

    /**
     * 查询双重预防机制运行效果得分列表
     */
    @SaCheckPermission("prev:operationEffect:list")
    @GetMapping("/list")
    public TableDataInfo<PrevOperationEffectVo> list(PrevOperationEffectBo bo, PageQuery pageQuery) {
        return prevOperationEffectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出双重预防机制运行效果得分列表
     */
    @SaCheckPermission("prev:operationEffect:export")
    @Log(title = "双重预防机制运行效果得分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevOperationEffectBo bo, HttpServletResponse response) {
        List<PrevOperationEffectVo> list = prevOperationEffectService.queryList(bo);
        ExcelUtil.exportExcel(list, "双重预防机制运行效果得分", PrevOperationEffectVo.class, response);
    }

    /**
     * 获取双重预防机制运行效果得分详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:operationEffect:query")
    @GetMapping("/{id}")
    public R<PrevOperationEffectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevOperationEffectService.queryById(id));
    }

    /**
     * 新增双重预防机制运行效果得分
     */
    @SaCheckPermission("prev:operationEffect:add")
    @Log(title = "双重预防机制运行效果得分", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevOperationEffectBo bo) {
        return toAjax(prevOperationEffectService.insertByBo(bo));
    }

    /**
     * 修改双重预防机制运行效果得分
     */
    @SaCheckPermission("prev:operationEffect:edit")
    @Log(title = "双重预防机制运行效果得分", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevOperationEffectBo bo) {
        return toAjax(prevOperationEffectService.updateByBo(bo));
    }

    /**
     * 删除双重预防机制运行效果得分
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:operationEffect:remove")
    @Log(title = "双重预防机制运行效果得分", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevOperationEffectService.deleteWithValidByIds(List.of(ids), true));
    }
}
