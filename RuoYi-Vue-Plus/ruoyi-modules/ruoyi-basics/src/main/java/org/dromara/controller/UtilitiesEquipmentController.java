package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkSpaceBo;
import org.dromara.domain.vo.TiktTitkSpaceVo;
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
import org.dromara.domain.vo.UtilitiesEquipmentVo;
import org.dromara.domain.bo.UtilitiesEquipmentBo;
import org.dromara.service.IUtilitiesEquipmentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公用工程设备信息
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/utilities/equipment")
public class UtilitiesEquipmentController extends BaseController {

    private final IUtilitiesEquipmentService utilitiesEquipmentService;

    /**
     * 查询公用工程设备信息列表
     */
    @SaCheckPermission("utilities:equipment:list")
    @GetMapping("/list")
    public TableDataInfo<UtilitiesEquipmentVo> list(UtilitiesEquipmentBo bo, PageQuery pageQuery) {
        return utilitiesEquipmentService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("utilities:equipment:list")
    @GetMapping("/listAll")
    public R<List<UtilitiesEquipmentVo>> listAll(UtilitiesEquipmentBo bo) {
        return R.ok(utilitiesEquipmentService.queryList(bo));
    }


    /**
     * 导出公用工程设备信息列表
     */
    @SaCheckPermission("utilities:equipment:export")
    @Log(title = "公用工程设备信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UtilitiesEquipmentBo bo, HttpServletResponse response) {
        List<UtilitiesEquipmentVo> list = utilitiesEquipmentService.queryList(bo);
        ExcelUtil.exportExcel(list, "公用工程设备信息", UtilitiesEquipmentVo.class, response);
    }

    /**
     * 获取公用工程设备信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("utilities:equipment:query")
    @GetMapping("/{id}")
    public R<UtilitiesEquipmentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(utilitiesEquipmentService.queryById(id));
    }

    /**
     * 新增公用工程设备信息
     */
    @SaCheckPermission("utilities:equipment:add")
    @Log(title = "公用工程设备信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UtilitiesEquipmentBo bo) {
        return toAjax(utilitiesEquipmentService.insertByBo(bo));
    }

    /**
     * 修改公用工程设备信息
     */
    @SaCheckPermission("utilities:equipment:edit")
    @Log(title = "公用工程设备信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UtilitiesEquipmentBo bo) {
        return toAjax(utilitiesEquipmentService.updateByBo(bo));
    }

    /**
     * 删除公用工程设备信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("utilities:equipment:remove")
    @Log(title = "公用工程设备信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(utilitiesEquipmentService.deleteWithValidByIds(List.of(ids), true));
    }
}
