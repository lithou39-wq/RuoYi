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
import org.dromara.domain.vo.ThirdUnitsBlacklistPersonVo;
import org.dromara.domain.bo.ThirdUnitsBlacklistPersonBo;
import org.dromara.service.IThirdUnitsBlacklistPersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 黑名单管理-人员
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/third/unitsBlacklistPerson")
public class ThirdUnitsBlacklistPersonController extends BaseController {

    private final IThirdUnitsBlacklistPersonService thirdUnitsBlacklistPersonService;

    /**
     * 查询黑名单管理-人员列表
     */
    @SaCheckPermission("third:unitsBlacklistPerson:list")
    @GetMapping("/list")
    public TableDataInfo<ThirdUnitsBlacklistPersonVo> list(ThirdUnitsBlacklistPersonBo bo, PageQuery pageQuery) {
        return thirdUnitsBlacklistPersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("third:unitsBlacklistPerson:list")
    @GetMapping("/listAll")
    public R<List<ThirdUnitsBlacklistPersonVo>> listAll(ThirdUnitsBlacklistPersonBo bo) {
        return R.ok(thirdUnitsBlacklistPersonService.queryList(bo));
    }

    /**
     * 导出黑名单管理-人员列表
     */
    @SaCheckPermission("third:unitsBlacklistPerson:export")
    @Log(title = "黑名单管理-人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThirdUnitsBlacklistPersonBo bo, HttpServletResponse response) {
        List<ThirdUnitsBlacklistPersonVo> list = thirdUnitsBlacklistPersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "黑名单管理-人员", ThirdUnitsBlacklistPersonVo.class, response);
    }

    /**
     * 获取黑名单管理-人员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("third:unitsBlacklistPerson:query")
    @GetMapping("/{id}")
    public R<ThirdUnitsBlacklistPersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(thirdUnitsBlacklistPersonService.queryById(id));
    }

    /**
     * 新增黑名单管理-人员
     */
    @SaCheckPermission("third:unitsBlacklistPerson:add")
    @Log(title = "黑名单管理-人员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThirdUnitsBlacklistPersonBo bo) {
        return toAjax(thirdUnitsBlacklistPersonService.insertByBo(bo));
    }

    /**
     * 修改黑名单管理-人员
     */
    @SaCheckPermission("third:unitsBlacklistPerson:edit")
    @Log(title = "黑名单管理-人员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThirdUnitsBlacklistPersonBo bo) {
        return toAjax(thirdUnitsBlacklistPersonService.updateByBo(bo));
    }

    /**
     * 删除黑名单管理-人员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("third:unitsBlacklistPerson:remove")
    @Log(title = "黑名单管理-人员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(thirdUnitsBlacklistPersonService.deleteWithValidByIds(List.of(ids), true));
    }
}
