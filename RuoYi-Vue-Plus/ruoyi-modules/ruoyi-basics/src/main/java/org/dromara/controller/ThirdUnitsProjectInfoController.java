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
import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.bo.ThirdUnitsProjectInfoBo;
import org.dromara.service.IThirdUnitsProjectInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位项目基本信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsProjectInfo")
public class ThirdUnitsProjectInfoController extends BaseController {

    private final IThirdUnitsProjectInfoService thirdUnitsProjectInfoService;

    /**
     * 查询第三方单位项目基本信息列表
     */
    @SaCheckPermission("third:unitsProjectInfo:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsProjectInfoVo> list(ThirdUnitsProjectInfoBo bo, PageQuery pageQuery) {
        return thirdUnitsProjectInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsProjectInfo:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsProjectInfoVo>> listAll(ThirdUnitsProjectInfoBo bo) {
        return R.ok(thirdUnitsProjectInfoService.queryList(bo));
    }

    /**
     * 导出第三方单位项目基本信息列表
     */
    @SaCheckPermission("third:unitsProjectInfo:export")
    @Log(title = "第三方单位项目基本信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsProjectInfoBo bo, HttpServletResponse response) {
        List<ThirdUnitsProjectInfoVo> list = thirdUnitsProjectInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位项目基本信息", ThirdUnitsProjectInfoVo.class, response);
    }

    /**
     * 获取第三方单位项目基本信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsProjectInfo:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsProjectInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsProjectInfoService.queryById(id));
    }

    /**
     * 新增第三方单位项目基本信息
     */
    @SaCheckPermission("third:unitsProjectInfo:add")
    @Log(title = "第三方单位项目基本信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsProjectInfoBo bo) {
        return toAjax(thirdUnitsProjectInfoService.insertByBo(bo));
    }

    /**
     * 修改第三方单位项目基本信息
     */
    @SaCheckPermission("third:unitsProjectInfo:edit")
    @Log(title = "第三方单位项目基本信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsProjectInfoBo bo) {
        return toAjax(thirdUnitsProjectInfoService.updateByBo(bo));
    }

    /**
     * 删除第三方单位项目基本信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsProjectInfo:remove")
    @Log(title = "第三方单位项目基本信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsProjectInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
