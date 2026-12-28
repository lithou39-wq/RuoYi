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
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.service.ITiktTiktSafeMeasureService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 安全措施清单
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktSafeMeasure")
public class TiktTiktSafeMeasureController extends BaseController {

    private final ITiktTiktSafeMeasureService tiktTiktSafeMeasureService;

    /**
     * 查询安全措施清单列表
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktSafeMeasureVo> list(TiktTiktSafeMeasureBo bo, PageQuery pageQuery) {
        return tiktTiktSafeMeasureService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出安全措施清单列表
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:export")
    @Log(title = "安全措施清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktSafeMeasureBo bo, HttpServletResponse response) {
        List<TiktTiktSafeMeasureVo> list = tiktTiktSafeMeasureService.queryList(bo);
        ExcelUtil.exportExcel(list, "安全措施清单", TiktTiktSafeMeasureVo.class, response);
    }

    /**
     * 获取安全措施清单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:query")
    @GetMapping("/{id}")
    public R<TiktTiktSafeMeasureVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktSafeMeasureService.queryById(id));
    }

    /**
     * 新增安全措施清单
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:add")
    @Log(title = "安全措施清单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktSafeMeasureBo bo) {
        return toAjax(tiktTiktSafeMeasureService.insertByBo(bo));
    }

    /**
     * 批量新增安全措施清单
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:add")
    @Log(title = "安全措施清单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/batchAdd")
    public R<Boolean> batchAdd(@Validated(AddGroup.class) @RequestBody List<TiktTiktSafeMeasureBo> bo) {
        return R.ok(tiktTiktSafeMeasureService.batchAdd(bo));
    }

    /**
     * 修改安全措施清单
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:edit")
    @Log(title = "安全措施清单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktSafeMeasureBo bo) {
        return toAjax(tiktTiktSafeMeasureService.updateByBo(bo));
    }

    /**
     * 删除安全措施清单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktSafeMeasure:remove")
    @Log(title = "安全措施清单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktSafeMeasureService.deleteWithValidByIds(List.of(ids), true));
    }
}
