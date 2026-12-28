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
import org.dromara.domain.vo.PrevDangerInvestigationVo;
import org.dromara.domain.bo.PrevDangerInvestigationBo;
import org.dromara.service.IPrevDangerInvestigationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 隐患信息数据
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/dangerInvestigation")
public class PrevDangerInvestigationController extends BaseController {

    private final IPrevDangerInvestigationService prevDangerInvestigationService;

    /**
     * 查询隐患信息数据列表
     */
    @SaCheckPermission("prev:dangerInvestigation:list")
    @GetMapping("/list")
    public TableDataInfo<PrevDangerInvestigationVo> list(PrevDangerInvestigationBo bo, PageQuery pageQuery) {
        return prevDangerInvestigationService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询隐患信息数据列表(不分页)
     */
    @SaCheckPermission("prev:dangerInvestigation:list")
    @GetMapping("/listAll")
    public R<List<PrevDangerInvestigationVo>> listAll(PrevDangerInvestigationBo bo) {
        return R.ok(prevDangerInvestigationService.queryList(bo));
    }

    /**
     * 导出隐患信息数据列表
     */
    @SaCheckPermission("prev:dangerInvestigation:export")
    @Log(title = "隐患信息数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevDangerInvestigationBo bo, HttpServletResponse response) {
        List<PrevDangerInvestigationVo> list = prevDangerInvestigationService.queryList(bo);
        ExcelUtil.exportExcel(list, "隐患信息数据", PrevDangerInvestigationVo.class, response);
    }

    /**
     * 获取隐患信息数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:dangerInvestigation:query")
    @GetMapping("/{id}")
    public R<PrevDangerInvestigationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevDangerInvestigationService.queryById(id));
    }

    /**
     * 新增隐患信息数据
     */
    @SaCheckPermission("prev:dangerInvestigation:add")
    @Log(title = "隐患信息数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevDangerInvestigationBo bo) {
        return toAjax(prevDangerInvestigationService.insertByBo(bo));
    }

    /**
     * 修改隐患信息数据
     */
    @SaCheckPermission("prev:dangerInvestigation:edit")
    @Log(title = "隐患信息数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevDangerInvestigationBo bo) {
        return toAjax(prevDangerInvestigationService.updateByBo(bo));
    }

    /**
     * 删除隐患信息数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:dangerInvestigation:remove")
    @Log(title = "隐患信息数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevDangerInvestigationService.deleteWithValidByIds(List.of(ids), true));
    }
}
