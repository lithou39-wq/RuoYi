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
import org.dromara.domain.vo.BasePublicPipeInspectionVo;
import org.dromara.domain.bo.BasePublicPipeInspectionBo;
import org.dromara.service.IBasePublicPipeInspectionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管廊巡检记录
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipeInspection")
public class BasePublicPipeInspectionController extends BaseController {

    private final IBasePublicPipeInspectionService basePublicPipeInspectionService;

    /**
     * 查询公共管廊巡检记录列表
     */
    @SaCheckPermission("base:publicPipeInspection:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipeInspectionVo> list(BasePublicPipeInspectionBo bo, PageQuery pageQuery) {
        return basePublicPipeInspectionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公共管廊巡检记录列表
     */
    @SaCheckPermission("base:publicPipeInspection:export")
    @Log(title = "公共管廊巡检记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipeInspectionBo bo, HttpServletResponse response) {
        List<BasePublicPipeInspectionVo> list = basePublicPipeInspectionService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管廊巡检记录", BasePublicPipeInspectionVo.class, response);
    }

    /**
     * 获取公共管廊巡检记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipeInspection:query")
    @GetMapping("/{id}")
    public R<BasePublicPipeInspectionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipeInspectionService.queryById(id));
    }

    /**
     * 新增公共管廊巡检记录
     */
    @SaCheckPermission("base:publicPipeInspection:add")
    @Log(title = "公共管廊巡检记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipeInspectionBo bo) {
        return toAjax(basePublicPipeInspectionService.insertByBo(bo));
    }

    /**
     * 修改公共管廊巡检记录
     */
    @SaCheckPermission("base:publicPipeInspection:edit")
    @Log(title = "公共管廊巡检记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipeInspectionBo bo) {
        return toAjax(basePublicPipeInspectionService.updateByBo(bo));
    }

    /**
     * 删除公共管廊巡检记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipeInspection:remove")
    @Log(title = "公共管廊巡检记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipeInspectionService.deleteWithValidByIds(List.of(ids), true));
    }
}
