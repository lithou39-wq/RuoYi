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
import org.dromara.domain.vo.ThirdUnitsServiceRecordVo;
import org.dromara.domain.bo.ThirdUnitsServiceRecordBo;
import org.dromara.service.IThirdUnitsServiceRecordService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方单位服务记录登记
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsServiceRecord")
public class ThirdUnitsServiceRecordController extends BaseController {

    private final IThirdUnitsServiceRecordService thirdUnitsServiceRecordService;

    /**
     * 查询第三方单位服务记录登记列表
     */
    @SaCheckPermission("third:unitsServiceRecord:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsServiceRecordVo> list(ThirdUnitsServiceRecordBo bo, PageQuery pageQuery) {
        return thirdUnitsServiceRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsServiceRecord:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsServiceRecordVo>> listAll(ThirdUnitsServiceRecordBo bo) {
        return R.ok(thirdUnitsServiceRecordService.queryList(bo));
    }

    /**
     * 导出第三方单位服务记录登记列表
     */
    @SaCheckPermission("third:unitsServiceRecord:export")
    @Log(title = "第三方单位服务记录登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsServiceRecordBo bo, HttpServletResponse response) {
        List<ThirdUnitsServiceRecordVo> list = thirdUnitsServiceRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方单位服务记录登记", ThirdUnitsServiceRecordVo.class, response);
    }

    /**
     * 获取第三方单位服务记录登记详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsServiceRecord:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsServiceRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsServiceRecordService.queryById(id));
    }

    /**
     * 新增第三方单位服务记录登记
     */
    @SaCheckPermission("third:unitsServiceRecord:add")
    @Log(title = "第三方单位服务记录登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsServiceRecordBo bo) {
        return toAjax(thirdUnitsServiceRecordService.insertByBo(bo));
    }

    /**
     * 修改第三方单位服务记录登记
     */
    @SaCheckPermission("third:unitsServiceRecord:edit")
    @Log(title = "第三方单位服务记录登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsServiceRecordBo bo) {
        return toAjax(thirdUnitsServiceRecordService.updateByBo(bo));
    }

    /**
     * 删除第三方单位服务记录登记
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsServiceRecord:remove")
    @Log(title = "第三方单位服务记录登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsServiceRecordService.deleteWithValidByIds(List.of(ids), true));
    }
}
