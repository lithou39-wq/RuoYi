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
import org.dromara.domain.vo.BasePublicPipeSensorVo;
import org.dromara.domain.bo.BasePublicPipeSensorBo;
import org.dromara.service.IBasePublicPipeSensorService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公共管廊检测指标
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/publicPipeSensor")
public class BasePublicPipeSensorController extends BaseController {

    private final IBasePublicPipeSensorService basePublicPipeSensorService;

    /**
     * 查询公共管廊检测指标列表
     */
    @SaCheckPermission("base:publicPipeSensor:list")
    @GetMapping("/list")
    public TableDataInfo<BasePublicPipeSensorVo> list(BasePublicPipeSensorBo bo, PageQuery pageQuery) {
        return basePublicPipeSensorService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公共管廊检测指标列表
     */
    @SaCheckPermission("base:publicPipeSensor:export")
    @Log(title = "公共管廊检测指标", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BasePublicPipeSensorBo bo, HttpServletResponse response) {
        List<BasePublicPipeSensorVo> list = basePublicPipeSensorService.queryList(bo);
        ExcelUtil.exportExcel(list, "公共管廊检测指标", BasePublicPipeSensorVo.class, response);
    }

    /**
     * 获取公共管廊检测指标详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:publicPipeSensor:query")
    @GetMapping("/{id}")
    public R<BasePublicPipeSensorVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(basePublicPipeSensorService.queryById(id));
    }

    /**
     * 新增公共管廊检测指标
     */
    @SaCheckPermission("base:publicPipeSensor:add")
    @Log(title = "公共管廊检测指标", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BasePublicPipeSensorBo bo) {
        return toAjax(basePublicPipeSensorService.insertByBo(bo));
    }

    /**
     * 修改公共管廊检测指标
     */
    @SaCheckPermission("base:publicPipeSensor:edit")
    @Log(title = "公共管廊检测指标", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BasePublicPipeSensorBo bo) {
        return toAjax(basePublicPipeSensorService.updateByBo(bo));
    }

    /**
     * 删除公共管廊检测指标
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:publicPipeSensor:remove")
    @Log(title = "公共管廊检测指标", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(basePublicPipeSensorService.deleteWithValidByIds(List.of(ids), true));
    }
}
