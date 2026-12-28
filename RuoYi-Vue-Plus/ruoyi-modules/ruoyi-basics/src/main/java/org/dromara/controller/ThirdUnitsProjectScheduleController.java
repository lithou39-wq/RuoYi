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
import org.dromara.domain.vo.ThirdUnitsProjectScheduleVo;
import org.dromara.domain.bo.ThirdUnitsProjectScheduleBo;
import org.dromara.service.IThirdUnitsProjectScheduleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位项目进度
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsProjectSchedule")
public class ThirdUnitsProjectScheduleController extends BaseController {

    private final IThirdUnitsProjectScheduleService thirdUnitsProjectScheduleService;

    /**
     * 查询第三方单位项目进度列表
     */
    @SaCheckPermission("third:unitsProjectSchedule:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsProjectScheduleVo> list(ThirdUnitsProjectScheduleBo bo, PageQuery pageQuery) {
        return thirdUnitsProjectScheduleService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsProjectSchedule:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsProjectScheduleVo>> listAll(ThirdUnitsProjectScheduleBo bo) {
        return R.ok(thirdUnitsProjectScheduleService.queryList(bo));
    }

    /**
     * 导出第三方单位项目进度列表
     */
    @SaCheckPermission("third:unitsProjectSchedule:export")
    @Log(title = "第三方单位项目进度", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsProjectScheduleBo bo, HttpServletResponse response) {
        List<ThirdUnitsProjectScheduleVo> list = thirdUnitsProjectScheduleService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位项目进度", ThirdUnitsProjectScheduleVo.class, response);
    }

    /**
     * 获取第三方单位项目进度详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsProjectSchedule:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsProjectScheduleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsProjectScheduleService.queryById(id));
    }

    /**
     * 新增第三方单位项目进度
     */
    @SaCheckPermission("third:unitsProjectSchedule:add")
    @Log(title = "第三方单位项目进度", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsProjectScheduleBo bo) {
        return toAjax(thirdUnitsProjectScheduleService.insertByBo(bo));
    }

    /**
     * 修改第三方单位项目进度
     */
    @SaCheckPermission("third:unitsProjectSchedule:edit")
    @Log(title = "第三方单位项目进度", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsProjectScheduleBo bo) {
        return toAjax(thirdUnitsProjectScheduleService.updateByBo(bo));
    }

    /**
     * 删除第三方单位项目进度
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsProjectSchedule:remove")
    @Log(title = "第三方单位项目进度", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsProjectScheduleService.deleteWithValidByIds(List.of(ids), true));
    }
}
