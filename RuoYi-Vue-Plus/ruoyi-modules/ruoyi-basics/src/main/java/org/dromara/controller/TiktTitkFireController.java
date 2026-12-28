package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTiktJobBo;
import org.dromara.domain.vo.TiktTiktJobVo;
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
import org.dromara.domain.vo.TiktTitkFireVo;
import org.dromara.domain.bo.TiktTitkFireBo;
import org.dromara.service.ITiktTitkFireService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 动火安全作业票
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkFire")
public class TiktTitkFireController extends BaseController {

    private final ITiktTitkFireService tiktTitkFireService;

    /**
     * 查询动火安全作业票列表
     */
    @SaCheckPermission("tikt:titkFire:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkFireVo> list(TiktTitkFireBo bo, PageQuery pageQuery) {
        return tiktTitkFireService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkFire:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkFireVo>> listAll(TiktTitkFireBo bo) {
        return R.ok(tiktTitkFireService.queryList(bo));
    }

    /**
     * 导出动火安全作业票列表
     */
    @SaCheckPermission("tikt:titkFire:export")
    @Log(title = "动火安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkFireBo bo, HttpServletResponse response) {
        List<TiktTitkFireVo> list = tiktTitkFireService.queryList(bo);
        ExcelUtil.exportExcel(list, "动火安全作业票", TiktTitkFireVo.class, response);
    }

    /**
     * 获取动火安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkFire:query")
    @GetMapping("/{id}")
    public R<TiktTitkFireVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkFireService.queryById(id));
    }

    /**
     * 新增动火安全作业票
     */
    @SaCheckPermission("tikt:titkFire:add")
    @Log(title = "动火安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkFireBo bo) {
        return toAjax(tiktTitkFireService.insertByBo(bo));
    }

    /**
     * 修改动火安全作业票
     */
    @SaCheckPermission("tikt:titkFire:edit")
    @Log(title = "动火安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkFireBo bo) {
        return toAjax(tiktTitkFireService.updateByBo(bo));
    }

    /**
     * 删除动火安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkFire:remove")
    @Log(title = "动火安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkFireService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 导出动火安全作业票Word文档
     *
     * @param id 主键
     * @param response HTTP响应
     */
    @SaCheckPermission("tikt:titkFire:query")
    @Log(title = "导出动火安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@NotNull(message = "主键不能为空") @PathVariable Long id,
                           HttpServletResponse response) {
        tiktTitkFireService.exportWord(id, response);
    }
}
