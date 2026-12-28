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
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.bo.BaseDangerBo;
import org.dromara.service.IBaseDangerService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重大危险源信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/danger")
public class BaseDangerController extends BaseController {

    private final IBaseDangerService baseDangerService;

    /**
     * 查询重大危险源信息列表
     */
    @SaCheckPermission("base:danger:list")
    @GetMapping("/list")
    public TableDataInfo<BaseDangerVo> list(BaseDangerBo bo, PageQuery pageQuery) {
        return baseDangerService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询重大危险源信息列表(不分页)
     */
    @SaCheckPermission("base:danger:list")
    @GetMapping("/listAll")
    public R<List<BaseDangerVo>> listAll(BaseDangerBo bo) {
        return R.ok(baseDangerService.queryList(bo));
    }

    /**
     * 导出重大危险源信息列表
     */
    @SaCheckPermission("base:danger:export")
    @Log(title = "重大危险源信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseDangerBo bo, HttpServletResponse response) {
        List<BaseDangerVo> list = baseDangerService.queryList(bo);
        ExcelUtil.exportExcel(list, "重大危险源信息", BaseDangerVo.class, response);
    }

    /**
     * 获取重大危险源信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:danger:query")
    @GetMapping("/{id}")
    public R<BaseDangerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseDangerService.queryById(id));
    }

    /**
     * 新增重大危险源信息
     */
    @SaCheckPermission("base:danger:add")
    @Log(title = "重大危险源信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseDangerBo bo) {
        return toAjax(baseDangerService.insertByBo(bo));
    }

    /**
     * 修改重大危险源信息
     */
    @SaCheckPermission("base:danger:edit")
    @Log(title = "重大危险源信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseDangerBo bo) {
        return toAjax(baseDangerService.updateByBo(bo));
    }

    /**
     * 删除重大危险源信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:danger:remove")
    @Log(title = "重大危险源信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseDangerService.deleteWithValidByIds(List.of(ids), true));
    }
}
