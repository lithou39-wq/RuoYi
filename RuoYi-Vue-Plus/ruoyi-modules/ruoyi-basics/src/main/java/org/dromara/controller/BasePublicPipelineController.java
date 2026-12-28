package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.BasePublicPipeBo;
import org.dromara.domain.vo.BasePublicPipeVo;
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
import org.dromara.domain.vo.BasePublicPipelineVo;
import org.dromara.domain.bo.BasePublicPipelineBo;
import org.dromara.service.IBasePublicPipelineService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管线基础信息
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipeline")
public class BasePublicPipelineController extends BaseController {

    private final IBasePublicPipelineService basePublicPipelineService;

    /**
     * 查询公共管线基础信息列表
     */
    @SaCheckPermission("base:publicPipeline:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipelineVo> list(BasePublicPipelineBo bo, PageQuery pageQuery) {
        return basePublicPipelineService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("base:publicPipeline:list")
    @GetMapping("/listAll")
    public R<List<BasePublicPipelineVo>> listAll(BasePublicPipelineBo bo) {
        return R.ok(basePublicPipelineService.queryList(bo));
    }

    /**
     * 导出公共管线基础信息列表
     */
    @SaCheckPermission("base:publicPipeline:export")
    @Log(title = "公共管线基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipelineBo bo, HttpServletResponse response) {
        List<BasePublicPipelineVo> list = basePublicPipelineService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管线基础信息", BasePublicPipelineVo.class, response);
    }

    /**
     * 获取公共管线基础信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipeline:query")
    @GetMapping("/{id}")
    public R<BasePublicPipelineVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipelineService.queryById(id));
    }

    /**
     * 新增公共管线基础信息
     */
    @SaCheckPermission("base:publicPipeline:add")
    @Log(title = "公共管线基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipelineBo bo) {
        return toAjax(basePublicPipelineService.insertByBo(bo));
    }

    /**
     * 修改公共管线基础信息
     */
    @SaCheckPermission("base:publicPipeline:edit")
    @Log(title = "公共管线基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipelineBo bo) {
        return toAjax(basePublicPipelineService.updateByBo(bo));
    }

    /**
     * 删除公共管线基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipeline:remove")
    @Log(title = "公共管线基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipelineService.deleteWithValidByIds(List.of(ids), true));
    }
}
