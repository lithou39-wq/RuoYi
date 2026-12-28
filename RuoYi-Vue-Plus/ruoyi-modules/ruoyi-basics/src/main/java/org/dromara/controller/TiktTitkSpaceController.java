package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkLiftBo;
import org.dromara.domain.vo.TiktTitkLiftVo;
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
import org.dromara.domain.vo.TiktTitkSpaceVo;
import org.dromara.domain.bo.TiktTitkSpaceBo;
import org.dromara.service.ITiktTitkSpaceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 受限空间安全作业票
 *
 * @author Lion Li
 * @date 2026-04-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkSpace")
public class TiktTitkSpaceController extends BaseController {

    private final ITiktTitkSpaceService tiktTitkSpaceService;

    /**
     * 查询受限空间安全作业票列表
     */
    @SaCheckPermission("tikt:titkSpace:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkSpaceVo> list(TiktTitkSpaceBo bo, PageQuery pageQuery) {
        return tiktTitkSpaceService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkSpace:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkSpaceVo>> listAll(TiktTitkSpaceBo bo) {
        return R.ok(tiktTitkSpaceService.queryList(bo));
    }

    /**
     * 导出受限空间安全作业票列表
     */
    @SaCheckPermission("tikt:titkSpace:export")
    @Log(title = "受限空间安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkSpaceBo bo, HttpServletResponse response) {
        List<TiktTitkSpaceVo> list = tiktTitkSpaceService.queryList(bo);
        ExcelUtil.exportExcel(list, "受限空间安全作业票", TiktTitkSpaceVo.class, response);
    }

    /**
     * 获取受限空间安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkSpace:query")
    @GetMapping("/{id}")
    public R<TiktTitkSpaceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkSpaceService.queryById(id));
    }

    /**
     * 新增受限空间安全作业票
     */
    @SaCheckPermission("tikt:titkSpace:add")
    @Log(title = "受限空间安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkSpaceBo bo) {
        return toAjax(tiktTitkSpaceService.insertByBo(bo));
    }

    /**
     * 修改受限空间安全作业票
     */
    @SaCheckPermission("tikt:titkSpace:edit")
    @Log(title = "受限空间安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkSpaceBo bo) {
        return toAjax(tiktTitkSpaceService.updateByBo(bo));
    }

    /**
     * 删除受限空间安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkSpace:remove")
    @Log(title = "受限空间安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkSpaceService.deleteWithValidByIds(List.of(ids), true));
    }
    /**
     * 导出受限空间安全作业票Word文档
     *
     * @param id 主键
     * @param response HTTP响应
     */
    @SaCheckPermission("tikt:titkSpace:query")
    @Log(title = "导出受限空间安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@NotNull(message = "主键不能为空") @PathVariable Long id,
                           HttpServletResponse response) {
        tiktTitkSpaceService.exportWord(id, response);
    }
}
