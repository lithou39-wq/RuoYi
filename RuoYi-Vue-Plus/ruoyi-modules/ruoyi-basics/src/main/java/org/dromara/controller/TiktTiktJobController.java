package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.ThirdUnitsViolationRecordsBo;
import org.dromara.domain.vo.ThirdUnitsViolationRecordsVo;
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
import org.dromara.domain.vo.TiktTiktJobVo;
import org.dromara.domain.bo.TiktTiktJobBo;
import org.dromara.service.ITiktTiktJobService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 特殊作业活动信息
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/tiktJob")
public class TiktTiktJobController extends BaseController {

    private final ITiktTiktJobService tiktTiktJobService;

    /**
     * 查询特殊作业活动信息列表
     */
    @SaCheckPermission("tikt:tiktJob:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTiktJobVo> list(TiktTiktJobBo bo, PageQuery pageQuery) {
        return tiktTiktJobService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:tiktJob:list")
    @GetMapping("/listAll")
    public R<List<TiktTiktJobVo>> listAll(TiktTiktJobBo bo) {
        return R.ok(tiktTiktJobService.queryList(bo));
    }

    /**
     * 导出特殊作业活动信息列表
     */
    @SaCheckPermission("tikt:tiktJob:export")
    @Log(title = "特殊作业活动信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTiktJobBo bo, HttpServletResponse response) {
        List<TiktTiktJobVo> list = tiktTiktJobService.queryList(bo);
        ExcelUtil.exportExcel(list, "特殊作业活动信息", TiktTiktJobVo.class, response);
    }

    /**
     * 获取特殊作业活动信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:tiktJob:query")
    @GetMapping("/{id}")
    public R<TiktTiktJobVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTiktJobService.queryById(id));
    }

    /**
     * 新增特殊作业活动信息
     */
    @SaCheckPermission("tikt:tiktJob:add")
    @Log(title = "特殊作业活动信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTiktJobBo bo) {
        return toAjax(tiktTiktJobService.insertByBo(bo));
    }

    /**
     * 修改特殊作业活动信息
     */
    @SaCheckPermission("tikt:tiktJob:edit")
    @Log(title = "特殊作业活动信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTiktJobBo bo) {
        return toAjax(tiktTiktJobService.updateByBo(bo));
    }

    /**
     * 删除特殊作业活动信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:tiktJob:remove")
    @Log(title = "特殊作业活动信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTiktJobService.deleteWithValidByIds(List.of(ids), true));
    }
}
