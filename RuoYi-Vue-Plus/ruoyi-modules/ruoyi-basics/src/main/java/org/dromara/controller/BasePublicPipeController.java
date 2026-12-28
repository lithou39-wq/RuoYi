package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeSdsBo;
import org.dromara.domain.vo.EmeEmeSdsVo;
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
import org.dromara.domain.vo.BasePublicPipeVo;
import org.dromara.domain.bo.BasePublicPipeBo;
import org.dromara.service.IBasePublicPipeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管廊基础信息
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipe")
public class BasePublicPipeController extends BaseController {

    private final IBasePublicPipeService basePublicPipeService;

    /**
     * 查询公共管廊基础信息列表
     */
    @SaCheckPermission("base:publicPipe:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipeVo> list(BasePublicPipeBo bo, PageQuery pageQuery) {
        return basePublicPipeService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("base:publicPipe:list")
    @GetMapping("/listAll")
    public R<List<BasePublicPipeVo>> listAll(BasePublicPipeBo bo) {
        return R.ok(basePublicPipeService.queryList(bo));
    }

    /**
     * 导出公共管廊基础信息列表
     */
    @SaCheckPermission("base:publicPipe:export")
    @Log(title = "公共管廊基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipeBo bo, HttpServletResponse response) {
        List<BasePublicPipeVo> list = basePublicPipeService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管廊基础信息", BasePublicPipeVo.class, response);
    }

    /**
     * 获取公共管廊基础信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipe:query")
    @GetMapping("/{id}")
    public R<BasePublicPipeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipeService.queryById(id));
    }

    /**
     * 新增公共管廊基础信息
     */
    @SaCheckPermission("base:publicPipe:add")
    @Log(title = "公共管廊基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipeBo bo) {
        return toAjax(basePublicPipeService.insertByBo(bo));
    }

    /**
     * 修改公共管廊基础信息
     */
    @SaCheckPermission("base:publicPipe:edit")
    @Log(title = "公共管廊基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipeBo bo) {
        return toAjax(basePublicPipeService.updateByBo(bo));
    }

    /**
     * 删除公共管廊基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipe:remove")
    @Log(title = "公共管廊基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipeService.deleteWithValidByIds(List.of(ids), true));
    }
}
