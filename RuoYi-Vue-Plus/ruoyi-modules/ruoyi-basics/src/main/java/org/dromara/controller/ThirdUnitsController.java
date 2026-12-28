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
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.bo.ThirdUnitsBo;
import org.dromara.service.IThirdUnitsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/units")
public class ThirdUnitsController extends BaseController {

    private final IThirdUnitsService thirdUnitsService;

    /**
     * 查询第三方单位列表
     */
    @SaCheckPermission("third:units:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsVo> list(ThirdUnitsBo bo, PageQuery pageQuery) {
        return thirdUnitsService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:units:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsVo>> listAll(ThirdUnitsBo bo) {
        return R.ok(thirdUnitsService.queryList(bo));
    }

    /**
     * 导出第三方单位列表
     */
    @SaCheckPermission("third:units:export")
    @Log(title = "第三方单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsBo bo, HttpServletResponse response) {
        List<ThirdUnitsVo> list = thirdUnitsService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位", ThirdUnitsVo.class, response);
    }

    /**
     * 获取第三方单位详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:units:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsService.queryById(id));
    }

    /**
     * 新增第三方单位
     */
    @SaCheckPermission("third:units:add")
    @Log(title = "第三方单位", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsBo bo) {
        return toAjax(thirdUnitsService.insertByBo(bo));
    }

    /**
     * 修改第三方单位
     */
    @SaCheckPermission("third:units:edit")
    @Log(title = "第三方单位", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsBo bo) {
        return toAjax(thirdUnitsService.updateByBo(bo));
    }

    /**
     * 删除第三方单位
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:units:remove")
    @Log(title = "第三方单位", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsService.deleteWithValidByIds(List.of(ids), true));
    }
}
