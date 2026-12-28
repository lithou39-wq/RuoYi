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
import org.dromara.domain.vo.UtilitiesInstrumentDataVo;
import org.dromara.domain.bo.UtilitiesInstrumentDataBo;
import org.dromara.service.IUtilitiesInstrumentDataService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 公用工程数据在线检测
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/utilities/instrumentData")
public class UtilitiesInstrumentDataController extends BaseController {

    private final IUtilitiesInstrumentDataService utilitiesInstrumentDataService;

    /**
     * 查询公用工程数据在线检测列表
     */
    @SaCheckPermission("utilities:instrumentData:list")
    @GetMapping("/list")
    public TableDataInfo<UtilitiesInstrumentDataVo> list(UtilitiesInstrumentDataBo bo, PageQuery pageQuery) {
        return utilitiesInstrumentDataService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出公用工程数据在线检测列表
     */
    @SaCheckPermission("utilities:instrumentData:export")
    @Log(title = "公用工程数据在线检测", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UtilitiesInstrumentDataBo bo, HttpServletResponse response) {
        List<UtilitiesInstrumentDataVo> list = utilitiesInstrumentDataService.queryList(bo);
        ExcelUtil.exportExcel(list, "公用工程数据在线检测", UtilitiesInstrumentDataVo.class, response);
    }

    /**
     * 获取公用工程数据在线检测详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("utilities:instrumentData:query")
    @GetMapping("/{id}")
    public R<UtilitiesInstrumentDataVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(utilitiesInstrumentDataService.queryById(id));
    }

    /**
     * 新增公用工程数据在线检测
     */
    @SaCheckPermission("utilities:instrumentData:add")
    @Log(title = "公用工程数据在线检测", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UtilitiesInstrumentDataBo bo) {
        return toAjax(utilitiesInstrumentDataService.insertByBo(bo));
    }

    /**
     * 修改公用工程数据在线检测
     */
    @SaCheckPermission("utilities:instrumentData:edit")
    @Log(title = "公用工程数据在线检测", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UtilitiesInstrumentDataBo bo) {
        return toAjax(utilitiesInstrumentDataService.updateByBo(bo));
    }

    /**
     * 删除公用工程数据在线检测
     *
     * @param ids 主键串
     */
    @SaCheckPermission("utilities:instrumentData:remove")
    @Log(title = "公用工程数据在线检测", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(utilitiesInstrumentDataService.deleteWithValidByIds(List.of(ids), true));
    }
}
