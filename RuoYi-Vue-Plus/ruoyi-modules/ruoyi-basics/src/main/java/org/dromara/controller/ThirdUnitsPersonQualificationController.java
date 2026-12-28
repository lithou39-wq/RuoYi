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
import org.dromara.domain.vo.ThirdUnitsPersonQualificationVo;
import org.dromara.domain.bo.ThirdUnitsPersonQualificationBo;
import org.dromara.service.IThirdUnitsPersonQualificationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方人员资质
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsPersonQualification")
public class ThirdUnitsPersonQualificationController extends BaseController {

    private final IThirdUnitsPersonQualificationService thirdUnitsPersonQualificationService;

    /**
     * 查询第三方人员资质列表
     */
    @SaCheckPermission("third:unitsPersonQualification:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsPersonQualificationVo> list(ThirdUnitsPersonQualificationBo bo, PageQuery pageQuery) {
        return thirdUnitsPersonQualificationService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsPersonQualification:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsPersonQualificationVo>> listAll(ThirdUnitsPersonQualificationBo bo) {
        return R.ok(thirdUnitsPersonQualificationService.queryList(bo));
    }

    /**
     * 导出第三方人员资质列表
     */
    @SaCheckPermission("third:unitsPersonQualification:export")
    @Log(title = "第三方人员资质", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsPersonQualificationBo bo, HttpServletResponse response) {
        List<ThirdUnitsPersonQualificationVo> list = thirdUnitsPersonQualificationService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方人员资质", ThirdUnitsPersonQualificationVo.class, response);
    }

    /**
     * 获取第三方人员资质详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsPersonQualification:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsPersonQualificationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsPersonQualificationService.queryById(id));
    }

    /**
     * 新增第三方人员资质
     */
    @SaCheckPermission("third:unitsPersonQualification:add")
    @Log(title = "第三方人员资质", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsPersonQualificationBo bo) {
        return toAjax(thirdUnitsPersonQualificationService.insertByBo(bo));
    }

    /**
     * 修改第三方人员资质
     */
    @SaCheckPermission("third:unitsPersonQualification:edit")
    @Log(title = "第三方人员资质", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsPersonQualificationBo bo) {
        return toAjax(thirdUnitsPersonQualificationService.updateByBo(bo));
    }

    /**
     * 删除第三方人员资质
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsPersonQualification:remove")
    @Log(title = "第三方人员资质", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsPersonQualificationService.deleteWithValidByIds(List.of(ids), true));
    }
}
