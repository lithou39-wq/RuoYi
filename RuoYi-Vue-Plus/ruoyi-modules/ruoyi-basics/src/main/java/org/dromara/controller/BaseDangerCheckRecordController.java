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
import org.dromara.domain.vo.BaseDangerCheckRecordVo;
import org.dromara.domain.bo.BaseDangerCheckRecordBo;
import org.dromara.service.IBaseDangerCheckRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重大危险源抽查记录
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/dangerCheckRecord")
public class BaseDangerCheckRecordController extends BaseController {

    private final IBaseDangerCheckRecordService baseDangerCheckRecordService;

    /**
     * 查询重大危险源抽查记录列表
     */
    @SaCheckPermission("base:dangerCheckRecord:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDangerCheckRecordVo> list(BaseDangerCheckRecordBo bo, PageQuery pageQuery) {
        return baseDangerCheckRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出重大危险源抽查记录列表
     */
    @SaCheckPermission("base:dangerCheckRecord:export")
    @Log(title = "重大危险源抽查记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDangerCheckRecordBo bo, HttpServletResponse response) {
        List<BaseDangerCheckRecordVo> list = baseDangerCheckRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "重大危险源抽查记录", BaseDangerCheckRecordVo.class, response);
    }

    /**
     * 获取重大危险源抽查记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:dangerCheckRecord:query")
    @GetMapping("/{id}")
    public R<BaseDangerCheckRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDangerCheckRecordService.queryById(id));
    }

    /**
     * 新增重大危险源抽查记录
     */
    @SaCheckPermission("base:dangerCheckRecord:add")
    @Log(title = "重大危险源抽查记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDangerCheckRecordBo bo) {
        return toAjax(baseDangerCheckRecordService.insertByBo(bo));
    }

    /**
     * 修改重大危险源抽查记录
     */
    @SaCheckPermission("base:dangerCheckRecord:edit")
    @Log(title = "重大危险源抽查记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDangerCheckRecordBo bo) {
        return toAjax(baseDangerCheckRecordService.updateByBo(bo));
    }

    /**
     * 删除重大危险源抽查记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:dangerCheckRecord:remove")
    @Log(title = "重大危险源抽查记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDangerCheckRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
