package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.BaseVideoBo;
import org.dromara.domain.vo.BaseVideoVo;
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
import org.dromara.domain.vo.BaseSensorVo;
import org.dromara.domain.bo.BaseSensorBo;
import org.dromara.service.IBaseSensorService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 传感器基础
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/sensor")
public class BaseSensorController extends BaseController {

    private final IBaseSensorService baseSensorService;

    /**
     * 查询传感器基础列表
     */
    @SaCheckPermission("base:sensor:list")
    @GetMapping("/list")
    public TableDataInfo<BaseSensorVo> list(BaseSensorBo bo, PageQuery pageQuery) {
        return baseSensorService.queryPageList(bo, pageQuery);
    }

    /**
     * 查列表(不分页)
     */
    @SaCheckPermission("base:sensor:list")
    @GetMapping("/listAll")
    public R<List<BaseSensorVo>> listAll(BaseSensorBo bo) {
        return R.ok(baseSensorService.queryList(bo));
    }

    /**
     * 导出传感器基础列表
     */
    @SaCheckPermission("base:sensor:export")
    @Log(title = "传感器基础", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseSensorBo bo, HttpServletResponse response) {
        List<BaseSensorVo> list = baseSensorService.queryList(bo);
        ExcelUtil.exportExcel(list, "传感器基础", BaseSensorVo.class, response);
    }

    /**
     * 获取传感器基础详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:sensor:query")
    @GetMapping("/{id}")
    public R<BaseSensorVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseSensorService.queryById(id));
    }

    /**
     * 新增传感器基础
     */
    @SaCheckPermission("base:sensor:add")
    @Log(title = "传感器基础", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseSensorBo bo) {
        return toAjax(baseSensorService.insertByBo(bo));
    }

    /**
     * 修改传感器基础
     */
    @SaCheckPermission("base:sensor:edit")
    @Log(title = "传感器基础", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseSensorBo bo) {
        return toAjax(baseSensorService.updateByBo(bo));
    }

    /**
     * 删除传感器基础
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:sensor:remove")
    @Log(title = "传感器基础", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseSensorService.deleteWithValidByIds(List.of(ids), true));
    }
}
