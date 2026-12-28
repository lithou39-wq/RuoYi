package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.vo.BaseDutyManageExcelVo;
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
import org.dromara.domain.vo.BaseDutyManageVo;
import org.dromara.domain.bo.BaseDutyManageBo;
import org.dromara.service.IBaseDutyManageService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 值班管理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/dutyManage")
public class BaseDutyManageController extends BaseController {

    private final IBaseDutyManageService baseDutyManageService;

    /**
     * 查询值班管理列表
     */
    @SaCheckPermission("base:dutyManage:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDutyManageVo> list(BaseDutyManageBo bo, PageQuery pageQuery) {
        return baseDutyManageService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询值班管理列表(不分页)
     */
    @SaCheckPermission("base:dutyManage:list")
    @GetMapping("/listAll")
    public R<List<BaseDutyManageVo>> listAll(BaseDutyManageBo bo) {
        return R.ok(baseDutyManageService.queryList(bo));
    }

    /**
     * 导出值班管理列表
     */
    @SaCheckPermission("base:dutyManage:export")
    @Log(title = "值班管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDutyManageBo bo, HttpServletResponse response) {
        List<BaseDutyManageExcelVo> list = baseDutyManageService.queryListExport(bo);
        ExcelUtil.exportExcel(list, "值班管理", BaseDutyManageExcelVo.class, response);
    }

    /**
     * 获取值班管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:dutyManage:query")
    @GetMapping("/{id}")
    public R<BaseDutyManageVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDutyManageService.queryById(id));
    }

    /**
     * 新增值班管理
     */
    @SaCheckPermission("base:dutyManage:add")
    @Log(title = "值班管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDutyManageBo bo) {
        return toAjax(baseDutyManageService.insertByBo(bo));
    }

    /**
     * 修改值班管理
     */
    @SaCheckPermission("base:dutyManage:edit")
    @Log(title = "值班管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDutyManageBo bo) {
        return toAjax(baseDutyManageService.updateByBo(bo));
    }

    /**
     * 删除值班管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:dutyManage:remove")
    @Log(title = "值班管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDutyManageService.deleteWithValidByIds(List.of(ids), true));
    }
}
