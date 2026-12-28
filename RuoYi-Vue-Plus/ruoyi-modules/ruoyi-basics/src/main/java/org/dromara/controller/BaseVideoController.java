package org.dromara.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.domain.bo.BaseTankBo;
import org.dromara.domain.vo.BaseTankVo;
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
import org.dromara.domain.vo.BaseVideoVo;
import org.dromara.domain.bo.BaseVideoBo;
import org.dromara.service.IBaseVideoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 视频监控设备信息
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/base/video")
public class BaseVideoController extends BaseController {

    private final IBaseVideoService baseVideoService;

    /**
     * 查询视频监控设备信息列表
     */
    @SaCheckPermission("base:video:list")
    @GetMapping("/list")
    public TableDataInfo<BaseVideoVo> list(BaseVideoBo bo, PageQuery pageQuery) {
        return baseVideoService.queryPageList(bo, pageQuery);
    }

    /**
     * 查列表(不分页)
     */
    @SaCheckPermission("base:video:list")
    @GetMapping("/listAll")
    public R<List<BaseVideoVo>> listAll(BaseVideoBo bo) {
        return R.ok(baseVideoService.queryList(bo));
    }

    /**
     * 导出视频监控设备信息列表
     */
    @SaCheckPermission("base:video:export")
    @Log(title = "视频监控设备信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BaseVideoBo bo, HttpServletResponse response) {
        List<BaseVideoVo> list = baseVideoService.queryList(bo);
        ExcelUtil.exportExcel(list, "视频监控设备信息", BaseVideoVo.class, response);
    }

    /**
     * 获取视频监控设备信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("base:video:query")
    @GetMapping("/{id}")
    public R<BaseVideoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(baseVideoService.queryById(id));
    }

    /**
     * 新增视频监控设备信息
     */
    @SaCheckPermission("base:video:add")
    @Log(title = "视频监控设备信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BaseVideoBo bo) {
        return toAjax(baseVideoService.insertByBo(bo));
    }

    /**
     * 修改视频监控设备信息
     */
    @SaCheckPermission("base:video:edit")
    @Log(title = "视频监控设备信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BaseVideoBo bo) {
        return toAjax(baseVideoService.updateByBo(bo));
    }

    /**
     * 删除视频监控设备信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("base:video:remove")
    @Log(title = "视频监控设备信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(baseVideoService.deleteWithValidByIds(List.of(ids), true));
    }
}
