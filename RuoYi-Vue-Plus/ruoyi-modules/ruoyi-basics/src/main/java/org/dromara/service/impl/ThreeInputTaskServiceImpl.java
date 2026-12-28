package org.dromara.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.ThreeInputTaskBo;
import org.dromara.domain.vo.ThreeInputTaskVo;
import org.dromara.domain.ThreeInputTask;
import org.dromara.mapper.ThreeInputTaskMapper;
import org.dromara.service.IThreeInputTaskService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 三录入-检查任务Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ThreeInputTaskServiceImpl implements IThreeInputTaskService {

    private final ThreeInputTaskMapper baseMapper;

    /**
     * 查询三录入-检查任务
     *
     * @param id 主键
     * @return 三录入-检查任务
     */
    @Override
    public ThreeInputTaskVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询三录入-检查任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查任务分页列表
     */
    @Override
    public TableDataInfo<ThreeInputTaskVo> queryPageList(ThreeInputTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ThreeInputTask> lqw = buildQueryWrapper(bo);
        Page<ThreeInputTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三录入-检查任务列表
     *
     * @param bo 查询条件
     * @return 三录入-检查任务列表
     */
    @Override
    public List<ThreeInputTaskVo> queryList(ThreeInputTaskBo bo) {
        LambdaQueryWrapper<ThreeInputTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ThreeInputTask> buildQueryWrapper(ThreeInputTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ThreeInputTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ThreeInputTask::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getGovTaskId()), ThreeInputTask::getGovTaskId, bo.getGovTaskId());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), ThreeInputTask::getTaskName, bo.getTaskName());
        lqw.eq(bo.getTaskStartTime() != null, ThreeInputTask::getTaskStartTime, bo.getTaskStartTime());
        lqw.eq(bo.getTaskEndTime() != null, ThreeInputTask::getTaskEndTime, bo.getTaskEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskContent()), ThreeInputTask::getTaskContent, bo.getTaskContent());
        lqw.eq(bo.getTaskType() != null, ThreeInputTask::getTaskType, bo.getTaskType());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ThreeInputTask::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三录入-检查任务
     *
     * @param bo 三录入-检查任务
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ThreeInputTaskBo bo) {
        ThreeInputTask add = MapstructUtils.convert(bo, ThreeInputTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三录入-检查任务
     *
     * @param bo 三录入-检查任务
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ThreeInputTaskBo bo) {
        ThreeInputTask update = MapstructUtils.convert(bo, ThreeInputTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ThreeInputTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除三录入-检查任务信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
