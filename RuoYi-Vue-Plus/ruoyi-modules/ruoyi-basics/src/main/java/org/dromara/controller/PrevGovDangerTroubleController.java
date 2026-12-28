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
import org.dromara.domain.vo.PrevGovDangerTroubleVo;
import org.dromara.domain.bo.PrevGovDangerTroubleBo;
import org.dromara.service.IPrevGovDangerTroubleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 专项检查隐患信息
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/govDangerTrouble")
public class PrevGovDangerTroubleController extends BaseController {

    private final IPrevGovDangerTroubleService prevGovDangerTroubleService;

    /**
     * 查询专项检查隐患信息列表
     */
    @SaCheckPermission("prev:govDangerTrouble:list")
    @GetMapping("/list")
    public TableDataInfo<PrevGovDangerTroubleVo> list(PrevGovDangerTroubleBo bo, PageQuery pageQuery) {
        return prevGovDangerTroubleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出专项检查隐患信息列表
     */
    @SaCheckPermission("prev:govDangerTrouble:export")
    @Log(title = "专项检查隐患信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevGovDangerTroubleBo bo, HttpServletResponse response) {
        List<PrevGovDangerTroubleVo> list = prevGovDangerTroubleService.queryList(bo);
        ExcelUtil.exportExcel(list, "专项检查隐患信息", PrevGovDangerTroubleVo.class, response);
    }

    /**
     * 获取专项检查隐患信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:govDangerTrouble:query")
    @GetMapping("/{id}")
    public R<PrevGovDangerTroubleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevGovDangerTroubleService.queryById(id));
    }

    /**
     * 新增专项检查隐患信息
     */
    @SaCheckPermission("prev:govDangerTrouble:add")
    @Log(title = "专项检查隐患信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevGovDangerTroubleBo bo) {
        return toAjax(prevGovDangerTroubleService.insertByBo(bo));
    }

    /**
     * 修改专项检查隐患信息
     */
    @SaCheckPermission("prev:govDangerTrouble:edit")
    @Log(title = "专项检查隐患信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevGovDangerTroubleBo bo) {
        return toAjax(prevGovDangerTroubleService.updateByBo(bo));
    }

    /**
     * 删除专项检查隐患信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:govDangerTrouble:remove")
    @Log(title = "专项检查隐患信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevGovDangerTroubleService.deleteWithValidByIds(List.of(ids), true));
    }
}
