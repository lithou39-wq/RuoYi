package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.bo.TiktTitkBlindBo;
import org.dromara.domain.vo.TiktTitkBlindVo;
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
import org.dromara.domain.vo.TiktTiktSpaceEquipmentRecordVo;
import org.dromara.domain.bo.TiktTiktSpaceEquipmentRecordBo;
import org.dromara.service.ITiktTiktSpaceEquipmentRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 受限空间器具记录
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktSpaceEquipmentRecord")
public class TiktTiktSpaceEquipmentRecordController extends BaseController {

    private final ITiktTiktSpaceEquipmentRecordService tiktTiktSpaceEquipmentRecordService;

    /**
     * 查询受限空间器具记录列表
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktSpaceEquipmentRecordVo> list(TiktTiktSpaceEquipmentRecordBo bo, PageQuery pageQuery) {
        return tiktTiktSpaceEquipmentRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:list")
    @GetMapping("/listAll")
    public R<List<TiktTiktSpaceEquipmentRecordVo>> listAll(TiktTiktSpaceEquipmentRecordBo bo) {
        return R.ok(tiktTiktSpaceEquipmentRecordService.queryList(bo));
    }


    /**
     * 导出受限空间器具记录列表
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:export")
    @Log(title = "受限空间器具记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktSpaceEquipmentRecordBo bo, HttpServletResponse response) {
        List<TiktTiktSpaceEquipmentRecordVo> list = tiktTiktSpaceEquipmentRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "受限空间器具记录", TiktTiktSpaceEquipmentRecordVo.class, response);
    }

    /**
     * 获取受限空间器具记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:query")
    @GetMapping("/{id}")
    public R<TiktTiktSpaceEquipmentRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktSpaceEquipmentRecordService.queryById(id));
    }

    /**
     * 新增受限空间器具记录
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:add")
    @Log(title = "受限空间器具记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktSpaceEquipmentRecordBo bo) {
        return toAjax(tiktTiktSpaceEquipmentRecordService.insertByBo(bo));
    }

    /**
     * 批量新增受限空间器具记录
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:add")
    @Log(title = "受限空间器具记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/batchAdd")
    public R<Boolean> batchAdd(@Validated(AddGroup.class) @RequestBody List<TiktTiktSpaceEquipmentRecordBo> bo) {
        return R.ok(tiktTiktSpaceEquipmentRecordService.batchAdd(bo));
    }

    /**
     * 修改受限空间器具记录
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:edit")
    @Log(title = "受限空间器具记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktSpaceEquipmentRecordBo bo) {
        return toAjax(tiktTiktSpaceEquipmentRecordService.updateByBo(bo));
    }

    /**
     * 删除受限空间器具记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktSpaceEquipmentRecord:remove")
    @Log(title = "受限空间器具记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktSpaceEquipmentRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
