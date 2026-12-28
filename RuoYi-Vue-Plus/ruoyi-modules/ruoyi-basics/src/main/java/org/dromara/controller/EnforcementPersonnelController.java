package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.domain.vo.EmeEmeWarehouseVo;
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
import org.dromara.domain.vo.EnforcementPersonnelVo;
import org.dromara.domain.bo.EnforcementPersonnelBo;
import org.dromara.service.IEnforcementPersonnelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 执法人员
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/enforcement/personnel")
public class EnforcementPersonnelController extends BaseController {

    private final IEnforcementPersonnelService enforcementPersonnelService;

    /**
     * 查询执法人员列表
     */
    @SaCheckPermission("enforcement:personnel:list")
    @GetMapping("/list")
    public TableDataInfo<EnforcementPersonnelVo> list(EnforcementPersonnelBo bo, PageQuery pageQuery) {
        return enforcementPersonnelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("enforcement:personnel:list")
    @GetMapping("/listAll")
    public R<List<EnforcementPersonnelVo>> listAll(EnforcementPersonnelBo bo) {
        return R.ok(enforcementPersonnelService.queryList(bo));
    }

    /**
     * 导出执法人员列表
     */
    @SaCheckPermission("enforcement:personnel:export")
    @Log(title = "执法人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EnforcementPersonnelBo bo, HttpServletResponse response) {
        List<EnforcementPersonnelVo> list = enforcementPersonnelService.queryList(bo);
        ExcelUtil.exportExcel(list, "执法人员", EnforcementPersonnelVo.class, response);
    }

    /**
     * 获取执法人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("enforcement:personnel:query")
    @GetMapping("/{id}")
    public R<EnforcementPersonnelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(enforcementPersonnelService.queryById(id));
    }

    /**
     * 新增执法人员
     */
    @SaCheckPermission("enforcement:personnel:add")
    @Log(title = "执法人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EnforcementPersonnelBo bo) {
        return toAjax(enforcementPersonnelService.insertByBo(bo));
    }

    /**
     * 修改执法人员
     */
    @SaCheckPermission("enforcement:personnel:edit")
    @Log(title = "执法人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EnforcementPersonnelBo bo) {
        return toAjax(enforcementPersonnelService.updateByBo(bo));
    }

    /**
     * 删除执法人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("enforcement:personnel:remove")
    @Log(title = "执法人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(enforcementPersonnelService.deleteWithValidByIds(List.of(ids), true));
    }
}
