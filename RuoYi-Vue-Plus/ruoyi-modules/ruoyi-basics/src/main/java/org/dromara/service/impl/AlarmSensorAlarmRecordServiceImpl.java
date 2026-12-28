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
import org.dromara.domain.bo.AlarmSensorAlarmRecordBo;
import org.dromara.domain.vo.AlarmSensorAlarmRecordVo;
import org.dromara.domain.AlarmSensorAlarmRecord;
import org.dromara.mapper.AlarmSensorAlarmRecordMapper;
import org.dromara.service.IAlarmSensorAlarmRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 传感器报警记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmSensorAlarmRecordServiceImpl implements IAlarmSensorAlarmRecordService {

    private final AlarmSensorAlarmRecordMapper baseMapper;
    private final org.dromara.mapper.BaseDangerMapper baseDangerMapper;
    private final org.dromara.mapper.BaseSensorMapper baseSensorMapper;

    /**
     * 查询传感器报警记录
     *
     * @param id 主键
     * @return 传感器报警记录
     */
    @Override
    public AlarmSensorAlarmRecordVo queryById(Long id){
        AlarmSensorAlarmRecordVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            if (vo.getDangerId() != null) {
                org.dromara.domain.BaseDanger danger = baseDangerMapper.selectById(vo.getDangerId());
                if (danger != null) {
                    vo.setDangerName(danger.getHazardName());
                }
            }
            if (vo.getIndicatorId() != null) {
                vo.setSensorVo(baseSensorMapper.selectVoById(vo.getIndicatorId()));
            }
        }
        return vo;
    }

    /**
     * 分页查询传感器报警记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 传感器报警记录分页列表
     */
    @Override
    public TableDataInfo<AlarmSensorAlarmRecordVo> queryPageList(AlarmSensorAlarmRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmSensorAlarmRecord> lqw = buildQueryWrapper(bo);
        Page<AlarmSensorAlarmRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        if (result.getRecords() != null && !result.getRecords().isEmpty()) {
            List<Long> dangerIds = result.getRecords().stream().map(AlarmSensorAlarmRecordVo::getDangerId).filter(java.util.Objects::nonNull).distinct().collect(java.util.stream.Collectors.toList());
            if (!dangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> dangers = baseDangerMapper.selectBatchIds(dangerIds);
                Map<Long, String> dangerMap = dangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getHazardName));
                result.getRecords().forEach(r -> {
                    if (r.getDangerId() != null) {
                        r.setDangerName(dangerMap.get(r.getDangerId()));
                    }
                });
            }
            List<Long> sensorIds = result.getRecords().stream().map(AlarmSensorAlarmRecordVo::getIndicatorId).filter(java.util.Objects::nonNull).distinct().collect(java.util.stream.Collectors.toList());
            if (!sensorIds.isEmpty()) {
                List<org.dromara.domain.vo.BaseSensorVo> sensors = baseSensorMapper.selectVoByIds(sensorIds);
                Map<Long, org.dromara.domain.vo.BaseSensorVo> sensorMap = sensors.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.vo.BaseSensorVo::getId, s -> s));
                result.getRecords().forEach(r -> {
                    if (r.getIndicatorId() != null) {
                        r.setSensorVo(sensorMap.get(r.getIndicatorId()));
                    }
                });
            }
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的传感器报警记录列表
     *
     * @param bo 查询条件
     * @return 传感器报警记录列表
     */
    @Override
    public List<AlarmSensorAlarmRecordVo> queryList(AlarmSensorAlarmRecordBo bo) {
        LambdaQueryWrapper<AlarmSensorAlarmRecord> lqw = buildQueryWrapper(bo);
        List<AlarmSensorAlarmRecordVo> records = baseMapper.selectVoList(lqw);
        if (records != null && !records.isEmpty()) {
            List<Long> dangerIds = records.stream().map(AlarmSensorAlarmRecordVo::getDangerId).filter(java.util.Objects::nonNull).distinct().collect(java.util.stream.Collectors.toList());
            if (!dangerIds.isEmpty()) {
                List<org.dromara.domain.BaseDanger> dangers = baseDangerMapper.selectBatchIds(dangerIds);
                Map<Long, String> dangerMap = dangers.stream().collect(java.util.stream.Collectors.toMap(org.dromara.domain.BaseDanger::getId, org.dromara.domain.BaseDanger::getHazardName));
                records.forEach(r -> {
                    if (r.getDangerId() != null) {
                        r.setDangerName(dangerMap.get(r.getDangerId()));
                    }
                });
            }
        }
        return records;
    }

    private LambdaQueryWrapper<AlarmSensorAlarmRecord> buildQueryWrapper(AlarmSensorAlarmRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmSensorAlarmRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(AlarmSensorAlarmRecord::getCreateTime);
        lqw.like(StringUtils.isNotBlank(bo.getIndicatorName()), AlarmSensorAlarmRecord::getIndicatorName, bo.getIndicatorName());
        lqw.eq(StringUtils.isNotBlank(bo.getNum()), AlarmSensorAlarmRecord::getNum, bo.getNum());
        lqw.eq(bo.getIndicatorId() != null, AlarmSensorAlarmRecord::getIndicatorId, bo.getIndicatorId());
        lqw.eq(bo.getIndicatorValue() != null, AlarmSensorAlarmRecord::getIndicatorValue, bo.getIndicatorValue());
        lqw.eq(bo.getIndicatorUnit() != null, AlarmSensorAlarmRecord::getIndicatorUnit, bo.getIndicatorUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getCollectorId()), AlarmSensorAlarmRecord::getCollectorId, bo.getCollectorId());
        lqw.eq(bo.getAlarmType() != null, AlarmSensorAlarmRecord::getAlarmType, bo.getAlarmType());
        lqw.eq(bo.getAlarmStartTime() != null, AlarmSensorAlarmRecord::getAlarmStartTime, bo.getAlarmStartTime());
        lqw.eq(bo.getAlarmEndTime() != null, AlarmSensorAlarmRecord::getAlarmEndTime, bo.getAlarmEndTime());
        lqw.eq(bo.getAlarmState() != null, AlarmSensorAlarmRecord::getAlarmState, bo.getAlarmState());
        lqw.eq(bo.getDealStatus() != null, AlarmSensorAlarmRecord::getDealStatus, bo.getDealStatus());
        lqw.eq(bo.getIndicatorLastValue() != null, AlarmSensorAlarmRecord::getIndicatorLastValue, bo.getIndicatorLastValue());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), AlarmSensorAlarmRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增传感器报警记录
     *
     * @param bo 传感器报警记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AlarmSensorAlarmRecordBo bo) {
        AlarmSensorAlarmRecord add = MapstructUtils.convert(bo, AlarmSensorAlarmRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改传感器报警记录
     *
     * @param bo 传感器报警记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AlarmSensorAlarmRecordBo bo) {
        AlarmSensorAlarmRecord update = MapstructUtils.convert(bo, AlarmSensorAlarmRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AlarmSensorAlarmRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除传感器报警记录信息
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
