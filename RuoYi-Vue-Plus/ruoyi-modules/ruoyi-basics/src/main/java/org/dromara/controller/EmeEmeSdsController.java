package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeSdsBaseInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsBaseInfoRelVo;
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
import org.dromara.domain.vo.EmeEmeSdsVo;
import org.dromara.domain.bo.EmeEmeSdsBo;
import org.dromara.service.IEmeEmeSdsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急危化品库
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeSds")
public class EmeEmeSdsController extends BaseController {

    private final IEmeEmeSdsService emeEmeSdsService;

    /**
     * 查询应急危化品库列表
     */
    @SaCheckPermission("eme:emeSds:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeSdsVo> list(EmeEmeSdsBo bo, PageQuery pageQuery) {
        return emeEmeSdsService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeSds:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeSdsVo>> listAll(EmeEmeSdsBo bo) {
        return R.ok(emeEmeSdsService.queryList(bo));
    }

    /**
     * 导出应急危化品库列表
     */
    @SaCheckPermission("eme:emeSds:export")
    @Log(title = "应急危化品库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeSdsBo bo, HttpServletResponse response) {
        List<EmeEmeSdsVo> list = emeEmeSdsService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急危化品库", EmeEmeSdsVo.class, response);
    }

    /**
     * 获取应急危化品库详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeSds:query")
    @GetMapping("/{id}")
    public R<EmeEmeSdsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeSdsService.queryById(id));
    }

    /**
     * 新增应急危化品库
     */
    @SaCheckPermission("eme:emeSds:add")
    @Log(title = "应急危化品库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Long> add(@Validated(AddGroup.class) @RequestBody EmeEmeSdsBo bo) {
        return R.ok(emeEmeSdsService.insertByBo(bo));
    }

    /**
     * 修改应急危化品库
     */
    @SaCheckPermission("eme:emeSds:edit")
    @Log(title = "应急危化品库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeSdsBo bo) {
        return toAjax(emeEmeSdsService.updateByBo(bo));
    }

    /**
     * 删除应急危化品库
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeSds:remove")
    @Log(title = "应急危化品库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeSdsService.deleteWithValidByIds(List.of(ids), true));
    }
}
