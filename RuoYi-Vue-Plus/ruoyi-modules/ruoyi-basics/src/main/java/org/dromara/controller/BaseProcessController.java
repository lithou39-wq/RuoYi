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
import org.dromara.domain.vo.BaseProcessVo;
import org.dromara.domain.bo.BaseProcessBo;
import org.dromara.service.IBaseProcessService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重点监管工艺信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/process")
public class BaseProcessController extends BaseController {

    private final IBaseProcessService baseProcessService;

    /**
     * 查询重点监管工艺信息列表
     */
    @SaCheckPermission("base:process:list")
    @GetMapping("/list")
    public TableDataInfo<BaseProcessVo> list(BaseProcessBo bo, PageQuery pageQuery) {
        return baseProcessService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询重点监管工艺信息列表(不分页)
     */
    @SaCheckPermission("base:process:list")
    @GetMapping("/listAll")
    public R<List<BaseProcessVo>> listAll(BaseProcessBo bo) {
        return R.ok(baseProcessService.queryList(bo));
    }

    /**
     * 导出重点监管工艺信息列表
     */
    @SaCheckPermission("base:process:export")
    @Log(title = "重点监管工艺信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseProcessBo bo, HttpServletResponse response) {
        List<BaseProcessVo> list = baseProcessService.queryList(bo);
        ExcelUtil.exportExcel(list, "重点监管工艺信息", BaseProcessVo.class, response);
    }

    /**
     * 获取重点监管工艺信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:process:query")
    @GetMapping("/{id}")
    public R<BaseProcessVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseProcessService.queryById(id));
    }

    /**
     * 新增重点监管工艺信息
     */
    @SaCheckPermission("base:process:add")
    @Log(title = "重点监管工艺信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseProcessBo bo) {
        return toAjax(baseProcessService.insertByBo(bo));
    }

    /**
     * 修改重点监管工艺信息
     */
    @SaCheckPermission("base:process:edit")
    @Log(title = "重点监管工艺信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseProcessBo bo) {
        return toAjax(baseProcessService.updateByBo(bo));
    }

    /**
     * 删除重点监管工艺信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:process:remove")
    @Log(title = "重点监管工艺信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseProcessService.deleteWithValidByIds(List.of(ids), true));
    }
}
