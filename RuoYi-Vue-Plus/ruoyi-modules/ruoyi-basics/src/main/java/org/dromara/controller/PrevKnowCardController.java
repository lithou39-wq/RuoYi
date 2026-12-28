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
import org.dromara.domain.vo.PrevKnowCardVo;
import org.dromara.domain.bo.PrevKnowCardBo;
import org.dromara.service.IPrevKnowCardService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 三卡信息-应知卡
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/prev/knowCard")
public class PrevKnowCardController extends BaseController {

    private final IPrevKnowCardService prevKnowCardService;

    /**
     * 查询三卡信息-应知卡列表
     */
    @SaCheckPermission("prev:knowCard:list")
    @GetMapping("/list")
    public TableDataInfo<PrevKnowCardVo> list(PrevKnowCardBo bo, PageQuery pageQuery) {
        return prevKnowCardService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出三卡信息-应知卡列表
     */
    @SaCheckPermission("prev:knowCard:export")
    @Log(title = "三卡信息-应知卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PrevKnowCardBo bo, HttpServletResponse response) {
        List<PrevKnowCardVo> list = prevKnowCardService.queryList(bo);
        ExcelUtil.exportExcel(list, "三卡信息-应知卡", PrevKnowCardVo.class, response);
    }

    /**
     * 获取三卡信息-应知卡详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("prev:knowCard:query")
    @GetMapping("/{id}")
    public R<PrevKnowCardVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(prevKnowCardService.queryById(id));
    }

    /**
     * 新增三卡信息-应知卡
     */
    @SaCheckPermission("prev:knowCard:add")
    @Log(title = "三卡信息-应知卡", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PrevKnowCardBo bo) {
        return toAjax(prevKnowCardService.insertByBo(bo));
    }

    /**
     * 修改三卡信息-应知卡
     */
    @SaCheckPermission("prev:knowCard:edit")
    @Log(title = "三卡信息-应知卡", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PrevKnowCardBo bo) {
        return toAjax(prevKnowCardService.updateByBo(bo));
    }

    /**
     * 删除三卡信息-应知卡
     *
     * @param ids 主键串
     */
    @SaCheckPermission("prev:knowCard:remove")
    @Log(title = "三卡信息-应知卡", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(prevKnowCardService.deleteWithValidByIds(List.of(ids), true));
    }
}
