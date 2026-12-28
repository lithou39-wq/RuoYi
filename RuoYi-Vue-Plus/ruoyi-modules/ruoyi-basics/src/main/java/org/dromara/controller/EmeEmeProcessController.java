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
import org.dromara.domain.vo.EmeEmeProcessVo;
import org.dromara.domain.bo.EmeEmeProcessBo;
import org.dromara.service.IEmeEmeProcessService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急工艺库
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeProcess")
public class EmeEmeProcessController extends BaseController {

    private final IEmeEmeProcessService emeEmeProcessService;

    /**
     * 查询应急工艺库列表
     */
    @SaCheckPermission("eme:emeProcess:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeProcessVo> list(EmeEmeProcessBo bo, PageQuery pageQuery) {
        return emeEmeProcessService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急工艺库列表
     */
    @SaCheckPermission("eme:emeProcess:export")
    @Log(title = "应急工艺库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeProcessBo bo, HttpServletResponse response) {
        List<EmeEmeProcessVo> list = emeEmeProcessService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急工艺库", EmeEmeProcessVo.class, response);
    }

    /**
     * 获取应急工艺库详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeProcess:query")
    @GetMapping("/{id}")
    public R<EmeEmeProcessVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeProcessService.queryById(id));
    }

    /**
     * 新增应急工艺库
     */
    @SaCheckPermission("eme:emeProcess:add")
    @Log(title = "应急工艺库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeProcessBo bo) {
        return toAjax(emeEmeProcessService.insertByBo(bo));
    }

    /**
     * 修改应急工艺库
     */
    @SaCheckPermission("eme:emeProcess:edit")
    @Log(title = "应急工艺库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeProcessBo bo) {
        return toAjax(emeEmeProcessService.updateByBo(bo));
    }

    /**
     * 删除应急工艺库
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeProcess:remove")
    @Log(title = "应急工艺库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeProcessService.deleteWithValidByIds(List.of(ids), true));
    }
}
