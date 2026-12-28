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
import org.dromara.domain.vo.EmeEmeProtectionPlaceVo;
import org.dromara.domain.bo.EmeEmeProtectionPlaceBo;
import org.dromara.service.IEmeEmeProtectionPlaceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重点防护目标
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeProtectionPlace")
public class EmeEmeProtectionPlaceController extends BaseController {

    private final IEmeEmeProtectionPlaceService emeEmeProtectionPlaceService;

    /**
     * 查询重点防护目标列表
     */
    @SaCheckPermission("eme:emeProtectionPlace:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeProtectionPlaceVo> list(EmeEmeProtectionPlaceBo bo, PageQuery pageQuery) {
        return emeEmeProtectionPlaceService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出重点防护目标列表
     */
    @SaCheckPermission("eme:emeProtectionPlace:export")
    @Log(title = "重点防护目标", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeProtectionPlaceBo bo, HttpServletResponse response) {
        List<EmeEmeProtectionPlaceVo> list = emeEmeProtectionPlaceService.queryList(bo);
        ExcelUtil.exportExcel(list, "重点防护目标", EmeEmeProtectionPlaceVo.class, response);
    }

    /**
     * 获取重点防护目标详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeProtectionPlace:query")
    @GetMapping("/{id}")
    public R<EmeEmeProtectionPlaceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeProtectionPlaceService.queryById(id));
    }

    /**
     * 新增重点防护目标
     */
    @SaCheckPermission("eme:emeProtectionPlace:add")
    @Log(title = "重点防护目标", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeProtectionPlaceBo bo) {
        return toAjax(emeEmeProtectionPlaceService.insertByBo(bo));
    }

    /**
     * 修改重点防护目标
     */
    @SaCheckPermission("eme:emeProtectionPlace:edit")
    @Log(title = "重点防护目标", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeProtectionPlaceBo bo) {
        return toAjax(emeEmeProtectionPlaceService.updateByBo(bo));
    }

    /**
     * 删除重点防护目标
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeProtectionPlace:remove")
    @Log(title = "重点防护目标", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeProtectionPlaceService.deleteWithValidByIds(List.of(ids), true));
    }
}
