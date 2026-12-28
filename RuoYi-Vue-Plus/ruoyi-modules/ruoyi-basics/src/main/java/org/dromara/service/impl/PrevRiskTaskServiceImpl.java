package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.PrevRiskTask;
import org.dromara.domain.PrevRiskEvent;
import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.domain.bo.PrevRiskTaskBo;
import org.dromara.domain.vo.*;
import org.dromara.mapper.*;
import org.dromara.service.IPrevRiskTaskService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 隐患排查任务数据Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskTaskServiceImpl implements IPrevRiskTaskService {

    private final PrevRiskTaskMapper baseMapper;
    private final DeptService deptService;
    private final BasePersonRecordMapper basePersonRecordMapper;
    private final PrevRiskEventMeasuresMapper prevRiskEventMeasuresMapper;
    private final PrevRiskEventMapper prevRiskEventMapper;
    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;

    /**
     * 查询隐患排查任务数据
     *
     * @param id 主键
     * @return 隐患排查任务数据
     */
    @Override
    public PrevRiskTaskVo queryById(Long id){
        PrevRiskTaskVo prevRiskTaskVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskTaskVo);
        return prevRiskTaskVo;
    }

    /**
     * 分页查询隐患排查任务数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 隐患排查任务数据分页列表
     */
    @Override
    public TableDataInfo<PrevRiskTaskVo> queryPageList(PrevRiskTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskTask> lqw = buildQueryWrapper(bo);
        Page<PrevRiskTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的隐患排查任务数据列表
     *
     * @param bo 查询条件
     * @return 隐患排查任务数据列表
     */
    @Override
    public List<PrevRiskTaskVo> queryList(PrevRiskTaskBo bo) {
        LambdaQueryWrapper<PrevRiskTask> lqw = buildQueryWrapper(bo);
        List<PrevRiskTaskVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段（优化：减少数据库查询次数）
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskTaskVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        List<PrevRiskTaskVo> voList = new ArrayList<>(vos);

        // 1. 收集所有需要查询的ID
        Set<Long> personIds = new HashSet<>();
        Set<Long> measureIds = new HashSet<>();
        Set<Long> taskDeptIds = new HashSet<>();

        for (PrevRiskTaskVo vo : voList) {
            // 收集人员ID
            if (StringUtils.isNotBlank(vo.getCheckPersonIds())) {
                Arrays.stream(vo.getCheckPersonIds().split(","))
                    .map(String::trim)
                    .filter(StringUtils::isNotBlank)
                    .map(Long::valueOf)
                    .forEach(personIds::add);
            }
            // 收集措施ID
            if (vo.getRiskMeasureId() != null) {
                measureIds.add(vo.getRiskMeasureId());
            }
            // 收集任务部门ID
            if (vo.getDeptId() != null) {
                taskDeptIds.add(vo.getDeptId());
            }
        }

        // 2. 批量查询人员信息
        Map<Long, String> personNameMap = new HashMap<>();
        if (!personIds.isEmpty()) {
            List<BasePersonRecordVo> persons = basePersonRecordMapper.selectVoByIds(personIds);
            personNameMap = persons.stream()
                .collect(Collectors.toMap(BasePersonRecordVo::getId, BasePersonRecordVo::getName, (v1, v2) -> v1));
        }

        // 3. 批量查询措施信息
        Map<Long, PrevRiskEventMeasuresVo> measureMap = new HashMap<>();
        if (!measureIds.isEmpty()) {
            List<PrevRiskEventMeasuresVo> measures = prevRiskEventMeasuresMapper.selectVoByIds(measureIds);
            measureMap = measures.stream()
                .collect(Collectors.toMap(PrevRiskEventMeasuresVo::getId, Function.identity(), (v1, v2) -> v1));
        }

        // 4. 收集事件ID并批量查询
        Set<Long> eventIds = new HashSet<>();
        for (PrevRiskEventMeasuresVo measure : measureMap.values()) {
            if (measure.getRiskEventId() != null) {
                eventIds.add(measure.getRiskEventId());
            }
        }

        Map<Long, PrevRiskEventVo> eventMap = new HashMap<>();
        if (!eventIds.isEmpty()) {
            List<PrevRiskEventVo> events = prevRiskEventMapper.selectVoByIds(eventIds);
            eventMap = events.stream()
                .collect(Collectors.toMap(PrevRiskEventVo::getId, Function.identity(), (v1, v2) -> v1));
        }

        // 5. 收集单元ID并批量查询
        Set<Long> unitIds = new HashSet<>();
        Set<Long> eventDeptIds = new HashSet<>();
        for (PrevRiskEventVo event : eventMap.values()) {
            if (event.getRiskUnitId() != null) {
                unitIds.add(event.getRiskUnitId());
            }
            if (event.getDeptId() != null) {
                eventDeptIds.add(event.getDeptId());
            }
        }

        Map<Long, PrevRiskUnitVo> unitMap = new HashMap<>();
        if (!unitIds.isEmpty()) {
            List<PrevRiskUnitVo> units = prevRiskUnitMapper.selectVoByIds(unitIds);
            unitMap = units.stream()
                .collect(Collectors.toMap(PrevRiskUnitVo::getId, Function.identity(), (v1, v2) -> v1));
        }

        // 6. 收集对象ID并批量查询
        Set<Long> objectIds = new HashSet<>();
        Set<Long> unitDeptIds = new HashSet<>();
        for (PrevRiskUnitVo unit : unitMap.values()) {
            if (unit.getRiskObjectId() != null) {
                objectIds.add(unit.getRiskObjectId());
            }
            if (unit.getDeptId() != null) {
                unitDeptIds.add(unit.getDeptId());
            }
        }

        Map<Long, PrevRiskObjectVo> objectMap = new HashMap<>();
        if (!objectIds.isEmpty()) {
            List<PrevRiskObjectVo> objects = prevRiskObjectMapper.selectVoByIds(objectIds);
            objectMap = objects.stream()
                .collect(Collectors.toMap(PrevRiskObjectVo::getId, Function.identity(), (v1, v2) -> v1));
        }

        // 7. 批量查询所有部门名称
        Set<Long> allDeptIds = new HashSet<>();
        allDeptIds.addAll(taskDeptIds);
        allDeptIds.addAll(eventDeptIds);
        allDeptIds.addAll(unitDeptIds);

        Map<Long, String> deptNameMap = allDeptIds.isEmpty() ? Collections.emptyMap() :
            deptService.selectDeptNamesByIds(new ArrayList<>(allDeptIds));

        // 8. 填充措施VO的额外字段
        for (PrevRiskEventMeasuresVo measure : measureMap.values()) {
            if (measure.getRiskEventId() != null) {
                PrevRiskEventVo event = eventMap.get(measure.getRiskEventId());
                if (event != null) {
                    measure.setRiskEventName(event.getRiskEventName());
                }
            }
        }

        // 9. 填充事件VO的额外字段
        for (PrevRiskEventVo event : eventMap.values()) {
            if (event.getRiskUnitId() != null) {
                PrevRiskUnitVo unit = unitMap.get(event.getRiskUnitId());
                if (unit != null) {
                    event.setRiskUnitName(unit.getRiskUnitName());
                }
            }
            if (event.getDeptId() != null) {
                event.setDeptName(deptNameMap.get(event.getDeptId()));
            }
        }

        // 10. 填充单元VO的额外字段
        for (PrevRiskUnitVo unit : unitMap.values()) {
            if (unit.getRiskObjectId() != null) {
                PrevRiskObjectVo object = objectMap.get(unit.getRiskObjectId());
                if (object != null) {
                    unit.setRiskObjectName(object.getRiskObjectName());
                }
            }
            if (unit.getDeptId() != null) {
                unit.setDeptName(deptNameMap.get(unit.getDeptId()));
            }
        }

        // 11. 遍历填充任务VO
        for (PrevRiskTaskVo vo : voList) {
            // 填充人员名称
            if (StringUtils.isNotBlank(vo.getCheckPersonIds())) {
                String[] ids = vo.getCheckPersonIds().split(",");
                StringBuilder sb = new StringBuilder();
                for (String id : ids) {
                    String trimmedId = id.trim();
                    if (StringUtils.isNotBlank(trimmedId)) {
                        try {
                            String name = personNameMap.get(Long.valueOf(trimmedId));
                            if (StringUtils.isNotBlank(name)) {
                                sb.append(name).append(",");
                            }
                        } catch (NumberFormatException e) {
                            log.warn("Invalid person id: {}", trimmedId);
                        }
                    }
                }
                if (sb.length() > 0) {
                    vo.setCheckPersonNames(sb.substring(0, sb.length() - 1));
                }
            }

            // 填充措施及关联信息
            if (vo.getRiskMeasureId() != null) {
                PrevRiskEventMeasuresVo measuresVo = measureMap.get(vo.getRiskMeasureId());
                if (measuresVo != null) {
                    vo.setRiskMeasureDesc(measuresVo.getRiskMeasureDesc());
                    vo.setRiskEventId(measuresVo.getRiskEventId());
                    vo.setRiskEventName(measuresVo.getRiskEventName());

                    // 填充事件及单元信息
                    if (measuresVo.getRiskEventId() != null) {
                        PrevRiskEventVo eventVo = eventMap.get(measuresVo.getRiskEventId());
                        if (eventVo != null) {
                            vo.setRiskUnitId(eventVo.getRiskUnitId());
                            vo.setRiskUnitName(eventVo.getRiskUnitName());

                            // 填充单元及对象信息
                            if (eventVo.getRiskUnitId() != null) {
                                PrevRiskUnitVo unitVo = unitMap.get(eventVo.getRiskUnitId());
                                if (unitVo != null) {
                                    vo.setRiskObjectId(unitVo.getRiskObjectId());
                                    vo.setRiskObjectName(unitVo.getRiskObjectName());
                                }
                            }
                        }
                    }
                }
            }

            // 填充部门名称
            if (vo.getDeptId() != null) {
                vo.setDeptName(deptNameMap.get(vo.getDeptId()));
            }
        }
    }

    @Override
    public void fillExtraFields(PrevRiskTaskVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskTask> buildQueryWrapper(PrevRiskTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskTask::getId);
        lqw.eq(bo.getRiskMeasureId() != null, PrevRiskTask::getRiskMeasureId, bo.getRiskMeasureId());
        lqw.eq(StringUtils.isNotBlank(bo.getTroubleshootContent()), PrevRiskTask::getTroubleshootContent, bo.getTroubleshootContent());
        lqw.eq(bo.getCheckCycle() != null, PrevRiskTask::getCheckCycle, bo.getCheckCycle());
        lqw.eq(bo.getCheckCycleUnit() != null, PrevRiskTask::getCheckCycleUnit, bo.getCheckCycleUnit());
        lqw.eq(bo.getTaskStartTime() != null, PrevRiskTask::getTaskStartTime, bo.getTaskStartTime());
        lqw.eq(bo.getWorkStartTime() != null, PrevRiskTask::getWorkStartTime, bo.getWorkStartTime());
        lqw.eq(bo.getWorkEndTime() != null, PrevRiskTask::getWorkEndTime, bo.getWorkEndTime());
        lqw.eq(bo.getWorkDayType() != null, PrevRiskTask::getWorkDayType, bo.getWorkDayType());
        lqw.eq(bo.getWorkType() != null, PrevRiskTask::getWorkType, bo.getWorkType());
        lqw.eq(bo.getTaskNum() != null, PrevRiskTask::getTaskNum, bo.getTaskNum());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckPersonIds()), PrevRiskTask::getCheckPersonIds, bo.getCheckPersonIds());
        lqw.eq(bo.getDeptId() != null, PrevRiskTask::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskTask::getTenantId, bo.getTenantId());

        if (bo.getRiskObjectId() != null || bo.getRiskUnitId() != null || bo.getRiskEventId() != null) {
            List<Long> targetUnitIds = new ArrayList<>();
            if (bo.getRiskObjectId() != null) {
                List<PrevRiskUnit> units = prevRiskUnitMapper.selectList(Wrappers.lambdaQuery(PrevRiskUnit.class)
                    .eq(PrevRiskUnit::getRiskObjectId, bo.getRiskObjectId()));
                targetUnitIds = units.stream().map(PrevRiskUnit::getId).collect(Collectors.toList());
                if (targetUnitIds.isEmpty()) {
                    lqw.eq(PrevRiskTask::getId, -1L);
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
                    lqw.eq(PrevRiskTask::getId, -1L);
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
                    lqw.eq(PrevRiskTask::getId, -1L);
                    return lqw;
                }
                lqw.in(PrevRiskTask::getRiskMeasureId, measureIds);
            }
        }

        return lqw;
    }

    /**
     * 新增隐患排查任务数据
     *
     * @param bo 隐患排查任务数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskTaskBo bo) {
        PrevRiskTask add = MapstructUtils.convert(bo, PrevRiskTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改隐患排查任务数据
     *
     * @param bo 隐患排查任务数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskTaskBo bo) {
        PrevRiskTask update = MapstructUtils.convert(bo, PrevRiskTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除隐患排查任务数据信息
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

    @Override
    public Boolean updateTaskStatus(Long[] ids, Long status) {
        for (Long id : ids) {
            PrevRiskTask prevRiskTask = baseMapper.selectById(id);
            if (prevRiskTask != null) {
                prevRiskTask.setTaskStatus(status);
                baseMapper.updateById(prevRiskTask);
            }
        }
        return true;
    }
}
