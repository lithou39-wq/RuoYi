package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.PrevRiskTaskBo;
import org.dromara.domain.vo.PrevRiskTaskVo;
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
import org.dromara.domain.vo.PrevGovCheckRecordVo;
import org.dromara.domain.bo.PrevGovCheckRecordBo;
import org.dromara.service.IPrevGovCheckRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 专项检查记录
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/govCheckRecord")
public class PrevGovCheckRecordController extends BaseController {

    private final IPrevGovCheckRecordService prevGovCheckRecordService;

    /**
     * 查询专项检查记录列表
     */
    @SaCheckPermission("prev:govCheckRecord:list")
    @GetMapping("/list")
    public TableDataInfo<PrevGovCheckRecordVo> list(PrevGovCheckRecordBo bo, PageQuery pageQuery) {
        return prevGovCheckRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("prev:govCheckRecord:list")
    @GetMapping("/listAll")
    public R<List<PrevGovCheckRecordVo>> listAll(PrevGovCheckRecordBo bo) {
        return R.ok(prevGovCheckRecordService.queryList(bo));
    }


    /**
     * 导出专项检查记录列表
     */
    @SaCheckPermission("prev:govCheckRecord:export")
    @Log(title = "专项检查记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevGovCheckRecordBo bo, HttpServletResponse response) {
        List<PrevGovCheckRecordVo> list = prevGovCheckRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "专项检查记录", PrevGovCheckRecordVo.class, response);
    }

    /**
     * 获取专项检查记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:govCheckRecord:query")
    @GetMapping("/{id}")
    public R<PrevGovCheckRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevGovCheckRecordService.queryById(id));
    }

    /**
     * 新增专项检查记录
     */
    @SaCheckPermission("prev:govCheckRecord:add")
    @Log(title = "专项检查记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevGovCheckRecordBo bo) {
        return toAjax(prevGovCheckRecordService.insertByBo(bo));
    }

    /**
     * 修改专项检查记录
     */
    @SaCheckPermission("prev:govCheckRecord:edit")
    @Log(title = "专项检查记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevGovCheckRecordBo bo) {
        return toAjax(prevGovCheckRecordService.updateByBo(bo));
    }

    /**
     * 删除专项检查记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:govCheckRecord:remove")
    @Log(title = "专项检查记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevGovCheckRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
