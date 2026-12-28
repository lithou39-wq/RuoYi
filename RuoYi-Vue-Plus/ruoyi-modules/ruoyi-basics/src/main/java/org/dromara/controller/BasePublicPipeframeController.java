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
import org.dromara.domain.vo.BasePublicPipeframeVo;
import org.dromara.domain.bo.BasePublicPipeframeBo;
import org.dromara.service.IBasePublicPipeframeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管架基础信息
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipeframe")
public class BasePublicPipeframeController extends BaseController {

    private final IBasePublicPipeframeService basePublicPipeframeService;

    /**
     * 查询公共管架基础信息列表
     */
    @SaCheckPermission("base:publicPipeframe:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipeframeVo> list(BasePublicPipeframeBo bo, PageQuery pageQuery) {
        return basePublicPipeframeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公共管架基础信息列表
     */
    @SaCheckPermission("base:publicPipeframe:export")
    @Log(title = "公共管架基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipeframeBo bo, HttpServletResponse response) {
        List<BasePublicPipeframeVo> list = basePublicPipeframeService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管架基础信息", BasePublicPipeframeVo.class, response);
    }

    /**
     * 获取公共管架基础信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipeframe:query")
    @GetMapping("/{id}")
    public R<BasePublicPipeframeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipeframeService.queryById(id));
    }

    /**
     * 新增公共管架基础信息
     */
    @SaCheckPermission("base:publicPipeframe:add")
    @Log(title = "公共管架基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipeframeBo bo) {
        return toAjax(basePublicPipeframeService.insertByBo(bo));
    }

    /**
     * 修改公共管架基础信息
     */
    @SaCheckPermission("base:publicPipeframe:edit")
    @Log(title = "公共管架基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipeframeBo bo) {
        return toAjax(basePublicPipeframeService.updateByBo(bo));
    }

    /**
     * 删除公共管架基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipeframe:remove")
    @Log(title = "公共管架基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipeframeService.deleteWithValidByIds(List.of(ids), true));
    }
}
