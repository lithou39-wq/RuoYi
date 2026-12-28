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
import org.dromara.domain.vo.EmeEmeStandardPolicyVo;
import org.dromara.domain.bo.EmeEmeStandardPolicyBo;
import org.dromara.service.IEmeEmeStandardPolicyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 政策文件
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeStandardPolicy")
public class EmeEmeStandardPolicyController extends BaseController {

    private final IEmeEmeStandardPolicyService emeEmeStandardPolicyService;

    /**
     * 查询政策文件列表
     */
    @SaCheckPermission("eme:emeStandardPolicy:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeStandardPolicyVo> list(EmeEmeStandardPolicyBo bo, PageQuery pageQuery) {
        return emeEmeStandardPolicyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出政策文件列表
     */
    @SaCheckPermission("eme:emeStandardPolicy:export")
    @Log(title = "政策文件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeStandardPolicyBo bo, HttpServletResponse response) {
        List<EmeEmeStandardPolicyVo> list = emeEmeStandardPolicyService.queryList(bo);
        ExcelUtil.exportExcel(list, "政策文件", EmeEmeStandardPolicyVo.class, response);
    }

    /**
     * 获取政策文件详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeStandardPolicy:query")
    @GetMapping("/{id}")
    public R<EmeEmeStandardPolicyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeStandardPolicyService.queryById(id));
    }

    /**
     * 新增政策文件
     */
    @SaCheckPermission("eme:emeStandardPolicy:add")
    @Log(title = "政策文件", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeStandardPolicyBo bo) {
        return toAjax(emeEmeStandardPolicyService.insertByBo(bo));
    }

    /**
     * 修改政策文件
     */
    @SaCheckPermission("eme:emeStandardPolicy:edit")
    @Log(title = "政策文件", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeStandardPolicyBo bo) {
        return toAjax(emeEmeStandardPolicyService.updateByBo(bo));
    }

    /**
     * 删除政策文件
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeStandardPolicy:remove")
    @Log(title = "政策文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeStandardPolicyService.deleteWithValidByIds(List.of(ids), true));
    }
}
