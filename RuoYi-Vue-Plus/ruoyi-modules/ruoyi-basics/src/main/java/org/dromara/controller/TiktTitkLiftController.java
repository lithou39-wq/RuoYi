package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.TiktTitkHighBo;
import org.dromara.domain.vo.TiktTitkHighVo;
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
import org.dromara.domain.vo.TiktTitkLiftVo;
import org.dromara.domain.bo.TiktTitkLiftBo;
import org.dromara.service.ITiktTitkLiftService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 吊装安全作业票
 *
 * @author Lion Li
 * @date 2026-04-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tikt/titkLift")
public class TiktTitkLiftController extends BaseController {

    private final ITiktTitkLiftService tiktTitkLiftService;

    /**
     * 查询吊装安全作业票列表
     */
    @SaCheckPermission("tikt:titkLift:list")
    @GetMapping("/list")
    public TableDataInfo<TiktTitkLiftVo> list(TiktTitkLiftBo bo, PageQuery pageQuery) {
        return tiktTitkLiftService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("tikt:titkLift:list")
    @GetMapping("/listAll")
    public R<List<TiktTitkLiftVo>> listAll(TiktTitkLiftBo bo) {
        return R.ok(tiktTitkLiftService.queryList(bo));
    }

    /**
     * 导出吊装安全作业票列表
     */
    @SaCheckPermission("tikt:titkLift:export")
    @Log(title = "吊装安全作业票", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TiktTitkLiftBo bo, HttpServletResponse response) {
        List<TiktTitkLiftVo> list = tiktTitkLiftService.queryList(bo);
        ExcelUtil.exportExcel(list, "吊装安全作业票", TiktTitkLiftVo.class, response);
    }

    /**
     * 导出吊装安全作业票Word文档
     */
    @SaCheckPermission("tikt:titkLift:export")
    @Log(title = "吊装安全作业票Word", businessType = BusinessType.EXPORT)
    @PostMapping("/exportWord/{id}")
    public void exportWord(@PathVariable Long id, HttpServletResponse response) {
        tiktTitkLiftService.exportWord(id, response);
    }

    /**
     * 获取吊装安全作业票详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("tikt:titkLift:query")
    @GetMapping("/{id}")
    public R<TiktTitkLiftVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tiktTitkLiftService.queryById(id));
    }

    /**
     * 新增吊装安全作业票
     */
    @SaCheckPermission("tikt:titkLift:add")
    @Log(title = "吊装安全作业票", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TiktTitkLiftBo bo) {
        return toAjax(tiktTitkLiftService.insertByBo(bo));
    }

    /**
     * 修改吊装安全作业票
     */
    @SaCheckPermission("tikt:titkLift:edit")
    @Log(title = "吊装安全作业票", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TiktTitkLiftBo bo) {
        return toAjax(tiktTitkLiftService.updateByBo(bo));
    }

    /**
     * 删除吊装安全作业票
     *
     * @param ids 主键串
     */
    @SaCheckPermission("tikt:titkLift:remove")
    @Log(title = "吊装安全作业票", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tiktTitkLiftService.deleteWithValidByIds(List.of(ids), true));
    }
}
