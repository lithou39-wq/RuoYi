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
import org.dromara.domain.vo.TiktTiktCheckRecordVo;
import org.dromara.domain.bo.TiktTiktCheckRecordBo;
import org.dromara.service.ITiktTiktCheckRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 作业票抽查记录
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktCheckRecord")
public class TiktTiktCheckRecordController extends BaseController {

    private final ITiktTiktCheckRecordService tiktTiktCheckRecordService;

    /**
     * 查询作业票抽查记录列表
     */
    @SaCheckPermission("tikt:tiktCheckRecord:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktCheckRecordVo> list(TiktTiktCheckRecordBo bo, PageQuery pageQuery) {
        return tiktTiktCheckRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出作业票抽查记录列表
     */
    @SaCheckPermission("tikt:tiktCheckRecord:export")
    @Log(title = "作业票抽查记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktCheckRecordBo bo, HttpServletResponse response) {
        List<TiktTiktCheckRecordVo> list = tiktTiktCheckRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "作业票抽查记录", TiktTiktCheckRecordVo.class, response);
    }

    /**
     * 获取作业票抽查记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktCheckRecord:query")
    @GetMapping("/{id}")
    public R<TiktTiktCheckRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktCheckRecordService.queryById(id));
    }

    /**
     * 新增作业票抽查记录
     */
    @SaCheckPermission("tikt:tiktCheckRecord:add")
    @Log(title = "作业票抽查记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktCheckRecordBo bo) {
        return toAjax(tiktTiktCheckRecordService.insertByBo(bo));
    }

    /**
     * 修改作业票抽查记录
     */
    @SaCheckPermission("tikt:tiktCheckRecord:edit")
    @Log(title = "作业票抽查记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktCheckRecordBo bo) {
        return toAjax(tiktTiktCheckRecordService.updateByBo(bo));
    }

    /**
     * 删除作业票抽查记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktCheckRecord:remove")
    @Log(title = "作业票抽查记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktCheckRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
