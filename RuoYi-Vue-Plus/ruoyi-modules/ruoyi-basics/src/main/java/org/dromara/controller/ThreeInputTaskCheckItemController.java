package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.ThreeInputTaskBo;
import org.dromara.domain.vo.ThreeInputTaskVo;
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
import org.dromara.domain.vo.ThreeInputTaskCheckItemVo;
import org.dromara.domain.bo.ThreeInputTaskCheckItemBo;
import org.dromara.service.IThreeInputTaskCheckItemService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 三录入-检查项信息
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/three/inputTaskCheckItem")
public class ThreeInputTaskCheckItemController extends BaseController {

    private final IThreeInputTaskCheckItemService threeInputTaskCheckItemService;

    /**
     * 查询三录入-检查项信息列表
     */
    @SaCheckPermission("three:inputTaskCheckItem:list")
    @GetMapping("/list")
    public TableDataInfo<ThreeInputTaskCheckItemVo> list(ThreeInputTaskCheckItemBo bo, PageQuery pageQuery) {
        return threeInputTaskCheckItemService.queryPageList(bo, pageQuery);
    }

    /**
     * 数据列表(不分页)
     */
    @SaCheckPermission("three:inputTaskCheckItem:list")
    @GetMapping("/listAll")
    public R<List<ThreeInputTaskCheckItemVo>> listAll(ThreeInputTaskCheckItemBo bo) {
        return R.ok(threeInputTaskCheckItemService.queryList(bo));
    }

    /**
     * 导出三录入-检查项信息列表
     */
    @SaCheckPermission("three:inputTaskCheckItem:export")
    @Log(title = "三录入-检查项信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ThreeInputTaskCheckItemBo bo, HttpServletResponse response) {
        List<ThreeInputTaskCheckItemVo> list = threeInputTaskCheckItemService.queryList(bo);
        ExcelUtil.exportExcel(list, "三录入-检查项信息", ThreeInputTaskCheckItemVo.class, response);
    }

    /**
     * 获取三录入-检查项信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("three:inputTaskCheckItem:query")
    @GetMapping("/{id}")
    public R<ThreeInputTaskCheckItemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(threeInputTaskCheckItemService.queryById(id));
    }

    /**
     * 新增三录入-检查项信息
     */
    @SaCheckPermission("three:inputTaskCheckItem:add")
    @Log(title = "三录入-检查项信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ThreeInputTaskCheckItemBo bo) {
        return toAjax(threeInputTaskCheckItemService.insertByBo(bo));
    }

    /**
     * 修改三录入-检查项信息
     */
    @SaCheckPermission("three:inputTaskCheckItem:edit")
    @Log(title = "三录入-检查项信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ThreeInputTaskCheckItemBo bo) {
        return toAjax(threeInputTaskCheckItemService.updateByBo(bo));
    }

    /**
     * 删除三录入-检查项信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("three:inputTaskCheckItem:remove")
    @Log(title = "三录入-检查项信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(threeInputTaskCheckItemService.deleteWithValidByIds(List.of(ids), true));
    }
}
