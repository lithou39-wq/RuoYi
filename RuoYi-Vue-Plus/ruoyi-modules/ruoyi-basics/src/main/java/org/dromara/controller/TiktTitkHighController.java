package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkFireBo;
import org.dromara.domain.vo.TiktTitkFireVo;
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
import org.dromara.domain.vo.TiktTitkHighVo;
import org.dromara.domain.bo.TiktTitkHighBo;
import org.dromara.service.ITiktTitkHighService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 高处安全作业票
 *
 * @author Lion Li
 * @date 2026-04-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkHigh")
public class TiktTitkHighController extends BaseController {

    private final ITiktTitkHighService tiktTitkHighService;

    /**
     * 查询高处安全作业票列表
     */
    @SaCheckPermission("tikt:titkHigh:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkHighVo> list(TiktTitkHighBo bo, PageQuery pageQuery) {
        return tiktTitkHighService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkHigh:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkHighVo>> listAll(TiktTitkHighBo bo) {
        return R.ok(tiktTitkHighService.queryList(bo));
    }

    /**
     * 导出高处安全作业票列表
     */
    @SaCheckPermission("tikt:titkHigh:export")
    @Log(title = "高处安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkHighBo bo, HttpServletResponse response) {
        List<TiktTitkHighVo> list = tiktTitkHighService.queryList(bo);
        ExcelUtil.exportExcel(list, "高处安全作业票", TiktTitkHighVo.class, response);
    }

    /**
     * 导出高处安全作业票Word文档
     */
    @SaCheckPermission("tikt:titkHigh:export")
    @Log(title = "高处安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@PathVariable Long id, HttpServletResponse response) {
        tiktTitkHighService.exportWord(id, response);
    }

    /**
     * 获取高处安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkHigh:query")
    @GetMapping("/{id}")
    public R<TiktTitkHighVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkHighService.queryById(id));
    }

    /**
     * 新增高处安全作业票
     */
    @SaCheckPermission("tikt:titkHigh:add")
    @Log(title = "高处安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkHighBo bo) {
        return toAjax(tiktTitkHighService.insertByBo(bo));
    }

    /**
     * 修改高处安全作业票
     */
    @SaCheckPermission("tikt:titkHigh:edit")
    @Log(title = "高处安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkHighBo bo) {
        return toAjax(tiktTitkHighService.updateByBo(bo));
    }

    /**
     * 删除高处安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkHigh:remove")
    @Log(title = "高处安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkHighService.deleteWithValidByIds(List.of(ids), true));
    }
}
