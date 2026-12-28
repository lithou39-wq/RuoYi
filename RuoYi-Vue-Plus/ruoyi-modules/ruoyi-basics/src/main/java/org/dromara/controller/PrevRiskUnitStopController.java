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
import org.dromara.domain.vo.PrevRiskUnitStopVo;
import org.dromara.domain.bo.PrevRiskUnitStopBo;
import org.dromara.service.IPrevRiskUnitStopService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 停用/检修记录
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskUnitStop")
public class PrevRiskUnitStopController extends BaseController {

    private final IPrevRiskUnitStopService prevRiskUnitStopService;

    /**
     * 查询停用/检修记录列表
     */
    @SaCheckPermission("prev:riskUnitStop:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskUnitStopVo> list(PrevRiskUnitStopBo bo, PageQuery pageQuery) {
        return prevRiskUnitStopService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出停用/检修记录列表
     */
    @SaCheckPermission("prev:riskUnitStop:export")
    @Log(title = "停用/检修记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskUnitStopBo bo, HttpServletResponse response) {
        List<PrevRiskUnitStopVo> list = prevRiskUnitStopService.queryList(bo);
        ExcelUtil.exportExcel(list, "停用/检修记录", PrevRiskUnitStopVo.class, response);
    }

    /**
     * 获取停用/检修记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskUnitStop:query")
    @GetMapping("/{id}")
    public R<PrevRiskUnitStopVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskUnitStopService.queryById(id));
    }

    /**
     * 新增停用/检修记录
     */
    @SaCheckPermission("prev:riskUnitStop:add")
    @Log(title = "停用/检修记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskUnitStopBo bo) {
        return toAjax(prevRiskUnitStopService.insertByBo(bo));
    }

    /**
     * 修改停用/检修记录
     */
    @SaCheckPermission("prev:riskUnitStop:edit")
    @Log(title = "停用/检修记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskUnitStopBo bo) {
        return toAjax(prevRiskUnitStopService.updateByBo(bo));
    }

    /**
     * 删除停用/检修记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskUnitStop:remove")
    @Log(title = "停用/检修记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskUnitStopService.deleteWithValidByIds(List.of(ids), true));
    }
}
