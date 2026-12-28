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
import org.dromara.domain.vo.EmeEmeRescuePathVo;
import org.dromara.domain.bo.EmeEmeRescuePathBo;
import org.dromara.service.IEmeEmeRescuePathService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急救援路径
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeRescuePath")
public class EmeEmeRescuePathController extends BaseController {

    private final IEmeEmeRescuePathService emeEmeRescuePathService;

    /**
     * 查询应急救援路径列表
     */
    @SaCheckPermission("eme:emeRescuePath:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeRescuePathVo> list(EmeEmeRescuePathBo bo, PageQuery pageQuery) {
        return emeEmeRescuePathService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急救援路径列表
     */
    @SaCheckPermission("eme:emeRescuePath:export")
    @Log(title = "应急救援路径", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeRescuePathBo bo, HttpServletResponse response) {
        List<EmeEmeRescuePathVo> list = emeEmeRescuePathService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急救援路径", EmeEmeRescuePathVo.class, response);
    }

    /**
     * 获取应急救援路径详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeRescuePath:query")
    @GetMapping("/{id}")
    public R<EmeEmeRescuePathVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeRescuePathService.queryById(id));
    }

    /**
     * 新增应急救援路径
     */
    @SaCheckPermission("eme:emeRescuePath:add")
    @Log(title = "应急救援路径", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeRescuePathBo bo) {
        return toAjax(emeEmeRescuePathService.insertByBo(bo));
    }

    /**
     * 修改应急救援路径
     */
    @SaCheckPermission("eme:emeRescuePath:edit")
    @Log(title = "应急救援路径", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeRescuePathBo bo) {
        return toAjax(emeEmeRescuePathService.updateByBo(bo));
    }

    /**
     * 删除应急救援路径
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeRescuePath:remove")
    @Log(title = "应急救援路径", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeRescuePathService.deleteWithValidByIds(List.of(ids), true));
    }
}
