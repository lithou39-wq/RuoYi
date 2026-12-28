package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.ThirdUnitsViolationRecordsBo;
import org.dromara.domain.vo.ThirdUnitsViolationRecordsVo;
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
import org.dromara.domain.vo.ThreeInputTaskVo;
import org.dromara.domain.bo.ThreeInputTaskBo;
import org.dromara.service.IThreeInputTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 三录入-检查任务
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/three/inputTask")
public class ThreeInputTaskController extends BaseController {

    private final IThreeInputTaskService threeInputTaskService;

    /**
     * 查询三录入-检查任务列表
     */
    @SaCheckPermission("three:inputTask:list")
    @GetMapping("/list")
    public TableDataInfo<ThreeInputTaskVo> list(ThreeInputTaskBo bo, PageQuery pageQuery) {
        return threeInputTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("three:inputTask:list")
    @GetMapping("/listAll")
    public R<List<ThreeInputTaskVo>> listAll(ThreeInputTaskBo bo) {
        return R.ok(threeInputTaskService.queryList(bo));
    }

    /**
     * 导出三录入-检查任务列表
     */
    @SaCheckPermission("three:inputTask:export")
    @Log(title = "三录入-检查任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThreeInputTaskBo bo, HttpServletResponse response) {
        List<ThreeInputTaskVo> list = threeInputTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "三录入-检查任务", ThreeInputTaskVo.class, response);
    }

    /**
     * 获取三录入-检查任务详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("three:inputTask:query")
    @GetMapping("/{id}")
    public R<ThreeInputTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(threeInputTaskService.queryById(id));
    }

    /**
     * 新增三录入-检查任务
     */
    @SaCheckPermission("three:inputTask:add")
    @Log(title = "三录入-检查任务", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThreeInputTaskBo bo) {
        return toAjax(threeInputTaskService.insertByBo(bo));
    }

    /**
     * 修改三录入-检查任务
     */
    @SaCheckPermission("three:inputTask:edit")
    @Log(title = "三录入-检查任务", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThreeInputTaskBo bo) {
        return toAjax(threeInputTaskService.updateByBo(bo));
    }

    /**
     * 删除三录入-检查任务
     *
     * @param ids 主键串
     */
    @SaCheckPermission("three:inputTask:remove")
    @Log(title = "三录入-检查任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(threeInputTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
