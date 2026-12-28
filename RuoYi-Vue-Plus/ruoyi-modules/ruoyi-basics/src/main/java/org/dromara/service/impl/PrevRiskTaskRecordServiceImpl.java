package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.PrevRiskTask;
import org.dromara.domain.PrevRiskTaskRecord;
import org.dromara.domain.bo.PrevRiskTaskRecordBo;
import org.dromara.domain.vo.PrevRiskTaskRecordVo;
import org.dromara.domain.vo.PrevRiskTaskVo;
import org.dromara.mapper.PrevRiskTaskMapper;
import org.dromara.mapper.PrevRiskTaskRecordMapper;
import org.dromara.mapper.PrevRiskEventMeasuresMapper;
import org.dromara.mapper.PrevRiskEventMapper;
import org.dromara.mapper.PrevRiskUnitMapper;
import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.domain.PrevRiskEvent;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.mapper.PrevRiskTaskRecordMapper;
import org.dromara.service.IPrevRiskTaskRecordService;
import org.dromara.service.IPrevRiskTaskService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 隐患排查记录Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskTaskRecordServiceImpl implements IPrevRiskTaskRecordService {

    private final PrevRiskTaskRecordMapper baseMapper;
    private final PrevRiskTaskMapper prevRiskTaskMapper;
    private final IPrevRiskTaskService prevRiskTaskService;
    private final PrevRiskEventMeasuresMapper prevRiskEventMeasuresMapper;
    private final PrevRiskEventMapper prevRiskEventMapper;
    private final PrevRiskUnitMapper prevRiskUnitMapper;

    /**
     * 查询隐患排查记录
     *
     * @param id 主键
     * @return 隐患排查记录
     */
    @Override
    public PrevRiskTaskRecordVo queryById(Long id){
        PrevRiskTaskRecordVo prevRiskTaskRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskTaskRecordVo);
        return prevRiskTaskRecordVo;
    }

    /**
     * 分页查询隐患排查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 隐患排查记录分页列表
     */
    @Override
    public TableDataInfo<PrevRiskTaskRecordVo> queryPageList(PrevRiskTaskRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskTaskRecord> lqw = buildQueryWrapper(bo);
        Page<PrevRiskTaskRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的隐患排查记录列表
     *
     * @param bo 查询条件
     * @return 隐患排查记录列表
     */
    @Override
    public List<PrevRiskTaskRecordVo> queryList(PrevRiskTaskRecordBo bo) {
        LambdaQueryWrapper<PrevRiskTaskRecord> lqw = buildQueryWrapper(bo);
        List<PrevRiskTaskRecordVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskTaskRecordVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> taskIds = vos.stream()
            .map(PrevRiskTaskRecordVo::getCheckTaskId)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        if (taskIds.isEmpty()) {
            return;
        }

        // 1. 批量查询任务VO清单
        List<PrevRiskTask> tasks = prevRiskTaskMapper.selectList(Wrappers.lambdaQuery(PrevRiskTask.class).in(PrevRiskTask::getId, taskIds));
        List<PrevRiskTaskVo> taskVos = MapstructUtils.convert(tasks, PrevRiskTaskVo.class);
        
        // 2. 调用已优化的 PrevRiskTaskService.fillExtraFields 填充其多级关联字段（部门、对象、单元、事件、措施等）
        prevRiskTaskService.fillExtraFields(taskVos);

        Map<Long, PrevRiskTaskVo> taskVoMap = taskVos.stream()
            .collect(Collectors.toMap(PrevRiskTaskVo::getId, v -> v, (k1, k2) -> k1));

        // 3. 回填到排查记录中
        for (PrevRiskTaskRecordVo vo : vos) {
            PrevRiskTaskVo taskVo = taskVoMap.get(vo.getCheckTaskId());
            if (taskVo != null) {
                vo.setRiskMeasureDesc(taskVo.getRiskMeasureDesc());
                vo.setTroubleshootContent(taskVo.getTroubleshootContent());
                vo.setRiskMeasureId(taskVo.getRiskMeasureId());
                vo.setRiskEventId(taskVo.getRiskEventId());
                vo.setRiskEventName(taskVo.getRiskEventName());
                vo.setRiskUnitId(taskVo.getRiskUnitId());
                vo.setRiskUnitName(taskVo.getRiskUnitName());
                vo.setRiskObjectId(taskVo.getRiskObjectId());
                vo.setRiskObjectName(taskVo.getRiskObjectName());
            }
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevRiskTaskRecordVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskTaskRecord> buildQueryWrapper(PrevRiskTaskRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskTaskRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskTaskRecord::getId);
        lqw.eq(bo.getCheckTaskId() != null, PrevRiskTaskRecord::getCheckTaskId, bo.getCheckTaskId());
        lqw.eq(bo.getCheckPersonId() != null, PrevRiskTaskRecord::getCheckPersonId, bo.getCheckPersonId());
        lqw.like(StringUtils.isNotBlank(bo.getCheckPersonName()), PrevRiskTaskRecord::getCheckPersonName, bo.getCheckPersonName());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckPersonTel()), PrevRiskTaskRecord::getCheckPersonTel, bo.getCheckPersonTel());
        lqw.eq(bo.getCheckTime() != null, PrevRiskTaskRecord::getCheckTime, bo.getCheckTime());
        lqw.eq(StringUtils.isNotBlank(bo.getMobileMe()), PrevRiskTaskRecord::getMobileMe, bo.getMobileMe());
        lqw.eq(bo.getIsDefend() != null, PrevRiskTaskRecord::getIsDefend, bo.getIsDefend());
        lqw.eq(bo.getCheckStatus() != null, PrevRiskTaskRecord::getCheckStatus, bo.getCheckStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskTaskRecord::getTenantId, bo.getTenantId());

        if (bo.getRiskObjectId() != null || bo.getRiskUnitId() != null || bo.getRiskEventId() != null) {
            List<Long> targetUnitIds = new ArrayList<>();
            if (bo.getRiskObjectId() != null) {
                List<PrevRiskUnit> units = prevRiskUnitMapper.selectList(Wrappers.lambdaQuery(PrevRiskUnit.class)
                    .eq(PrevRiskUnit::getRiskObjectId, bo.getRiskObjectId()));
                targetUnitIds = units.stream().map(PrevRiskUnit::getId).collect(Collectors.toList());
                if (targetUnitIds.isEmpty()) {
                    lqw.eq(PrevRiskTaskRecord::getId, -1L);
                    return lqw;
                }
            }

            List<Long> targetEventIds = new ArrayList<>();
            if (bo.getRiskUnitId() != null || !targetUnitIds.isEmpty()) {
                LambdaQueryWrapper<PrevRiskEvent> eventQuery = Wrappers.lambdaQuery(PrevRiskEvent.class);
                if (bo.getRiskUnitId() != null) {
                    eventQuery.eq(PrevRiskEvent::getRiskUnitId, bo.getRiskUnitId());
                } else {
                    eventQuery.in(PrevRiskEvent::getRiskUnitId, targetUnitIds);
                }
                List<PrevRiskEvent> events = prevRiskEventMapper.selectList(eventQuery);
                targetEventIds = events.stream().map(PrevRiskEvent::getId).collect(Collectors.toList());
                if (targetEventIds.isEmpty()) {
                    lqw.eq(PrevRiskTaskRecord::getId, -1L);
                    return lqw;
                }
            }

            if (bo.getRiskEventId() != null || !targetEventIds.isEmpty()) {
                LambdaQueryWrapper<PrevRiskEventMeasures> measureQuery = Wrappers.lambdaQuery(PrevRiskEventMeasures.class);
                if (bo.getRiskEventId() != null) {
                    measureQuery.eq(PrevRiskEventMeasures::getRiskEventId, bo.getRiskEventId());
                } else {
                    measureQuery.in(PrevRiskEventMeasures::getRiskEventId, targetEventIds);
                }
                List<PrevRiskEventMeasures> measures = prevRiskEventMeasuresMapper.selectList(measureQuery);
                List<Long> measureIds = measures.stream().map(PrevRiskEventMeasures::getId).collect(Collectors.toList());
                if (measureIds.isEmpty()) {
                    lqw.eq(PrevRiskTaskRecord::getId, -1L);
                    return lqw;
                }
                
                List<PrevRiskTask> tasks = prevRiskTaskMapper.selectList(Wrappers.lambdaQuery(PrevRiskTask.class)
                    .in(PrevRiskTask::getRiskMeasureId, measureIds));
                List<Long> taskIds = tasks.stream().map(PrevRiskTask::getId).collect(Collectors.toList());
                
                if (taskIds.isEmpty()) {
                    lqw.eq(PrevRiskTaskRecord::getId, -1L);
                    return lqw;
                }
                lqw.in(PrevRiskTaskRecord::getCheckTaskId, taskIds);
            }
        }

        return lqw;
    }

    /**
     * 新增隐患排查记录
     *
     * @param bo 隐患排查记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskTaskRecordBo bo) {
        PrevRiskTaskRecord add = MapstructUtils.convert(bo, PrevRiskTaskRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改隐患排查记录
     *
     * @param bo 隐患排查记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskTaskRecordBo bo) {
        PrevRiskTaskRecord update = MapstructUtils.convert(bo, PrevRiskTaskRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskTaskRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除隐患排查记录信息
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
