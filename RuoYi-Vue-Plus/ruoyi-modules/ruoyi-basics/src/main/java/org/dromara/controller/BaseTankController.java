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
import org.dromara.domain.vo.BaseTankVo;
import org.dromara.domain.bo.BaseTankBo;
import org.dromara.service.IBaseTankService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 储罐
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/tank")
public class BaseTankController extends BaseController {

    private final IBaseTankService baseTankService;

    /**
     * 查询储罐列表
     */
    @SaCheckPermission("base:tank:list")
    @GetMapping("/list")
    public TableDataInfo<BaseTankVo> list(BaseTankBo bo, PageQuery pageQuery) {
        return baseTankService.queryPageList(bo, pageQuery);
    }

    /**
     * 查列表(不分页)
     */
    @SaCheckPermission("base:tank:list")
    @GetMapping("/listAll")
    public R<List<BaseTankVo>> listAll(BaseTankBo bo) {
        return R.ok(baseTankService.queryList(bo));
    }

    /**
     * 导出储罐列表
     */
    @SaCheckPermission("base:tank:export")
    @Log(title = "储罐", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseTankBo bo, HttpServletResponse response) {
        List<BaseTankVo> list = baseTankService.queryList(bo);
        ExcelUtil.exportExcel(list, "储罐", BaseTankVo.class, response);
    }

    /**
     * 获取储罐详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:tank:query")
    @GetMapping("/{id}")
    public R<BaseTankVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseTankService.queryById(id));
    }

    /**
     * 新增储罐
     */
    @SaCheckPermission("base:tank:add")
    @Log(title = "储罐", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseTankBo bo) {
        return toAjax(baseTankService.insertByBo(bo));
    }

    /**
     * 修改储罐
     */
    @SaCheckPermission("base:tank:edit")
    @Log(title = "储罐", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseTankBo bo) {
        return toAjax(baseTankService.updateByBo(bo));
    }

    /**
     * 删除储罐
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:tank:remove")
    @Log(title = "储罐", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseTankService.deleteWithValidByIds(List.of(ids), true));
    }
}
