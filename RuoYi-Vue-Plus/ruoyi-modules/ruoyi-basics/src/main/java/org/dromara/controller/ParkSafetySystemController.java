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
import org.dromara.domain.vo.ParkSafetySystemVo;
import org.dromara.domain.bo.ParkSafetySystemBo;
import org.dromara.service.IParkSafetySystemService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 园区安全管理体系
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/park/safetySystem")
public class ParkSafetySystemController extends BaseController {

    private final IParkSafetySystemService parkSafetySystemService;

    /**
     * 查询园区安全管理体系列表
     */
    @SaCheckPermission("park:safetySystem:list")
    @GetMapping("/list")
    public TableDataInfo<ParkSafetySystemVo> list(ParkSafetySystemBo bo, PageQuery pageQuery) {
        return parkSafetySystemService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出园区安全管理体系列表
     */
    @SaCheckPermission("park:safetySystem:export")
    @Log(title = "园区安全管理体系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ParkSafetySystemBo bo, HttpServletResponse response) {
        List<ParkSafetySystemVo> list = parkSafetySystemService.queryList(bo);
        ExcelUtil.exportExcel(list, "园区安全管理体系", ParkSafetySystemVo.class, response);
    }

    /**
     * 获取园区安全管理体系详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("park:safetySystem:query")
    @GetMapping("/{id}")
    public R<ParkSafetySystemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(parkSafetySystemService.queryById(id));
    }

    /**
     * 新增园区安全管理体系
     */
    @SaCheckPermission("park:safetySystem:add")
    @Log(title = "园区安全管理体系", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ParkSafetySystemBo bo) {
        return toAjax(parkSafetySystemService.insertByBo(bo));
    }

    /**
     * 修改园区安全管理体系
     */
    @SaCheckPermission("park:safetySystem:edit")
    @Log(title = "园区安全管理体系", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ParkSafetySystemBo bo) {
        return toAjax(parkSafetySystemService.updateByBo(bo));
    }

    /**
     * 删除园区安全管理体系
     *
     * @param ids 主键串
     */
    @SaCheckPermission("park:safetySystem:remove")
    @Log(title = "园区安全管理体系", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(parkSafetySystemService.deleteWithValidByIds(List.of(ids), true));
    }
}
