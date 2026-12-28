package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.PrevRiskEventBo;
import org.dromara.domain.vo.PrevRiskEventVo;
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
import org.dromara.domain.vo.PlsGatherAlarmVo;
import org.dromara.domain.bo.PlsGatherAlarmBo;
import org.dromara.service.IPlsGatherAlarmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员聚集数据
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/gatherAlarm")
public class PlsGatherAlarmController extends BaseController {

    private final IPlsGatherAlarmService plsGatherAlarmService;

    /**
     * 查询人员聚集数据列表
     */
    @SaCheckPermission("pls:gatherAlarm:list")
    @GetMapping("/list")
    public TableDataInfo<PlsGatherAlarmVo> list(PlsGatherAlarmBo bo, PageQuery pageQuery) {
        return plsGatherAlarmService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("pls:gatherAlarm:list")
    @GetMapping("/listAll")
    public R<List<PlsGatherAlarmVo>> listAll(PlsGatherAlarmBo bo) {
        return R.ok(plsGatherAlarmService.queryList(bo));
    }


    /**
     * 导出人员聚集数据列表
     */
    @SaCheckPermission("pls:gatherAlarm:export")
    @Log(title = "人员聚集数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsGatherAlarmBo bo, HttpServletResponse response) {
        List<PlsGatherAlarmVo> list = plsGatherAlarmService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员聚集数据", PlsGatherAlarmVo.class, response);
    }

    /**
     * 获取人员聚集数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:gatherAlarm:query")
    @GetMapping("/{id}")
    public R<PlsGatherAlarmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsGatherAlarmService.queryById(id));
    }

    /**
     * 新增人员聚集数据
     */
    @SaCheckPermission("pls:gatherAlarm:add")
    @Log(title = "人员聚集数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsGatherAlarmBo bo) {
        return toAjax(plsGatherAlarmService.insertByBo(bo));
    }

    /**
     * 修改人员聚集数据
     */
    @SaCheckPermission("pls:gatherAlarm:edit")
    @Log(title = "人员聚集数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsGatherAlarmBo bo) {
        return toAjax(plsGatherAlarmService.updateByBo(bo));
    }

    /**
     * 删除人员聚集数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:gatherAlarm:remove")
    @Log(title = "人员聚集数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsGatherAlarmService.deleteWithValidByIds(List.of(ids), true));
    }
}
