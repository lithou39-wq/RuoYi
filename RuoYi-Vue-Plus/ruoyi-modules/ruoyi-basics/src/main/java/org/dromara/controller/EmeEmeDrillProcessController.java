package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EduTrainPlanBo;
import org.dromara.domain.vo.EduTrainPlanVo;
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
import org.dromara.domain.vo.EmeEmeDrillProcessVo;
import org.dromara.domain.bo.EmeEmeDrillProcessBo;
import org.dromara.service.IEmeEmeDrillProcessService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急演练实施过程记录信息
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeDrillProcess")
public class EmeEmeDrillProcessController extends BaseController {

    private final IEmeEmeDrillProcessService emeEmeDrillProcessService;

    /**
     * 查询应急演练实施过程记录信息列表
     */
    @SaCheckPermission("eme:emeDrillProcess:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeDrillProcessVo> list(EmeEmeDrillProcessBo bo, PageQuery pageQuery) {
        return emeEmeDrillProcessService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeDrillProcess:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeDrillProcessVo>> listAll(EmeEmeDrillProcessBo bo) {
        return R.ok(emeEmeDrillProcessService.queryList(bo));
    }


    /**
     * 导出应急演练实施过程记录信息列表
     */
    @SaCheckPermission("eme:emeDrillProcess:export")
    @Log(title = "应急演练实施过程记录信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeDrillProcessBo bo, HttpServletResponse response) {
        List<EmeEmeDrillProcessVo> list = emeEmeDrillProcessService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急演练实施过程记录信息", EmeEmeDrillProcessVo.class, response);
    }

    /**
     * 获取应急演练实施过程记录信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeDrillProcess:query")
    @GetMapping("/{id}")
    public R<EmeEmeDrillProcessVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeDrillProcessService.queryById(id));
    }

    /**
     * 新增应急演练实施过程记录信息
     */
    @SaCheckPermission("eme:emeDrillProcess:add")
    @Log(title = "应急演练实施过程记录信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeDrillProcessBo bo) {
        return toAjax(emeEmeDrillProcessService.insertByBo(bo));
    }

    /**
     * 修改应急演练实施过程记录信息
     */
    @SaCheckPermission("eme:emeDrillProcess:edit")
    @Log(title = "应急演练实施过程记录信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeDrillProcessBo bo) {
        return toAjax(emeEmeDrillProcessService.updateByBo(bo));
    }

    /**
     * 删除应急演练实施过程记录信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeDrillProcess:remove")
    @Log(title = "应急演练实施过程记录信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeDrillProcessService.deleteWithValidByIds(List.of(ids), true));
    }
}
