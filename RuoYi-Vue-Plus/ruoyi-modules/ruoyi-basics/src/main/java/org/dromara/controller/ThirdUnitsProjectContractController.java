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
import org.dromara.domain.vo.ThirdUnitsProjectContractVo;
import org.dromara.domain.bo.ThirdUnitsProjectContractBo;
import org.dromara.service.IThirdUnitsProjectContractService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位项目合同
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsProjectContract")
public class ThirdUnitsProjectContractController extends BaseController {

    private final IThirdUnitsProjectContractService thirdUnitsProjectContractService;

    /**
     * 查询第三方单位项目合同列表
     */
    @SaCheckPermission("third:unitsProjectContract:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsProjectContractVo> list(ThirdUnitsProjectContractBo bo, PageQuery pageQuery) {
        return thirdUnitsProjectContractService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsProjectContract:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsProjectContractVo>> listAll(ThirdUnitsProjectContractBo bo) {
        return R.ok(thirdUnitsProjectContractService.queryList(bo));
    }

    /**
     * 导出第三方单位项目合同列表
     */
    @SaCheckPermission("third:unitsProjectContract:export")
    @Log(title = "第三方单位项目合同", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsProjectContractBo bo, HttpServletResponse response) {
        List<ThirdUnitsProjectContractVo> list = thirdUnitsProjectContractService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位项目合同", ThirdUnitsProjectContractVo.class, response);
    }

    /**
     * 获取第三方单位项目合同详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsProjectContract:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsProjectContractVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsProjectContractService.queryById(id));
    }

    /**
     * 新增第三方单位项目合同
     */
    @SaCheckPermission("third:unitsProjectContract:add")
    @Log(title = "第三方单位项目合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsProjectContractBo bo) {
        return toAjax(thirdUnitsProjectContractService.insertByBo(bo));
    }

    /**
     * 修改第三方单位项目合同
     */
    @SaCheckPermission("third:unitsProjectContract:edit")
    @Log(title = "第三方单位项目合同", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsProjectContractBo bo) {
        return toAjax(thirdUnitsProjectContractService.updateByBo(bo));
    }

    /**
     * 删除第三方单位项目合同
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsProjectContract:remove")
    @Log(title = "第三方单位项目合同", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsProjectContractService.deleteWithValidByIds(List.of(ids), true));
    }
}
