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
import org.dromara.domain.vo.PrevRiskTaskRecordVo;
import org.dromara.domain.bo.PrevRiskTaskRecordBo;
import org.dromara.service.IPrevRiskTaskRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 隐患排查记录
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/riskTaskRecord")
public class PrevRiskTaskRecordController extends BaseController {

    private final IPrevRiskTaskRecordService prevRiskTaskRecordService;

    /**
     * 查询隐患排查记录列表
     */
    @SaCheckPermission("prev:riskTaskRecord:list")
    @GetMapping("/list")
    public TableDataInfo<PrevRiskTaskRecordVo> list(PrevRiskTaskRecordBo bo, PageQuery pageQuery) {
        return prevRiskTaskRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询隐患排查记录列表(不分页)
     */
    @SaCheckPermission("prev:riskTaskRecord:list")
    @GetMapping("/listAll")
    public R<List<PrevRiskTaskRecordVo>> listAll(PrevRiskTaskRecordBo bo) {
        return R.ok(prevRiskTaskRecordService.queryList(bo));
    }

    /**
     * 导出隐患排查记录列表
     */
    @SaCheckPermission("prev:riskTaskRecord:export")
    @Log(title = "隐患排查记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevRiskTaskRecordBo bo, HttpServletResponse response) {
        List<PrevRiskTaskRecordVo> list = prevRiskTaskRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "隐患排查记录", PrevRiskTaskRecordVo.class, response);
    }

    /**
     * 获取隐患排查记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:riskTaskRecord:query")
    @GetMapping("/{id}")
    public R<PrevRiskTaskRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevRiskTaskRecordService.queryById(id));
    }

    /**
     * 新增隐患排查记录
     */
    @SaCheckPermission("prev:riskTaskRecord:add")
    @Log(title = "隐患排查记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevRiskTaskRecordBo bo) {
        return toAjax(prevRiskTaskRecordService.insertByBo(bo));
    }

    /**
     * 修改隐患排查记录
     */
    @SaCheckPermission("prev:riskTaskRecord:edit")
    @Log(title = "隐患排查记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevRiskTaskRecordBo bo) {
        return toAjax(prevRiskTaskRecordService.updateByBo(bo));
    }

    /**
     * 删除隐患排查记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:riskTaskRecord:remove")
    @Log(title = "隐患排查记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevRiskTaskRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
