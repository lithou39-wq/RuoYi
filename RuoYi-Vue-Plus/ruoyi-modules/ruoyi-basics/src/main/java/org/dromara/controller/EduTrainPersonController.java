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
import org.dromara.domain.vo.EduTrainPersonVo;
import org.dromara.domain.bo.EduTrainPersonBo;
import org.dromara.service.IEduTrainPersonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 安全培训人员考试记录
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/edu/trainPerson")
public class EduTrainPersonController extends BaseController {

    private final IEduTrainPersonService eduTrainPersonService;

    /**
     * 查询安全培训人员考试记录列表
     */
    @SaCheckPermission("edu:trainPerson:list")
    @GetMapping("/list")
    public TableDataInfo<EduTrainPersonVo> list(EduTrainPersonBo bo, PageQuery pageQuery) {
        return eduTrainPersonService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出安全培训人员考试记录列表
     */
    @SaCheckPermission("edu:trainPerson:export")
    @Log(title = "安全培训人员考试记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EduTrainPersonBo bo, HttpServletResponse response) {
        List<EduTrainPersonVo> list = eduTrainPersonService.queryList(bo);
        ExcelUtil.exportExcel(list, "安全培训人员考试记录", EduTrainPersonVo.class, response);
    }

    /**
     * 获取安全培训人员考试记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("edu:trainPerson:query")
    @GetMapping("/{id}")
    public R<EduTrainPersonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(eduTrainPersonService.queryById(id));
    }

    /**
     * 新增安全培训人员考试记录
     */
    @SaCheckPermission("edu:trainPerson:add")
    @Log(title = "安全培训人员考试记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EduTrainPersonBo bo) {
        return toAjax(eduTrainPersonService.insertByBo(bo));
    }

    /**
     * 修改安全培训人员考试记录
     */
    @SaCheckPermission("edu:trainPerson:edit")
    @Log(title = "安全培训人员考试记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EduTrainPersonBo bo) {
        return toAjax(eduTrainPersonService.updateByBo(bo));
    }

    /**
     * 删除安全培训人员考试记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("edu:trainPerson:remove")
    @Log(title = "安全培训人员考试记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(eduTrainPersonService.deleteWithValidByIds(List.of(ids), true));
    }
}
