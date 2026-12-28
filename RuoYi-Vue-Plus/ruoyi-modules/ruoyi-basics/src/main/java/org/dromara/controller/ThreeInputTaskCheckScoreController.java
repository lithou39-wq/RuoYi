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
import org.dromara.domain.vo.ThreeInputTaskCheckScoreVo;
import org.dromara.domain.bo.ThreeInputTaskCheckScoreBo;
import org.dromara.service.IThreeInputTaskCheckScoreService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 三录入-检查项评分细则信息
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/three/inputTaskCheckScore")
public class ThreeInputTaskCheckScoreController extends BaseController {

    private final IThreeInputTaskCheckScoreService threeInputTaskCheckScoreService;

    /**
     * 查询三录入-检查项评分细则信息列表
     */
    @SaCheckPermission("three:inputTaskCheckScore:list")
    @GetMapping("/list")
    public TableDataInfo<ThreeInputTaskCheckScoreVo> list(ThreeInputTaskCheckScoreBo bo, PageQuery pageQuery) {
        return threeInputTaskCheckScoreService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出三录入-检查项评分细则信息列表
     */
    @SaCheckPermission("three:inputTaskCheckScore:export")
    @Log(title = "三录入-检查项评分细则信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThreeInputTaskCheckScoreBo bo, HttpServletResponse response) {
        List<ThreeInputTaskCheckScoreVo> list = threeInputTaskCheckScoreService.queryList(bo);
        ExcelUtil.exportExcel(list, "三录入-检查项评分细则信息", ThreeInputTaskCheckScoreVo.class, response);
    }

    /**
     * 获取三录入-检查项评分细则信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("three:inputTaskCheckScore:query")
    @GetMapping("/{id}")
    public R<ThreeInputTaskCheckScoreVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(threeInputTaskCheckScoreService.queryById(id));
    }

    /**
     * 新增三录入-检查项评分细则信息
     */
    @SaCheckPermission("three:inputTaskCheckScore:add")
    @Log(title = "三录入-检查项评分细则信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThreeInputTaskCheckScoreBo bo) {
        return toAjax(threeInputTaskCheckScoreService.insertByBo(bo));
    }

    /**
     * 修改三录入-检查项评分细则信息
     */
    @SaCheckPermission("three:inputTaskCheckScore:edit")
    @Log(title = "三录入-检查项评分细则信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThreeInputTaskCheckScoreBo bo) {
        return toAjax(threeInputTaskCheckScoreService.updateByBo(bo));
    }

    /**
     * 删除三录入-检查项评分细则信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("three:inputTaskCheckScore:remove")
    @Log(title = "三录入-检查项评分细则信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(threeInputTaskCheckScoreService.deleteWithValidByIds(List.of(ids), true));
    }
}
