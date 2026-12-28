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
import org.dromara.domain.vo.BaseTankAreaVo;
import org.dromara.domain.bo.BaseTankAreaBo;
import org.dromara.service.IBaseTankAreaService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 罐区
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/tankArea")
public class BaseTankAreaController extends BaseController {

    private final IBaseTankAreaService baseTankAreaService;

    /**
     * 查询罐区列表
     */
    @SaCheckPermission("base:tankArea:list")
    @GetMapping("/list")
    public TableDataInfo<BaseTankAreaVo> list(BaseTankAreaBo bo, PageQuery pageQuery) {
        return baseTankAreaService.queryPageList(bo, pageQuery);
    }

    /**
     * 查列表(不分页)
     */
    @SaCheckPermission("base:tankArea:list")
    @GetMapping("/listAll")
    public R<List<BaseTankAreaVo>> listAll(BaseTankAreaBo bo) {
        return R.ok(baseTankAreaService.queryList(bo));
    }

    /**
     * 导出罐区列表
     */
    @SaCheckPermission("base:tankArea:export")
    @Log(title = "罐区", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseTankAreaBo bo, HttpServletResponse response) {
        List<BaseTankAreaVo> list = baseTankAreaService.queryList(bo);
        ExcelUtil.exportExcel(list, "罐区", BaseTankAreaVo.class, response);
    }

    /**
     * 获取罐区详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:tankArea:query")
    @GetMapping("/{id}")
    public R<BaseTankAreaVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseTankAreaService.queryById(id));
    }

    /**
     * 新增罐区
     */
    @SaCheckPermission("base:tankArea:add")
    @Log(title = "罐区", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseTankAreaBo bo) {
        return toAjax(baseTankAreaService.insertByBo(bo));
    }

    /**
     * 修改罐区
     */
    @SaCheckPermission("base:tankArea:edit")
    @Log(title = "罐区", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseTankAreaBo bo) {
        return toAjax(baseTankAreaService.updateByBo(bo));
    }

    /**
     * 删除罐区
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:tankArea:remove")
    @Log(title = "罐区", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseTankAreaService.deleteWithValidByIds(List.of(ids), true));
    }
}
