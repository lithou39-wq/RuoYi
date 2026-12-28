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
import org.dromara.domain.vo.TiktTitkBreakerVo;
import org.dromara.domain.bo.TiktTitkBreakerBo;
import org.dromara.service.ITiktTitkBreakerService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 断路安全作业票
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkBreaker")
public class TiktTitkBreakerController extends BaseController {

    private final ITiktTitkBreakerService tiktTitkBreakerService;

    /**
     * 查询断路安全作业票列表
     */
    @SaCheckPermission("tikt:titkBreaker:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkBreakerVo> list(TiktTitkBreakerBo bo, PageQuery pageQuery) {
        return tiktTitkBreakerService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkBreaker:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkBreakerVo>> listAll(TiktTitkBreakerBo bo) {
        return R.ok(tiktTitkBreakerService.queryList(bo));
    }

    /**
     * 导出断路安全作业票列表
     */
    @SaCheckPermission("tikt:titkBreaker:export")
    @Log(title = "断路安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkBreakerBo bo, HttpServletResponse response) {
        List<TiktTitkBreakerVo> list = tiktTitkBreakerService.queryList(bo);
        ExcelUtil.exportExcel(list, "断路安全作业票", TiktTitkBreakerVo.class, response);
    }

    /**
     * 导出断路安全作业票Word
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkBreaker:export")
    @Log(title = "断路安全作业票Word导出", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@NotNull(message = "主键不能为空") @PathVariable Long id, HttpServletResponse response) {
        tiktTitkBreakerService.exportWord(id, response);
    }

    /**
     * 获取断路安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkBreaker:query")
    @GetMapping("/{id}")
    public R<TiktTitkBreakerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkBreakerService.queryById(id));
    }

    /**
     * 新增断路安全作业票
     */
    @SaCheckPermission("tikt:titkBreaker:add")
    @Log(title = "断路安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkBreakerBo bo) {
        return toAjax(tiktTitkBreakerService.insertByBo(bo));
    }

    /**
     * 修改断路安全作业票
     */
    @SaCheckPermission("tikt:titkBreaker:edit")
    @Log(title = "断路安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkBreakerBo bo) {
        return toAjax(tiktTitkBreakerService.updateByBo(bo));
    }

    /**
     * 删除断路安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkBreaker:remove")
    @Log(title = "断路安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkBreakerService.deleteWithValidByIds(List.of(ids), true));
    }
}
