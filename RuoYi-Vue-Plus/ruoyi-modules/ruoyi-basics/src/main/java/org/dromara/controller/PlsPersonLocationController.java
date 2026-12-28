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
import org.dromara.domain.vo.PlsPersonLocationVo;
import org.dromara.domain.bo.PlsPersonLocationBo;
import org.dromara.service.IPlsPersonLocationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 人员实时定位数据
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/pls/personLocation")
public class PlsPersonLocationController extends BaseController {

    private final IPlsPersonLocationService plsPersonLocationService;

    /**
     * 查询人员实时定位数据列表
     */
    @SaCheckPermission("pls:personLocation:list")
    @GetMapping("/list")
    public TableDataInfo<PlsPersonLocationVo> list(PlsPersonLocationBo bo, PageQuery pageQuery) {
        return plsPersonLocationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出人员实时定位数据列表
     */
    @SaCheckPermission("pls:personLocation:export")
    @Log(title = "人员实时定位数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PlsPersonLocationBo bo, HttpServletResponse response) {
        List<PlsPersonLocationVo> list = plsPersonLocationService.queryList(bo);
        ExcelUtil.exportExcel(list, "人员实时定位数据", PlsPersonLocationVo.class, response);
    }

    /**
     * 获取人员实时定位数据详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("pls:personLocation:query")
    @GetMapping("/{id}")
    public R<PlsPersonLocationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(plsPersonLocationService.queryById(id));
    }

    /**
     * 新增人员实时定位数据
     */
    @SaCheckPermission("pls:personLocation:add")
    @Log(title = "人员实时定位数据", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PlsPersonLocationBo bo) {
        return toAjax(plsPersonLocationService.insertByBo(bo));
    }

    /**
     * 修改人员实时定位数据
     */
    @SaCheckPermission("pls:personLocation:edit")
    @Log(title = "人员实时定位数据", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PlsPersonLocationBo bo) {
        return toAjax(plsPersonLocationService.updateByBo(bo));
    }

    /**
     * 删除人员实时定位数据
     *
     * @param ids 主键串
     */
    @SaCheckPermission("pls:personLocation:remove")
    @Log(title = "人员实时定位数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(plsPersonLocationService.deleteWithValidByIds(List.of(ids), true));
    }
}
