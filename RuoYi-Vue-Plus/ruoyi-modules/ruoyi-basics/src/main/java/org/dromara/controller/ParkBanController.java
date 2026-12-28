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
import org.dromara.domain.vo.ParkBanVo;
import org.dromara.domain.bo.ParkBanBo;
import org.dromara.service.IParkBanService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 禁限控目录
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/park/ban")
public class ParkBanController extends BaseController {

    private final IParkBanService parkBanService;

    /**
     * 查询禁限控目录列表
     */
    @SaCheckPermission("park:ban:list")
    @GetMapping("/list")
    public TableDataInfo<ParkBanVo> list(ParkBanBo bo, PageQuery pageQuery) {
        return parkBanService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出禁限控目录列表
     */
    @SaCheckPermission("park:ban:export")
    @Log(title = "禁限控目录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ParkBanBo bo, HttpServletResponse response) {
        List<ParkBanVo> list = parkBanService.queryList(bo);
        ExcelUtil.exportExcel(list, "禁限控目录", ParkBanVo.class, response);
    }

    /**
     * 获取禁限控目录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("park:ban:query")
    @GetMapping("/{id}")
    public R<ParkBanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(parkBanService.queryById(id));
    }

    /**
     * 新增禁限控目录
     */
    @SaCheckPermission("park:ban:add")
    @Log(title = "禁限控目录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ParkBanBo bo) {
        return toAjax(parkBanService.insertByBo(bo));
    }

    /**
     * 修改禁限控目录
     */
    @SaCheckPermission("park:ban:edit")
    @Log(title = "禁限控目录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ParkBanBo bo) {
        return toAjax(parkBanService.updateByBo(bo));
    }

    /**
     * 删除禁限控目录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("park:ban:remove")
    @Log(title = "禁限控目录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(parkBanService.deleteWithValidByIds(List.of(ids), true));
    }
}
