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
import org.dromara.domain.vo.ThirdUnitsSafetyTrainingVo;
import org.dromara.domain.bo.ThirdUnitsSafetyTrainingBo;
import org.dromara.service.IThirdUnitsSafetyTrainingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位安全教育培训记录
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsSafetyTraining")
public class ThirdUnitsSafetyTrainingController extends BaseController {

    private final IThirdUnitsSafetyTrainingService thirdUnitsSafetyTrainingService;

    /**
     * 查询第三方单位安全教育培训记录列表
     */
    @SaCheckPermission("third:unitsSafetyTraining:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsSafetyTrainingVo> list(ThirdUnitsSafetyTrainingBo bo, PageQuery pageQuery) {
        return thirdUnitsSafetyTrainingService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsSafetyTraining:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsSafetyTrainingVo>> listAll(ThirdUnitsSafetyTrainingBo bo) {
        return R.ok(thirdUnitsSafetyTrainingService.queryList(bo));
    }

    /**
     * 导出第三方单位安全教育培训记录列表
     */
    @SaCheckPermission("third:unitsSafetyTraining:export")
    @Log(title = "第三方单位安全教育培训记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsSafetyTrainingBo bo, HttpServletResponse response) {
        List<ThirdUnitsSafetyTrainingVo> list = thirdUnitsSafetyTrainingService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位安全教育培训记录", ThirdUnitsSafetyTrainingVo.class, response);
    }

    /**
     * 获取第三方单位安全教育培训记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsSafetyTraining:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsSafetyTrainingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsSafetyTrainingService.queryById(id));
    }

    /**
     * 新增第三方单位安全教育培训记录
     */
    @SaCheckPermission("third:unitsSafetyTraining:add")
    @Log(title = "第三方单位安全教育培训记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsSafetyTrainingBo bo) {
        return toAjax(thirdUnitsSafetyTrainingService.insertByBo(bo));
    }

    /**
     * 修改第三方单位安全教育培训记录
     */
    @SaCheckPermission("third:unitsSafetyTraining:edit")
    @Log(title = "第三方单位安全教育培训记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsSafetyTrainingBo bo) {
        return toAjax(thirdUnitsSafetyTrainingService.updateByBo(bo));
    }

    /**
     * 删除第三方单位安全教育培训记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsSafetyTraining:remove")
    @Log(title = "第三方单位安全教育培训记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsSafetyTrainingService.deleteWithValidByIds(List.of(ids), true));
    }
}
