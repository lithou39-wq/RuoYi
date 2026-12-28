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
import org.dromara.domain.bo.EmeEmePlanTaskBo;
import org.dromara.domain.vo.EmeEmePlanTaskVo;
import org.dromara.domain.EmeEmePlanTask;
import org.dromara.mapper.EmeEmePlanTaskMapper;
import org.dromara.service.IEmeEmePlanTaskService;

import cn.hutool.core.collection.CollUtil;
import org.dromara.mapper.EmeEmeSdsMapper;
import org.dromara.mapper.EmeEmeMaterialMapper;
import org.dromara.mapper.EmeEmeExpertMapper;
import org.dromara.mapper.EmeEmeTeamMapper;
import org.dromara.mapper.EmeEmeInstitutionMapper;
import org.dromara.mapper.EmeEmeRescuePathMapper;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 预案节点任务Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmePlanTaskServiceImpl implements IEmeEmePlanTaskService {

    private final EmeEmePlanTaskMapper baseMapper;
    private final EmeEmeSdsMapper sdsMapper;
    private final EmeEmeMaterialMapper materialMapper;
    private final EmeEmeExpertMapper expertMapper;
    private final EmeEmeTeamMapper teamMapper;
    private final EmeEmeInstitutionMapper institutionMapper;
    private final EmeEmeRescuePathMapper rescuePathMapper;

    /**
     * 查询预案节点任务
     *
     * @param id 主键
     * @return 预案节点任务
     */
    @Override
    public EmeEmePlanTaskVo queryById(Long id){
        EmeEmePlanTaskVo vo = baseMapper.selectVoById(id);
        fillExtraInfo(vo);
        return vo;
    }

    /**
     * 分页查询预案节点任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 预案节点任务分页列表
     */
    @Override
    public TableDataInfo<EmeEmePlanTaskVo> queryPageList(EmeEmePlanTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmePlanTask> lqw = buildQueryWrapper(bo);
        Page<EmeEmePlanTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraInfo(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的预案节点任务列表
     *
     * @param bo 查询条件
     * @return 预案节点任务列表
     */
    @Override
    public List<EmeEmePlanTaskVo> queryList(EmeEmePlanTaskBo bo) {
        LambdaQueryWrapper<EmeEmePlanTask> lqw = buildQueryWrapper(bo);
        List<EmeEmePlanTaskVo> list = baseMapper.selectVoList(lqw);
        fillExtraInfo(list);
        return list;
    }

    private void fillExtraInfo(EmeEmePlanTaskVo vo) {
        if (vo != null) {
            fillExtraInfo(java.util.Collections.singletonList(vo));
        }
    }

    private void fillExtraInfo(List<EmeEmePlanTaskVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (EmeEmePlanTaskVo vo : list) {
            if (vo != null && vo.getType() != null && vo.getRelationId() != null) {
                Long type = vo.getType();
                Long relationId = vo.getRelationId();
                if (type == 1L) {
                    vo.setSdsVo(sdsMapper.selectVoById(relationId));
                } else if (type == 2L) {
                    vo.setEmeEmeMaterialVo(materialMapper.selectVoById(relationId));
                } else if (type == 3L) {
                    vo.setEmeEmeExpert(expertMapper.selectById(relationId));
                } else if (type == 4L) {
                    vo.setEmeEmeTeamVo(teamMapper.selectVoById(relationId));
                } else if (type == 5L) {
                    vo.setEmeEmeInstitution(institutionMapper.selectById(relationId));
                } else if (type == 6L) {
                    vo.setEmeEmeRescuePathVo(rescuePathMapper.selectVoById(relationId));
                }
            }
        }
    }

    private LambdaQueryWrapper<EmeEmePlanTask> buildQueryWrapper(EmeEmePlanTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmePlanTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmePlanTask::getId);
        lqw.eq(bo.getPlanId() != null, EmeEmePlanTask::getPlanId, bo.getPlanId());
        lqw.eq(bo.getTaskType() != null, EmeEmePlanTask::getTaskType, bo.getTaskType());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), EmeEmePlanTask::getTaskName, bo.getTaskName());
        lqw.eq(bo.getType() != null, EmeEmePlanTask::getType, bo.getType());
        lqw.eq(bo.getRelationId() != null, EmeEmePlanTask::getRelationId, bo.getRelationId());
        lqw.eq(bo.getGoodsNum() != null, EmeEmePlanTask::getGoodsNum, bo.getGoodsNum());
        lqw.eq(StringUtils.isNotBlank(bo.getDuty()), EmeEmePlanTask::getDuty, bo.getDuty());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmePlanTask::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增预案节点任务
     *
     * @param bo 预案节点任务
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmePlanTaskBo bo) {
        EmeEmePlanTask add = MapstructUtils.convert(bo, EmeEmePlanTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改预案节点任务
     *
     * @param bo 预案节点任务
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmePlanTaskBo bo) {
        EmeEmePlanTask update = MapstructUtils.convert(bo, EmeEmePlanTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmePlanTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除预案节点任务信息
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
