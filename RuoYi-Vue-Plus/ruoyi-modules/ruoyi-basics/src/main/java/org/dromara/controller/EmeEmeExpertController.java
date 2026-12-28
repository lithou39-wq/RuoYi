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
import org.dromara.domain.vo.EmeEmeExpertVo;
import org.dromara.domain.bo.EmeEmeExpertBo;
import org.dromara.service.IEmeEmeExpertService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急专家
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeExpert")
public class EmeEmeExpertController extends BaseController {

    private final IEmeEmeExpertService emeEmeExpertService;

    /**
     * 查询应急专家列表
     */
    @SaCheckPermission("eme:emeExpert:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeExpertVo> list(EmeEmeExpertBo bo, PageQuery pageQuery) {
        return emeEmeExpertService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出应急专家列表
     */
    @SaCheckPermission("eme:emeExpert:export")
    @Log(title = "应急专家", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeExpertBo bo, HttpServletResponse response) {
        List<EmeEmeExpertVo> list = emeEmeExpertService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急专家", EmeEmeExpertVo.class, response);
    }

    /**
     * 获取应急专家详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeExpert:query")
    @GetMapping("/{id}")
    public R<EmeEmeExpertVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeExpertService.queryById(id));
    }

    /**
     * 新增应急专家
     */
    @SaCheckPermission("eme:emeExpert:add")
    @Log(title = "应急专家", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeExpertBo bo) {
        return toAjax(emeEmeExpertService.insertByBo(bo));
    }

    /**
     * 修改应急专家
     */
    @SaCheckPermission("eme:emeExpert:edit")
    @Log(title = "应急专家", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeExpertBo bo) {
        return toAjax(emeEmeExpertService.updateByBo(bo));
    }

    /**
     * 删除应急专家
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeExpert:remove")
    @Log(title = "应急专家", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeExpertService.deleteWithValidByIds(List.of(ids), true));
    }
}
