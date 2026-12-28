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
import org.dromara.domain.vo.PlsZoneAlarmVo;
import org.dromara.domain.bo.PlsZoneAlarmBo;
import org.dromara.service.IPlsZoneAlarmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 区域报警数据
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/zoneAlarm")
public class PlsZoneAlarmController extends BaseController {

    private final IPlsZoneAlarmService plsZoneAlarmService;

    /**
     * 查询区域报警数据列表
     */
    @SaCheckPermission("pls:zoneAlarm:list")
    @GetMapping("/list")
    public TableDataInfo<PlsZoneAlarmVo> list(PlsZoneAlarmBo bo, PageQuery pageQuery) {
        return plsZoneAlarmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出区域报警数据列表
     */
    @SaCheckPermission("pls:zoneAlarm:export")
    @Log(title = "区域报警数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsZoneAlarmBo bo, HttpServletResponse response) {
        List<PlsZoneAlarmVo> list = plsZoneAlarmService.queryList(bo);
        ExcelUtil.exportExcel(list, "区域报警数据", PlsZoneAlarmVo.class, response);
    }

    /**
     * 获取区域报警数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:zoneAlarm:query")
    @GetMapping("/{id}")
    public R<PlsZoneAlarmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsZoneAlarmService.queryById(id));
    }

    /**
     * 新增区域报警数据
     */
    @SaCheckPermission("pls:zoneAlarm:add")
    @Log(title = "区域报警数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsZoneAlarmBo bo) {
        return toAjax(plsZoneAlarmService.insertByBo(bo));
    }

    /**
     * 修改区域报警数据
     */
    @SaCheckPermission("pls:zoneAlarm:edit")
    @Log(title = "区域报警数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsZoneAlarmBo bo) {
        return toAjax(plsZoneAlarmService.updateByBo(bo));
    }

    /**
     * 删除区域报警数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:zoneAlarm:remove")
    @Log(title = "区域报警数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsZoneAlarmService.deleteWithValidByIds(List.of(ids), true));
    }
}
