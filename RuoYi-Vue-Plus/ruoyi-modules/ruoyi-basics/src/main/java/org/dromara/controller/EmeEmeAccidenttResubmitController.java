package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmePlanInfoBo;
import org.dromara.domain.vo.EmeEmePlanInfoVo;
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
import org.dromara.domain.vo.EmeEmeAccidenttResubmitVo;
import org.dromara.domain.bo.EmeEmeAccidenttResubmitBo;
import org.dromara.service.IEmeEmeAccidenttResubmitService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 事故续报记录
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeAccidenttResubmit")
public class EmeEmeAccidenttResubmitController extends BaseController {

    private final IEmeEmeAccidenttResubmitService emeEmeAccidenttResubmitService;

    /**
     * 查询事故续报记录列表
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeAccidenttResubmitVo> list(EmeEmeAccidenttResubmitBo bo, PageQuery pageQuery) {
        return emeEmeAccidenttResubmitService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeAccidenttResubmitVo>> listAll(EmeEmeAccidenttResubmitBo bo) {
        return R.ok(emeEmeAccidenttResubmitService.queryList(bo));
    }

    /**
     * 导出事故续报记录列表
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:export")
    @Log(title = "事故续报记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeAccidenttResubmitBo bo, HttpServletResponse response) {
        List<EmeEmeAccidenttResubmitVo> list = emeEmeAccidenttResubmitService.queryList(bo);
        ExcelUtil.exportExcel(list, "事故续报记录", EmeEmeAccidenttResubmitVo.class, response);
    }

    /**
     * 获取事故续报记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:query")
    @GetMapping("/{id}")
    public R<EmeEmeAccidenttResubmitVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeAccidenttResubmitService.queryById(id));
    }

    /**
     * 新增事故续报记录
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:add")
    @Log(title = "事故续报记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeAccidenttResubmitBo bo) {
        return toAjax(emeEmeAccidenttResubmitService.insertByBo(bo));
    }

    /**
     * 修改事故续报记录
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:edit")
    @Log(title = "事故续报记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeAccidenttResubmitBo bo) {
        return toAjax(emeEmeAccidenttResubmitService.updateByBo(bo));
    }

    /**
     * 删除事故续报记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeAccidenttResubmit:remove")
    @Log(title = "事故续报记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeAccidenttResubmitService.deleteWithValidByIds(List.of(ids), true));
    }
}
