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
import org.dromara.domain.vo.PrevRiskTaskVo;
import org.dromara.domain.bo.PrevRiskTaskBo;
import org.dromara.service.IPrevRiskTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 隐患排查任务数据
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskTask")
public class PrevRiskTaskController extends BaseController {

    private final IPrevRiskTaskService prevRiskTaskService;

    /**
     * 数据列表
     */
    @SaCheckPermission("prev:riskTask:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskTaskVo> list(PrevRiskTaskBo bo, PageQuery pageQuery) {
        return prevRiskTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("prev:riskTask:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskTaskVo>> listAll(PrevRiskTaskBo bo) {
        return R.ok(prevRiskTaskService.queryList(bo));
    }

    /**
     * 导出隐患排查任务数据列表
     */
    @SaCheckPermission("prev:riskTask:export")
    @Log(title = "隐患排查任务数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskTaskBo bo, HttpServletResponse response) {
        List<PrevRiskTaskVo> list = prevRiskTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "隐患排查任务数据", PrevRiskTaskVo.class, response);
    }

    /**
     * 获取隐患排查任务数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskTask:query")
    @GetMapping("/{id}")
    public R<PrevRiskTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskTaskService.queryById(id));
    }

    /**
     * 新增隐患排查任务数据
     */
    @SaCheckPermission("prev:riskTask:add")
    @Log(title = "隐患排查任务数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskTaskBo bo) {
        return toAjax(prevRiskTaskService.insertByBo(bo));
    }

    /**
     * 修改隐患排查任务数据
     */
    @SaCheckPermission("prev:riskTask:edit")
    @Log(title = "隐患排查任务数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskTaskBo bo) {
        return toAjax(prevRiskTaskService.updateByBo(bo));
    }

    /**
     * 删除隐患排查任务数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskTask:remove")
    @Log(title = "隐患排查任务数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskTaskService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 修改任务状态
     */
    @SaCheckPermission("prev:riskTask:edit")
    @Log(title = "修改任务状态", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/{ids}/{status}")
    public R<Void> updateTaskStatus(@NotEmpty(message = "主键不能为空") @PathVariable Long[] ids,
                                    @NotNull(message = "状态不能为空") @PathVariable Long status) {
        return toAjax(prevRiskTaskService.updateTaskStatus(ids, status));
    }
}
