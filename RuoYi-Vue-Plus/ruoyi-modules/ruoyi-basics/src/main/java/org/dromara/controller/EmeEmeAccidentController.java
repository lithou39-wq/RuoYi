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
import org.dromara.domain.vo.EmeEmeAccidentVo;
import org.dromara.domain.bo.EmeEmeAccidentBo;
import org.dromara.service.IEmeEmeAccidentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 事故事件信息
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeAccident")
public class EmeEmeAccidentController extends BaseController {

    private final IEmeEmeAccidentService emeEmeAccidentService;

    /**
     * 查询事故事件信息列表
     */
    @SaCheckPermission("eme:emeAccident:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeAccidentVo> list(EmeEmeAccidentBo bo, PageQuery pageQuery) {
        return emeEmeAccidentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出事故事件信息列表
     */
    @SaCheckPermission("eme:emeAccident:export")
    @Log(title = "事故事件信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeAccidentBo bo, HttpServletResponse response) {
        List<EmeEmeAccidentVo> list = emeEmeAccidentService.queryList(bo);
        ExcelUtil.exportExcel(list, "事故事件信息", EmeEmeAccidentVo.class, response);
    }

    /**
     * 获取事故事件信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeAccident:query")
    @GetMapping("/{id}")
    public R<EmeEmeAccidentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeAccidentService.queryById(id));
    }

    /**
     * 新增事故事件信息
     */
    @SaCheckPermission("eme:emeAccident:add")
    @Log(title = "事故事件信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeAccidentBo bo) {
        return toAjax(emeEmeAccidentService.insertByBo(bo));
    }

    /**
     * 修改事故事件信息
     */
    @SaCheckPermission("eme:emeAccident:edit")
    @Log(title = "事故事件信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeAccidentBo bo) {
        return toAjax(emeEmeAccidentService.updateByBo(bo));
    }

    @SaCheckPermission("eme:emeAccident:edit")
    @Log(title = "事故事件信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/updateStatus")
        public R<Void> updateStatus(@RequestParam Long accidentStatus, @RequestParam Long id) {
        EmeEmeAccidentBo bo = new EmeEmeAccidentBo();
        bo.setId(id);
        bo.setAccidentStatus(accidentStatus);
        return toAjax(emeEmeAccidentService.updateByBo(bo));
    }

    /**
     * 删除事故事件信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeAccident:remove")
    @Log(title = "事故事件信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeAccidentService.deleteWithValidByIds(List.of(ids), true));
    }
}
