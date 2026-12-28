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
import org.dromara.domain.vo.BaseEquipmentRecordVo;
import org.dromara.domain.bo.BaseEquipmentRecordBo;
import org.dromara.service.IBaseEquipmentRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 设备台账管理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/equipmentRecord")
public class BaseEquipmentRecordController extends BaseController {

    private final IBaseEquipmentRecordService baseEquipmentRecordService;

    /**
     * 查询设备台账管理列表
     */
    @SaCheckPermission("base:equipmentRecord:list")
    @GetMapping("/list")
    public TableDataInfo<BaseEquipmentRecordVo> list(BaseEquipmentRecordBo bo, PageQuery pageQuery) {
        return baseEquipmentRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询设备台账管理列表(不分页)
     */
    @SaCheckPermission("base:equipmentRecord:list")
    @GetMapping("/listAll")
    public R<List<BaseEquipmentRecordVo>> listAll(BaseEquipmentRecordBo bo) {
        return R.ok(baseEquipmentRecordService.queryList(bo));
    }

    /**
     * 导出设备台账管理列表
     */
    @SaCheckPermission("base:equipmentRecord:export")
    @Log(title = "设备台账管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseEquipmentRecordBo bo, HttpServletResponse response) {
        List<BaseEquipmentRecordVo> list = baseEquipmentRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "设备台账管理", BaseEquipmentRecordVo.class, response);
    }

    /**
     * 获取设备台账管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:equipmentRecord:query")
    @GetMapping("/{id}")
    public R<BaseEquipmentRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseEquipmentRecordService.queryById(id));
    }

    /**
     * 新增设备台账管理
     */
    @SaCheckPermission("base:equipmentRecord:add")
    @Log(title = "设备台账管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseEquipmentRecordBo bo) {
        return toAjax(baseEquipmentRecordService.insertByBo(bo));
    }

    /**
     * 修改设备台账管理
     */
    @SaCheckPermission("base:equipmentRecord:edit")
    @Log(title = "设备台账管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseEquipmentRecordBo bo) {
        return toAjax(baseEquipmentRecordService.updateByBo(bo));
    }

    /**
     * 删除设备台账管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:equipmentRecord:remove")
    @Log(title = "设备台账管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseEquipmentRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
