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
import org.dromara.domain.vo.BaseSdsVo;
import org.dromara.domain.bo.BaseSdsBo;
import org.dromara.service.IBaseSdsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 重点监管化学品信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/sds")
public class BaseSdsController extends BaseController {

    private final IBaseSdsService baseSdsService;

    /**
     * 查询重点监管化学品信息列表
     */
    @SaCheckPermission("base:sds:list")
    @GetMapping("/list")
    public TableDataInfo<BaseSdsVo> list(BaseSdsBo bo, PageQuery pageQuery) {
        return baseSdsService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询重点监管化学品信息列表(不分页)
     */
    @SaCheckPermission("base:sds:list")
    @GetMapping("/listAll")
    public R<List<BaseSdsVo>> listAll(BaseSdsBo bo) {
        return R.ok(baseSdsService.queryList(bo));
    }

    /**
     * 导出重点监管化学品信息列表
     */
    @SaCheckPermission("base:sds:export")
    @Log(title = "重点监管化学品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseSdsBo bo, HttpServletResponse response) {
        List<BaseSdsVo> list = baseSdsService.queryList(bo);
        ExcelUtil.exportExcel(list, "重点监管化学品信息", BaseSdsVo.class, response);
    }

    /**
     * 获取重点监管化学品信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:sds:query")
    @GetMapping("/{id}")
    public R<BaseSdsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseSdsService.queryById(id));
    }

    /**
     * 新增重点监管化学品信息
     */
    @SaCheckPermission("base:sds:add")
    @Log(title = "重点监管化学品信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseSdsBo bo) {
        return toAjax(baseSdsService.insertByBo(bo));
    }

    /**
     * 修改重点监管化学品信息
     */
    @SaCheckPermission("base:sds:edit")
    @Log(title = "重点监管化学品信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseSdsBo bo) {
        return toAjax(baseSdsService.updateByBo(bo));
    }

    /**
     * 删除重点监管化学品信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:sds:remove")
    @Log(title = "重点监管化学品信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseSdsService.deleteWithValidByIds(List.of(ids), true));
    }
}
