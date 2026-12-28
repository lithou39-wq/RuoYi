package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.BaseWarehouseBo;
import org.dromara.domain.vo.BaseWarehouseVo;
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
import org.dromara.domain.vo.EduTrainPlanVo;
import org.dromara.domain.bo.EduTrainPlanBo;
import org.dromara.service.IEduTrainPlanService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 安全教育培训
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/edu/trainPlan")
public class EduTrainPlanController extends BaseController {

    private final IEduTrainPlanService eduTrainPlanService;

    /**
     * 查询安全教育培训列表
     */
    @SaCheckPermission("edu:trainPlan:list")
    @GetMapping("/list")
    public TableDataInfo<EduTrainPlanVo> list(EduTrainPlanBo bo, PageQuery pageQuery) {
        return eduTrainPlanService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("edu:trainPlan:list")
    @GetMapping("/listAll")
    public R<List<EduTrainPlanVo>> listAll(EduTrainPlanBo bo) {
        return R.ok(eduTrainPlanService.queryList(bo));
    }


    /**
     * 导出安全教育培训列表
     */
    @SaCheckPermission("edu:trainPlan:export")
    @Log(title = "安全教育培训", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EduTrainPlanBo bo, HttpServletResponse response) {
        List<EduTrainPlanVo> list = eduTrainPlanService.queryList(bo);
        ExcelUtil.exportExcel(list, "安全教育培训", EduTrainPlanVo.class, response);
    }

    /**
     * 获取安全教育培训详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("edu:trainPlan:query")
    @GetMapping("/{id}")
    public R<EduTrainPlanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(eduTrainPlanService.queryById(id));
    }

    /**
     * 新增安全教育培训
     */
    @SaCheckPermission("edu:trainPlan:add")
    @Log(title = "安全教育培训", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EduTrainPlanBo bo) {
        return toAjax(eduTrainPlanService.insertByBo(bo));
    }

    /**
     * 修改安全教育培训
     */
    @SaCheckPermission("edu:trainPlan:edit")
    @Log(title = "安全教育培训", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EduTrainPlanBo bo) {
        return toAjax(eduTrainPlanService.updateByBo(bo));
    }

    /**
     * 删除安全教育培训
     *
     * @param ids 主键串
     */
    @SaCheckPermission("edu:trainPlan:remove")
    @Log(title = "安全教育培训", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(eduTrainPlanService.deleteWithValidByIds(List.of(ids), true));
    }
}
