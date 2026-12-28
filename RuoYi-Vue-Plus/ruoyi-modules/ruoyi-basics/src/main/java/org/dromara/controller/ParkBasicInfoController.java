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
import org.dromara.domain.vo.ParkBasicInfoVo;
import org.dromara.domain.bo.ParkBasicInfoBo;
import org.dromara.service.IParkBasicInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 园区基础信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/park/basicInfo")
public class ParkBasicInfoController extends BaseController {

    private final IParkBasicInfoService parkBasicInfoService;

    /**
     * 查询园区基础信息列表
     */
    @SaCheckPermission("park:basicInfo:list")
    @GetMapping("/list")
    public TableDataInfo<ParkBasicInfoVo> list(ParkBasicInfoBo bo, PageQuery pageQuery) {
        return parkBasicInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出园区基础信息列表
     */
    @SaCheckPermission("park:basicInfo:export")
    @Log(title = "园区基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ParkBasicInfoBo bo, HttpServletResponse response) {
        List<ParkBasicInfoVo> list = parkBasicInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "园区基础信息", ParkBasicInfoVo.class, response);
    }

    /**
     * 获取园区基础信息详细信息
     *
     */
    @SaCheckPermission("park:basicInfo:query")
    @GetMapping("/get")
    public R<ParkBasicInfoVo> getInfo() {
        return R.ok(parkBasicInfoService.queryById());
    }

    /**
     * 新增园区基础信息
     */
    @SaCheckPermission("park:basicInfo:add")
    @Log(title = "园区基础信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ParkBasicInfoBo bo) {
        return toAjax(parkBasicInfoService.insertByBo(bo));
    }

    /**
     * 修改园区基础信息
     */
    @SaCheckPermission("park:basicInfo:edit")
    @Log(title = "园区基础信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ParkBasicInfoBo bo) {
        return toAjax(parkBasicInfoService.updateByBo(bo));
    }

    /**
     * 删除园区基础信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("park:basicInfo:remove")
    @Log(title = "园区基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(parkBasicInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
