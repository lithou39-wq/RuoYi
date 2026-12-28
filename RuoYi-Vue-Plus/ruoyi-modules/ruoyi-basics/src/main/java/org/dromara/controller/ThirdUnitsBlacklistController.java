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
import org.dromara.domain.vo.ThirdUnitsBlacklistVo;
import org.dromara.domain.bo.ThirdUnitsBlacklistBo;
import org.dromara.service.IThirdUnitsBlacklistService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 黑名单管理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsBlacklist")
public class ThirdUnitsBlacklistController extends BaseController {

    private final IThirdUnitsBlacklistService thirdUnitsBlacklistService;

    /**
     * 查询黑名单管理列表
     */
    @SaCheckPermission("third:unitsBlacklist:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsBlacklistVo> list(ThirdUnitsBlacklistBo bo, PageQuery pageQuery) {
        return thirdUnitsBlacklistService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsBlacklist:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsBlacklistVo>> listAll(ThirdUnitsBlacklistBo bo) {
        return R.ok(thirdUnitsBlacklistService.queryList(bo));
    }

    /**
     * 导出黑名单管理列表
     */
    @SaCheckPermission("third:unitsBlacklist:export")
    @Log(title = "黑名单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsBlacklistBo bo, HttpServletResponse response) {
        List<ThirdUnitsBlacklistVo> list = thirdUnitsBlacklistService.queryList(bo);
        ExcelUtil.exportExcel(list, "黑名单管理", ThirdUnitsBlacklistVo.class, response);
    }

    /**
     * 获取黑名单管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsBlacklist:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsBlacklistVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsBlacklistService.queryById(id));
    }

    /**
     * 新增黑名单管理
     */
    @SaCheckPermission("third:unitsBlacklist:add")
    @Log(title = "黑名单管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsBlacklistBo bo) {
        return toAjax(thirdUnitsBlacklistService.insertByBo(bo));
    }

    /**
     * 修改黑名单管理
     */
    @SaCheckPermission("third:unitsBlacklist:edit")
    @Log(title = "黑名单管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsBlacklistBo bo) {
        return toAjax(thirdUnitsBlacklistService.updateByBo(bo));
    }

    /**
     * 删除黑名单管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsBlacklist:remove")
    @Log(title = "黑名单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsBlacklistService.deleteWithValidByIds(List.of(ids), true));
    }
}
