package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.PlsGatherAlarmBo;
import org.dromara.domain.vo.PlsGatherAlarmVo;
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
import org.dromara.domain.vo.PlsGatherAlarmPersonVo;
import org.dromara.domain.bo.PlsGatherAlarmPersonBo;
import org.dromara.service.IPlsGatherAlarmPersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 聚集报警人员
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/gatherAlarmPerson")
public class PlsGatherAlarmPersonController extends BaseController {

    private final IPlsGatherAlarmPersonService plsGatherAlarmPersonService;

    /**
     * 查询聚集报警人员列表
     */
    @SaCheckPermission("pls:gatherAlarmPerson:list")
    @GetMapping("/list")
    public TableDataInfo<PlsGatherAlarmPersonVo> list(PlsGatherAlarmPersonBo bo, PageQuery pageQuery) {
        return plsGatherAlarmPersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("pls:gatherAlarmPerson:list")
    @GetMapping("/listAll")
    public R<List<PlsGatherAlarmPersonVo>> listAll(PlsGatherAlarmPersonBo bo) {
        return R.ok(plsGatherAlarmPersonService.queryList(bo));
    }


    /**
     * 导出聚集报警人员列表
     */
    @SaCheckPermission("pls:gatherAlarmPerson:export")
    @Log(title = "聚集报警人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsGatherAlarmPersonBo bo, HttpServletResponse response) {
        List<PlsGatherAlarmPersonVo> list = plsGatherAlarmPersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "聚集报警人员", PlsGatherAlarmPersonVo.class, response);
    }

    /**
     * 获取聚集报警人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:gatherAlarmPerson:query")
    @GetMapping("/{id}")
    public R<PlsGatherAlarmPersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsGatherAlarmPersonService.queryById(id));
    }

    /**
     * 新增聚集报警人员
     */
    @SaCheckPermission("pls:gatherAlarmPerson:add")
    @Log(title = "聚集报警人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsGatherAlarmPersonBo bo) {
        return toAjax(plsGatherAlarmPersonService.insertByBo(bo));
    }

    /**
     * 修改聚集报警人员
     */
    @SaCheckPermission("pls:gatherAlarmPerson:edit")
    @Log(title = "聚集报警人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsGatherAlarmPersonBo bo) {
        return toAjax(plsGatherAlarmPersonService.updateByBo(bo));
    }

    /**
     * 删除聚集报警人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:gatherAlarmPerson:remove")
    @Log(title = "聚集报警人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsGatherAlarmPersonService.deleteWithValidByIds(List.of(ids), true));
    }
}
