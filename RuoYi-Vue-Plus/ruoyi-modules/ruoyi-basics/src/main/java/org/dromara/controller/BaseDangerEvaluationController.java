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
import org.dromara.domain.vo.BaseDangerEvaluationVo;
import org.dromara.domain.bo.BaseDangerEvaluationBo;
import org.dromara.service.IBaseDangerEvaluationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重大危险源评价/评估报告
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/dangerEvaluation")
public class BaseDangerEvaluationController extends BaseController {

    private final IBaseDangerEvaluationService baseDangerEvaluationService;

    /**
     * 查询重大危险源评价/评估报告列表
     */
    @SaCheckPermission("base:dangerEvaluation:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDangerEvaluationVo> list(BaseDangerEvaluationBo bo, PageQuery pageQuery) {
        return baseDangerEvaluationService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询重大危险源评价/评估报告列表(不分页)
     */
    @SaCheckPermission("base:dangerEvaluation:list")
    @GetMapping("/listAll")
    public R<List<BaseDangerEvaluationVo>> listAll(BaseDangerEvaluationBo bo) {
        return R.ok(baseDangerEvaluationService.queryList(bo));
    }

    /**
     * 导出重大危险源评价/评估报告列表
     */
    @SaCheckPermission("base:dangerEvaluation:export")
    @Log(title = "重大危险源评价/评估报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDangerEvaluationBo bo, HttpServletResponse response) {
        List<BaseDangerEvaluationVo> list = baseDangerEvaluationService.queryList(bo);
        ExcelUtil.exportExcel(list, "重大危险源评价/评估报告", BaseDangerEvaluationVo.class, response);
    }

    /**
     * 获取重大危险源评价/评估报告详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:dangerEvaluation:query")
    @GetMapping("/{id}")
    public R<BaseDangerEvaluationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDangerEvaluationService.queryById(id));
    }

    /**
     * 新增重大危险源评价/评估报告
     */
    @SaCheckPermission("base:dangerEvaluation:add")
    @Log(title = "重大危险源评价/评估报告", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDangerEvaluationBo bo) {
        return toAjax(baseDangerEvaluationService.insertByBo(bo));
    }

    /**
     * 修改重大危险源评价/评估报告
     */
    @SaCheckPermission("base:dangerEvaluation:edit")
    @Log(title = "重大危险源评价/评估报告", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDangerEvaluationBo bo) {
        return toAjax(baseDangerEvaluationService.updateByBo(bo));
    }

    /**
     * 删除重大危险源评价/评估报告
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:dangerEvaluation:remove")
    @Log(title = "重大危险源评价/评估报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDangerEvaluationService.deleteWithValidByIds(List.of(ids), true));
    }
}
