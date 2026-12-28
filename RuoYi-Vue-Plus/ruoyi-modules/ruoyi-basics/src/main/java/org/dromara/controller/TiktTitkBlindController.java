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
import org.dromara.domain.vo.TiktTitkBlindVo;
import org.dromara.domain.bo.TiktTitkBlindBo;
import org.dromara.service.ITiktTitkBlindService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 盲板抽堵安全作业票
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkBlind")
public class TiktTitkBlindController extends BaseController {

    private final ITiktTitkBlindService tiktTitkBlindService;

    /**
     * 查询盲板抽堵安全作业票列表
     */
    @SaCheckPermission("tikt:titkBlind:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkBlindVo> list(TiktTitkBlindBo bo, PageQuery pageQuery) {
        return tiktTitkBlindService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkBlind:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkBlindVo>> listAll(TiktTitkBlindBo bo) {
        return R.ok(tiktTitkBlindService.queryList(bo));
    }

    /**
     * 导出盲板抽堵安全作业票列表
     */
    @SaCheckPermission("tikt:titkBlind:export")
    @Log(title = "盲板抽堵安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkBlindBo bo, HttpServletResponse response) {
        List<TiktTitkBlindVo> list = tiktTitkBlindService.queryList(bo);
        ExcelUtil.exportExcel(list, "盲板抽堵安全作业票", TiktTitkBlindVo.class, response);
    }

    /**
     * 导出盲板抽堵安全作业票Word文档
     */
    @SaCheckPermission("tikt:titkBlind:export")
    @Log(title = "盲板抽堵安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@PathVariable Long id, HttpServletResponse response) {
        tiktTitkBlindService.exportWord(id, response);
    }

    /**
     * 获取盲板抽堵安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkBlind:query")
    @GetMapping("/{id}")
    public R<TiktTitkBlindVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkBlindService.queryById(id));
    }

    /**
     * 新增盲板抽堵安全作业票
     */
    @SaCheckPermission("tikt:titkBlind:add")
    @Log(title = "盲板抽堵安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkBlindBo bo) {
        return toAjax(tiktTitkBlindService.insertByBo(bo));
    }

    /**
     * 修改盲板抽堵安全作业票
     */
    @SaCheckPermission("tikt:titkBlind:edit")
    @Log(title = "盲板抽堵安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkBlindBo bo) {
        return toAjax(tiktTitkBlindService.updateByBo(bo));
    }

    /**
     * 删除盲板抽堵安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkBlind:remove")
    @Log(title = "盲板抽堵安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkBlindService.deleteWithValidByIds(List.of(ids), true));
    }
}
