package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.domain.vo.TiktTitkElectricVo;
import org.dromara.domain.bo.TiktTitkElectricBo;
import org.dromara.service.ITiktTitkElectricService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 临时用电安全作业票
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkElectric")
public class TiktTitkElectricController extends BaseController {

    private final ITiktTitkElectricService tiktTitkElectricService;

    /**
     * 查询临时用电安全作业票列表
     */
    @SaCheckPermission("tikt:titkElectric:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkElectricVo> list(TiktTitkElectricBo bo, PageQuery pageQuery) {
        return tiktTitkElectricService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkElectric:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkElectricVo>> listAll(TiktTitkElectricBo bo) {
        return R.ok(tiktTitkElectricService.queryList(bo));
    }

    /**
     * 导出临时用电安全作业票列表
     */
    @SaCheckPermission("tikt:titkElectric:export")
    @Log(title = "临时用电安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkElectricBo bo, HttpServletResponse response) {
        List<TiktTitkElectricVo> list = tiktTitkElectricService.queryList(bo);
        ExcelUtil.exportExcel(list, "临时用电安全作业票", TiktTitkElectricVo.class, response);
    }

    /**
     * 导出临时用电安全作业票Word文档
     */
    @SaCheckPermission("tikt:titkElectric:export")
    @Log(title = "临时用电安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@PathVariable Long id, HttpServletResponse response) {
        tiktTitkElectricService.exportWord(id, response);
    }

    /**
     * 获取临时用电安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkElectric:query")
    @GetMapping("/{id}")
    public R<TiktTitkElectricVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkElectricService.queryById(id));
    }

    /**
     * 新增临时用电安全作业票
     */
    @SaCheckPermission("tikt:titkElectric:add")
    @Log(title = "临时用电安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkElectricBo bo) {
        return toAjax(tiktTitkElectricService.insertByBo(bo));
    }

    /**
     * 修改临时用电安全作业票
     */
    @SaCheckPermission("tikt:titkElectric:edit")
    @Log(title = "临时用电安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkElectricBo bo) {
        return toAjax(tiktTitkElectricService.updateByBo(bo));
    }

    /**
     * 删除临时用电安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkElectric:remove")
    @Log(title = "临时用电安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkElectricService.deleteWithValidByIds(List.of(ids), true));
    }
}
