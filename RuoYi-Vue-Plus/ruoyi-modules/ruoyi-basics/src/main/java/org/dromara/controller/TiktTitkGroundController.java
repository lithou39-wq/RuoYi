package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkHighBo;
import org.dromara.domain.vo.TiktTitkHighVo;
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
import org.dromara.domain.vo.TiktTitkGroundVo;
import org.dromara.domain.bo.TiktTitkGroundBo;
import org.dromara.service.ITiktTitkGroundService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 动土安全作业票
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkGround")
public class TiktTitkGroundController extends BaseController {

    private final ITiktTitkGroundService tiktTitkGroundService;

    /**
     * 查询动土安全作业票列表
     */
    @SaCheckPermission("tikt:titkGround:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkGroundVo> list(TiktTitkGroundBo bo, PageQuery pageQuery) {
        return tiktTitkGroundService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkGround:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkGroundVo>> listAll(TiktTitkGroundBo bo) {
        return R.ok(tiktTitkGroundService.queryList(bo));
    }

    /**
     * 导出动土安全作业票列表
     */
    @SaCheckPermission("tikt:titkGround:export")
    @Log(title = "动土安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkGroundBo bo, HttpServletResponse response) {
        List<TiktTitkGroundVo> list = tiktTitkGroundService.queryList(bo);
        ExcelUtil.exportExcel(list, "动土安全作业票", TiktTitkGroundVo.class, response);
    }

    /**
     * 导出动土安全作业票Word
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkGround:export")
    @Log(title = "动土安全作业票Word导出", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@NotNull(message = "主键不能为空") @PathVariable Long id, HttpServletResponse response) {
        tiktTitkGroundService.exportWord(id, response);
    }

    /**
     * 获取动土安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkGround:query")
    @GetMapping("/{id}")
    public R<TiktTitkGroundVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkGroundService.queryById(id));
    }

    /**
     * 新增动土安全作业票
     */
    @SaCheckPermission("tikt:titkGround:add")
    @Log(title = "动土安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkGroundBo bo) {
        return toAjax(tiktTitkGroundService.insertByBo(bo));
    }

    /**
     * 修改动土安全作业票
     */
    @SaCheckPermission("tikt:titkGround:edit")
    @Log(title = "动土安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkGroundBo bo) {
        return toAjax(tiktTitkGroundService.updateByBo(bo));
    }

    /**
     * 删除动土安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkGround:remove")
    @Log(title = "动土安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkGroundService.deleteWithValidByIds(List.of(ids), true));
    }
}
