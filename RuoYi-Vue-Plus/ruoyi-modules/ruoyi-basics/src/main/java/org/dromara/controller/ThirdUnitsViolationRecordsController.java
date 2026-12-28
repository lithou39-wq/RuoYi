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
import org.dromara.domain.vo.ThirdUnitsViolationRecordsVo;
import org.dromara.domain.bo.ThirdUnitsViolationRecordsBo;
import org.dromara.service.IThirdUnitsViolationRecordsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 第三方违规记录登记
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsViolationRecords")
public class ThirdUnitsViolationRecordsController extends BaseController {

    private final IThirdUnitsViolationRecordsService thirdUnitsViolationRecordsService;

    /**
     * 查询第三方违规记录登记列表
     */
    @SaCheckPermission("third:unitsViolationRecords:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsViolationRecordsVo> list(ThirdUnitsViolationRecordsBo bo, PageQuery pageQuery) {
        return thirdUnitsViolationRecordsService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsViolationRecords:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsViolationRecordsVo>> listAll(ThirdUnitsViolationRecordsBo bo) {
        return R.ok(thirdUnitsViolationRecordsService.queryList(bo));
    }

    /**
     * 导出第三方违规记录登记列表
     */
    @SaCheckPermission("third:unitsViolationRecords:export")
    @Log(title = "第三方违规记录登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsViolationRecordsBo bo, HttpServletResponse response) {
        List<ThirdUnitsViolationRecordsVo> list = thirdUnitsViolationRecordsService.queryList(bo);
        ExcelUtil.exportExcel(list, "第三方违规记录登记", ThirdUnitsViolationRecordsVo.class, response);
    }

    /**
     * 获取第三方违规记录登记详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsViolationRecords:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsViolationRecordsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsViolationRecordsService.queryById(id));
    }

    /**
     * 新增第三方违规记录登记
     */
    @SaCheckPermission("third:unitsViolationRecords:add")
    @Log(title = "第三方违规记录登记", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsViolationRecordsBo bo) {
        return toAjax(thirdUnitsViolationRecordsService.insertByBo(bo));
    }

    /**
     * 修改第三方违规记录登记
     */
    @SaCheckPermission("third:unitsViolationRecords:edit")
    @Log(title = "第三方违规记录登记", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsViolationRecordsBo bo) {
        return toAjax(thirdUnitsViolationRecordsService.updateByBo(bo));
    }

    /**
     * 删除第三方违规记录登记
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsViolationRecords:remove")
    @Log(title = "第三方违规记录登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsViolationRecordsService.deleteWithValidByIds(List.of(ids), true));
    }
}
