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
import org.dromara.domain.vo.PrevRiskEventVo;
import org.dromara.domain.bo.PrevRiskEventBo;
import org.dromara.service.IPrevRiskEventService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 风险事件信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskEvent")
public class PrevRiskEventController extends BaseController {

    private final IPrevRiskEventService prevRiskEventService;

    /**
     * 查询风险事件信息列表
     */
    @SaCheckPermission("prev:riskEvent:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskEventVo> list(PrevRiskEventBo bo, PageQuery pageQuery) {
        return prevRiskEventService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询风险事件信息列表(不分页)
     */
    @SaCheckPermission("prev:riskEvent:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskEventVo>> listAll(PrevRiskEventBo bo) {
        return R.ok(prevRiskEventService.queryList(bo));
    }

    /**
     * 导出风险事件信息列表
     */
    @SaCheckPermission("prev:riskEvent:export")
    @Log(title = "风险事件信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskEventBo bo, HttpServletResponse response) {
        List<PrevRiskEventVo> list = prevRiskEventService.queryList(bo);
        ExcelUtil.exportExcel(list, "风险事件信息", PrevRiskEventVo.class, response);
    }

    /**
     * 获取风险事件信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskEvent:query")
    @GetMapping("/{id}")
    public R<PrevRiskEventVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskEventService.queryById(id));
    }

    /**
     * 新增风险事件信息
     */
    @SaCheckPermission("prev:riskEvent:add")
    @Log(title = "风险事件信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskEventBo bo) {
        return toAjax(prevRiskEventService.insertByBo(bo));
    }

    /**
     * 修改风险事件信息
     */
    @SaCheckPermission("prev:riskEvent:edit")
    @Log(title = "风险事件信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskEventBo bo) {
        return toAjax(prevRiskEventService.updateByBo(bo));
    }

    /**
     * 删除风险事件信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskEvent:remove")
    @Log(title = "风险事件信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskEventService.deleteWithValidByIds(List.of(ids), true));
    }
}
