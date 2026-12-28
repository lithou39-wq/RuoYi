package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.domain.vo.EmeEmeWarehouseVo;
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
import org.dromara.domain.vo.EmeEmeTeamVo;
import org.dromara.domain.bo.EmeEmeTeamBo;
import org.dromara.service.IEmeEmeTeamService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 应急救援队伍
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/eme/emeTeam")
public class EmeEmeTeamController extends BaseController {

    private final IEmeEmeTeamService emeEmeTeamService;

    /**
     * 查询应急救援队伍列表
     */
    @SaCheckPermission("eme:emeTeam:list")
    @GetMapping("/list")
    public TableDataInfo<EmeEmeTeamVo> list(EmeEmeTeamBo bo, PageQuery pageQuery) {
        return emeEmeTeamService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询列表(不分页)
     */
    @SaCheckPermission("eme:emeTeam:list")
    @GetMapping("/listAll")
    public R<List<EmeEmeTeamVo>> listAll(EmeEmeTeamBo bo) {
        return R.ok(emeEmeTeamService.queryList(bo));
    }

    /**
     * 导出应急救援队伍列表
     */
    @SaCheckPermission("eme:emeTeam:export")
    @Log(title = "应急救援队伍", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EmeEmeTeamBo bo, HttpServletResponse response) {
        List<EmeEmeTeamVo> list = emeEmeTeamService.queryList(bo);
        ExcelUtil.exportExcel(list, "应急救援队伍", EmeEmeTeamVo.class, response);
    }

    /**
     * 获取应急救援队伍详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("eme:emeTeam:query")
    @GetMapping("/{id}")
    public R<EmeEmeTeamVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(emeEmeTeamService.queryById(id));
    }

    /**
     * 新增应急救援队伍
     */
    @SaCheckPermission("eme:emeTeam:add")
    @Log(title = "应急救援队伍", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EmeEmeTeamBo bo) {
        return toAjax(emeEmeTeamService.insertByBo(bo));
    }

    /**
     * 修改应急救援队伍
     */
    @SaCheckPermission("eme:emeTeam:edit")
    @Log(title = "应急救援队伍", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EmeEmeTeamBo bo) {
        return toAjax(emeEmeTeamService.updateByBo(bo));
    }

    /**
     * 删除应急救援队伍
     *
     * @param ids 主键串
     */
    @SaCheckPermission("eme:emeTeam:remove")
    @Log(title = "应急救援队伍", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(emeEmeTeamService.deleteWithValidByIds(List.of(ids), true));
    }
}
