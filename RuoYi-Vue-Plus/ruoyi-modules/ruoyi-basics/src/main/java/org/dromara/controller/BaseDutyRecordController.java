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
import org.dromara.domain.vo.BaseDutyRecordVo;
import org.dromara.domain.bo.BaseDutyRecordBo;
import org.dromara.service.IBaseDutyRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 值班记录
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/dutyRecord")
public class BaseDutyRecordController extends BaseController {

    private final IBaseDutyRecordService baseDutyRecordService;

    /**
     * 查询值班记录列表
     */
    @SaCheckPermission("base:dutyRecord:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDutyRecordVo> list(BaseDutyRecordBo bo, PageQuery pageQuery) {
        return baseDutyRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询值班记录列表(不分页)
     */
    @SaCheckPermission("base:dutyRecord:list")
    @GetMapping("/listAll")
    public R<List<BaseDutyRecordVo>> listAll(BaseDutyRecordBo bo) {
        return R.ok(baseDutyRecordService.queryList(bo));
    }

    /**
     * 导出值班记录列表
     */
    @SaCheckPermission("base:dutyRecord:export")
    @Log(title = "值班记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDutyRecordBo bo, HttpServletResponse response) {
        List<BaseDutyRecordVo> list = baseDutyRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "值班记录", BaseDutyRecordVo.class, response);
    }

    /**
     * 获取值班记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:dutyRecord:query")
    @GetMapping("/{id}")
    public R<BaseDutyRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDutyRecordService.queryById(id));
    }

    /**
     * 新增值班记录
     */
    @SaCheckPermission("base:dutyRecord:add")
    @Log(title = "值班记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDutyRecordBo bo) {
        return toAjax(baseDutyRecordService.insertByBo(bo));
    }

    /**
     * 修改值班记录
     */
    @SaCheckPermission("base:dutyRecord:edit")
    @Log(title = "值班记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDutyRecordBo bo) {
        return toAjax(baseDutyRecordService.updateByBo(bo));
    }

    /**
     * 删除值班记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:dutyRecord:remove")
    @Log(title = "值班记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDutyRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
