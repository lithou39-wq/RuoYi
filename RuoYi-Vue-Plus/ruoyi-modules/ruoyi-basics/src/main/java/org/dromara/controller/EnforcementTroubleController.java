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
import org.dromara.domain.vo.EnforcementTroubleVo;
import org.dromara.domain.bo.EnforcementTroubleBo;
import org.dromara.service.IEnforcementTroubleService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 执法检查隐患
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/enforcement/trouble")
public class EnforcementTroubleController extends BaseController {

    private final IEnforcementTroubleService enforcementTroubleService;

    /**
     * 查询执法检查隐患列表
     */
    @SaCheckPermission("enforcement:trouble:list")
    @GetMapping("/list")
    public TableDataInfo<EnforcementTroubleVo> list(EnforcementTroubleBo bo, PageQuery pageQuery) {
        return enforcementTroubleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出执法检查隐患列表
     */
    @SaCheckPermission("enforcement:trouble:export")
    @Log(title = "执法检查隐患", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EnforcementTroubleBo bo, HttpServletResponse response) {
        List<EnforcementTroubleVo> list = enforcementTroubleService.queryList(bo);
        ExcelUtil.exportExcel(list, "执法检查隐患", EnforcementTroubleVo.class, response);
    }

    /**
     * 获取执法检查隐患详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("enforcement:trouble:query")
    @GetMapping("/{id}")
    public R<EnforcementTroubleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(enforcementTroubleService.queryById(id));
    }

    /**
     * 新增执法检查隐患
     */
    @SaCheckPermission("enforcement:trouble:add")
    @Log(title = "执法检查隐患", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EnforcementTroubleBo bo) {
        return toAjax(enforcementTroubleService.insertByBo(bo));
    }

    /**
     * 修改执法检查隐患
     */
    @SaCheckPermission("enforcement:trouble:edit")
    @Log(title = "执法检查隐患", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EnforcementTroubleBo bo) {
        return toAjax(enforcementTroubleService.updateByBo(bo));
    }

    /**
     * 删除执法检查隐患
     *
     * @param ids 主键串
     */
    @SaCheckPermission("enforcement:trouble:remove")
    @Log(title = "执法检查隐患", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(enforcementTroubleService.deleteWithValidByIds(List.of(ids), true));
    }
}
