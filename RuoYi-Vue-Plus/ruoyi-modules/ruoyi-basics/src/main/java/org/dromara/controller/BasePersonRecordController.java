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
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.bo.BasePersonRecordBo;
import org.dromara.service.IBasePersonRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员基础信息
 *
 * @author xuxioashuo
 * @date 2026-04-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/person")
public class BasePersonRecordController extends BaseController {

    private final IBasePersonRecordService basePersonRecordService;

    /**
     * 查询人员基础信息列表
     */
    @SaCheckPermission("base:person:list")
    @GetMapping("/list")
    public TableDataInfo<BasePersonRecordVo> list(BasePersonRecordBo bo, PageQuery pageQuery) {
        return basePersonRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询人员基础信息列表(不分页)
     */
    @SaCheckPermission("base:person:list")
    @GetMapping("/listAll")
    public R<List<BasePersonRecordVo>> listAll(BasePersonRecordBo bo) {
        return R.ok(basePersonRecordService.queryList(bo));
    }

    /**
     * 导出人员基础信息列表
     */
    @SaCheckPermission("base:person:export")
    @Log(title = "人员基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePersonRecordBo bo, HttpServletResponse response) {
        List<BasePersonRecordVo> list = basePersonRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员基础信息", BasePersonRecordVo.class, response);
    }

    /**
     * 获取人员基础信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:person:query")
    @GetMapping("/{id}")
    public R<BasePersonRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePersonRecordService.queryById(id));
    }

    /**
     * 新增人员基础信息
     */
    @SaCheckPermission("base:person:add")
    @Log(title = "人员基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePersonRecordBo bo) {
        return toAjax(basePersonRecordService.insertByBo(bo));
    }

    /**
     * 修改人员基础信息
     */
    @SaCheckPermission("base:person:edit")
    @Log(title = "人员基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePersonRecordBo bo) {
        return toAjax(basePersonRecordService.updateByBo(bo));
    }

    /**
     * 删除人员基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:person:remove")
    @Log(title = "人员基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePersonRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
