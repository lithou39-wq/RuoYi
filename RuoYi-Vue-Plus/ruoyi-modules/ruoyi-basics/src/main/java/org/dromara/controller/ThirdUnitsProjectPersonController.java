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
import org.dromara.domain.vo.ThirdUnitsProjectPersonVo;
import org.dromara.domain.bo.ThirdUnitsProjectPersonBo;
import org.dromara.service.IThirdUnitsProjectPersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位项目人员
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsProjectPerson")
public class ThirdUnitsProjectPersonController extends BaseController {

    private final IThirdUnitsProjectPersonService thirdUnitsProjectPersonService;

    /**
     * 查询第三方单位项目人员列表
     */
    @SaCheckPermission("third:unitsProjectPerson:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsProjectPersonVo> list(ThirdUnitsProjectPersonBo bo, PageQuery pageQuery) {
        return thirdUnitsProjectPersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsProjectPerson:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsProjectPersonVo>> listAll(ThirdUnitsProjectPersonBo bo) {
        return R.ok(thirdUnitsProjectPersonService.queryList(bo));
    }

    /**
     * 导出第三方单位项目人员列表
     */
    @SaCheckPermission("third:unitsProjectPerson:export")
    @Log(title = "第三方单位项目人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsProjectPersonBo bo, HttpServletResponse response) {
        List<ThirdUnitsProjectPersonVo> list = thirdUnitsProjectPersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位项目人员", ThirdUnitsProjectPersonVo.class, response);
    }

    /**
     * 获取第三方单位项目人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsProjectPerson:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsProjectPersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsProjectPersonService.queryById(id));
    }

    /**
     * 新增第三方单位项目人员
     */
    @SaCheckPermission("third:unitsProjectPerson:add")
    @Log(title = "第三方单位项目人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsProjectPersonBo bo) {
        return toAjax(thirdUnitsProjectPersonService.insertByBo(bo));
    }

    /**
     * 修改第三方单位项目人员
     */
    @SaCheckPermission("third:unitsProjectPerson:edit")
    @Log(title = "第三方单位项目人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsProjectPersonBo bo) {
        return toAjax(thirdUnitsProjectPersonService.updateByBo(bo));
    }

    /**
     * 删除第三方单位项目人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsProjectPerson:remove")
    @Log(title = "第三方单位项目人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsProjectPersonService.deleteWithValidByIds(List.of(ids), true));
    }
}
