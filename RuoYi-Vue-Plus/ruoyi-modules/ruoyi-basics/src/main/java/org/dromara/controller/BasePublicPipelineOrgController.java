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
import org.dromara.domain.vo.BasePublicPipelineOrgVo;
import org.dromara.domain.bo.BasePublicPipelineOrgBo;
import org.dromara.service.IBasePublicPipelineOrgService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管线使用单位管理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipelineOrg")
public class BasePublicPipelineOrgController extends BaseController {

    private final IBasePublicPipelineOrgService basePublicPipelineOrgService;

    /**
     * 查询公共管线使用单位管理列表
     */
    @SaCheckPermission("base:publicPipelineOrg:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipelineOrgVo> list(BasePublicPipelineOrgBo bo, PageQuery pageQuery) {
        return basePublicPipelineOrgService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公共管线使用单位管理列表
     */
    @SaCheckPermission("base:publicPipelineOrg:export")
    @Log(title = "公共管线使用单位管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipelineOrgBo bo, HttpServletResponse response) {
        List<BasePublicPipelineOrgVo> list = basePublicPipelineOrgService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管线使用单位管理", BasePublicPipelineOrgVo.class, response);
    }

    /**
     * 获取公共管线使用单位管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipelineOrg:query")
    @GetMapping("/{id}")
    public R<BasePublicPipelineOrgVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipelineOrgService.queryById(id));
    }

    /**
     * 新增公共管线使用单位管理
     */
    @SaCheckPermission("base:publicPipelineOrg:add")
    @Log(title = "公共管线使用单位管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipelineOrgBo bo) {
        return toAjax(basePublicPipelineOrgService.insertByBo(bo));
    }

    /**
     * 修改公共管线使用单位管理
     */
    @SaCheckPermission("base:publicPipelineOrg:edit")
    @Log(title = "公共管线使用单位管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipelineOrgBo bo) {
        return toAjax(basePublicPipelineOrgService.updateByBo(bo));
    }

    /**
     * 删除公共管线使用单位管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipelineOrg:remove")
    @Log(title = "公共管线使用单位管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipelineOrgService.deleteWithValidByIds(List.of(ids), true));
    }
}
