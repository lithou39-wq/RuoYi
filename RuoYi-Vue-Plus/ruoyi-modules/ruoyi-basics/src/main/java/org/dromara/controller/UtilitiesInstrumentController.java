package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkSpaceBo;
import org.dromara.domain.vo.TiktTitkSpaceVo;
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
import org.dromara.domain.vo.UtilitiesInstrumentVo;
import org.dromara.domain.bo.UtilitiesInstrumentBo;
import org.dromara.service.IUtilitiesInstrumentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公用工程仪信息
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/utilities/instrument")
public class UtilitiesInstrumentController extends BaseController {

    private final IUtilitiesInstrumentService utilitiesInstrumentService;

    /**
     * 查询公用工程仪信息列表
     */
    @SaCheckPermission("utilities:instrument:list")
    @GetMapping("/list")
    public TableDataInfo<UtilitiesInstrumentVo> list(UtilitiesInstrumentBo bo, PageQuery pageQuery) {
        return utilitiesInstrumentService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("utilities:instrument:list")
    @GetMapping("/listAll")
    public R<List<UtilitiesInstrumentVo>> listAll(UtilitiesInstrumentBo bo) {
        return R.ok(utilitiesInstrumentService.queryList(bo));
    }


    /**
     * 导出公用工程仪信息列表
     */
    @SaCheckPermission("utilities:instrument:export")
    @Log(title = "公用工程仪信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UtilitiesInstrumentBo bo, HttpServletResponse response) {
        List<UtilitiesInstrumentVo> list = utilitiesInstrumentService.queryList(bo);
        ExcelUtil.exportExcel(list, "公用工程仪信息", UtilitiesInstrumentVo.class, response);
    }

    /**
     * 获取公用工程仪信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("utilities:instrument:query")
    @GetMapping("/{id}")
    public R<UtilitiesInstrumentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(utilitiesInstrumentService.queryById(id));
    }

    /**
     * 新增公用工程仪信息
     */
    @SaCheckPermission("utilities:instrument:add")
    @Log(title = "公用工程仪信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UtilitiesInstrumentBo bo) {
        return toAjax(utilitiesInstrumentService.insertByBo(bo));
    }

    /**
     * 修改公用工程仪信息
     */
    @SaCheckPermission("utilities:instrument:edit")
    @Log(title = "公用工程仪信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UtilitiesInstrumentBo bo) {
        return toAjax(utilitiesInstrumentService.updateByBo(bo));
    }

    /**
     * 删除公用工程仪信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("utilities:instrument:remove")
    @Log(title = "公用工程仪信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(utilitiesInstrumentService.deleteWithValidByIds(List.of(ids), true));
    }
}
