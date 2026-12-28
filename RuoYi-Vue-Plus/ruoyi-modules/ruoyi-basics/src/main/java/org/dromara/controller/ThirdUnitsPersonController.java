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
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.domain.bo.ThirdUnitsPersonBo;
import org.dromara.service.IThirdUnitsPersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位人员
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsPerson")
public class ThirdUnitsPersonController extends BaseController {

    private final IThirdUnitsPersonService thirdUnitsPersonService;

    /**
     * 查询第三方单位人员列表
     */
    @SaCheckPermission("third:unitsPerson:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsPersonVo> list(ThirdUnitsPersonBo bo, PageQuery pageQuery) {
        return thirdUnitsPersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsPerson:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsPersonVo>> listAll(ThirdUnitsPersonBo bo) {
        return R.ok(thirdUnitsPersonService.queryList(bo));
    }

    /**
     * 导出第三方单位人员列表
     */
    @SaCheckPermission("third:unitsPerson:export")
    @Log(title = "第三方单位人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsPersonBo bo, HttpServletResponse response) {
        List<ThirdUnitsPersonVo> list = thirdUnitsPersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位人员", ThirdUnitsPersonVo.class, response);
    }

    /**
     * 获取第三方单位人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsPerson:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsPersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsPersonService.queryById(id));
    }

    /**
     * 新增第三方单位人员
     */
    @SaCheckPermission("third:unitsPerson:add")
    @Log(title = "第三方单位人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsPersonBo bo) {
        return toAjax(thirdUnitsPersonService.insertByBo(bo));
    }

    /**
     * 修改第三方单位人员
     */
    @SaCheckPermission("third:unitsPerson:edit")
    @Log(title = "第三方单位人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsPersonBo bo) {
        return toAjax(thirdUnitsPersonService.updateByBo(bo));
    }

    /**
     * 删除第三方单位人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsPerson:remove")
    @Log(title = "第三方单位人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsPersonService.deleteWithValidByIds(List.of(ids), true));
    }
}
