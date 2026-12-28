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
import org.dromara.domain.vo.ThirdUnitsQualificationVo;
import org.dromara.domain.bo.ThirdUnitsQualificationBo;
import org.dromara.service.IThirdUnitsQualificationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位资质
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsQualification")
public class ThirdUnitsQualificationController extends BaseController {

    private final IThirdUnitsQualificationService thirdUnitsQualificationService;

    /**
     * 查询第三方单位资质列表
     */
    @SaCheckPermission("third:unitsQualification:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsQualificationVo> list(ThirdUnitsQualificationBo bo, PageQuery pageQuery) {
        return thirdUnitsQualificationService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsQualification:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsQualificationVo>> listAll(ThirdUnitsQualificationBo bo) {
        return R.ok(thirdUnitsQualificationService.queryList(bo));
    }

    /**
     * 导出第三方单位资质列表
     */
    @SaCheckPermission("third:unitsQualification:export")
    @Log(title = "第三方单位资质", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsQualificationBo bo, HttpServletResponse response) {
        List<ThirdUnitsQualificationVo> list = thirdUnitsQualificationService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位资质", ThirdUnitsQualificationVo.class, response);
    }

    /**
     * 获取第三方单位资质详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsQualification:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsQualificationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsQualificationService.queryById(id));
    }

    /**
     * 新增第三方单位资质
     */
    @SaCheckPermission("third:unitsQualification:add")
    @Log(title = "第三方单位资质", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsQualificationBo bo) {
        return toAjax(thirdUnitsQualificationService.insertByBo(bo));
    }

    /**
     * 修改第三方单位资质
     */
    @SaCheckPermission("third:unitsQualification:edit")
    @Log(title = "第三方单位资质", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsQualificationBo bo) {
        return toAjax(thirdUnitsQualificationService.updateByBo(bo));
    }

    /**
     * 删除第三方单位资质
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsQualification:remove")
    @Log(title = "第三方单位资质", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsQualificationService.deleteWithValidByIds(List.of(ids), true));
    }
}
