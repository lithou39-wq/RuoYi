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
import org.dromara.domain.vo.EmeEmePlanTaskVo;
import org.dromara.domain.bo.EmeEmePlanTaskBo;
import org.dromara.service.IEmeEmePlanTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 预案节点任务
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emePlanTask")
public class EmeEmePlanTaskController extends BaseController {

    private final IEmeEmePlanTaskService emeEmePlanTaskService;

    /**
     * 查询预案节点任务列表
     */
    @SaCheckPermission("eme:emePlanTask:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmePlanTaskVo> list(EmeEmePlanTaskBo bo, PageQuery pageQuery) {
        return emeEmePlanTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 列表(不分页)
     */
    @SaCheckPermission("eme:emePlanTask:list")
    @GetMapping("/listAll")
    public R<List<EmeEmePlanTaskVo>> listAll(EmeEmePlanTaskBo bo) {
        return R.ok(emeEmePlanTaskService.queryList(bo));
    }


    /**
     * 导出预案节点任务列表
     */
    @SaCheckPermission("eme:emePlanTask:export")
    @Log(title = "预案节点任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmePlanTaskBo bo, HttpServletResponse response) {
        List<EmeEmePlanTaskVo> list = emeEmePlanTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "预案节点任务", EmeEmePlanTaskVo.class, response);
    }

    /**
     * 获取预案节点任务详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emePlanTask:query")
    @GetMapping("/{id}")
    public R<EmeEmePlanTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmePlanTaskService.queryById(id));
    }

    /**
     * 新增预案节点任务
     */
    @SaCheckPermission("eme:emePlanTask:add")
    @Log(title = "预案节点任务", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmePlanTaskBo bo) {
        return toAjax(emeEmePlanTaskService.insertByBo(bo));
    }

    /**
     * 修改预案节点任务
     */
    @SaCheckPermission("eme:emePlanTask:edit")
    @Log(title = "预案节点任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmePlanTaskBo bo) {
        return toAjax(emeEmePlanTaskService.updateByBo(bo));
    }

    /**
     * 删除预案节点任务
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emePlanTask:remove")
    @Log(title = "预案节点任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmePlanTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
