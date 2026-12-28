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
import org.dromara.domain.bo.AlarmDealAlarmRecordBo;
import org.dromara.domain.vo.AlarmDealAlarmRecordVo;
import org.dromara.domain.AlarmDealAlarmRecord;
import org.dromara.domain.AlarmSensorAlarmRecord;
import org.dromara.domain.AlarmVideoAlarmRecord;
import org.dromara.mapper.AlarmDealAlarmRecordMapper;
import org.dromara.mapper.AlarmSensorAlarmRecordMapper;
import org.dromara.mapper.AlarmVideoAlarmRecordMapper;
import org.dromara.service.IAlarmDealAlarmRecordService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 报警处理记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-20
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmDealAlarmRecordServiceImpl implements IAlarmDealAlarmRecordService {

    private final AlarmDealAlarmRecordMapper baseMapper;
    private final AlarmSensorAlarmRecordMapper alarmSensorAlarmRecordMapper;
    private final AlarmVideoAlarmRecordMapper alarmVideoAlarmRecordMapper;

    /**
     * 查询报警处理记录
     *
     * @param id 主键
     * @return 报警处理记录
     */
    @Override
    public AlarmDealAlarmRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 根据类型和关联alarmId查询报警处理记录
     *
     * @param alarmType 类型
     * @param alarmId   报警ID
     * @return 报警处理记录
     */
    @Override
    public AlarmDealAlarmRecordVo queryByAlarmId(Long alarmType, Long alarmId) {
        LambdaQueryWrapper<AlarmDealAlarmRecord> lqw = Wrappers.lambdaQuery();
        lqw.eq(AlarmDealAlarmRecord::getAlarmType, alarmType);
        lqw.eq(AlarmDealAlarmRecord::getAlarmId, alarmId);
        lqw.last("limit 1");
        return baseMapper.selectVoOne(lqw);
    }

    /**
     * 分页查询报警处理记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报警处理记录分页列表
     */
    @Override
    public TableDataInfo<AlarmDealAlarmRecordVo> queryPageList(AlarmDealAlarmRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmDealAlarmRecord> lqw = buildQueryWrapper(bo);
        Page<AlarmDealAlarmRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的报警处理记录列表
     *
     * @param bo 查询条件
     * @return 报警处理记录列表
     */
    @Override
    public List<AlarmDealAlarmRecordVo> queryList(AlarmDealAlarmRecordBo bo) {
        LambdaQueryWrapper<AlarmDealAlarmRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AlarmDealAlarmRecord> buildQueryWrapper(AlarmDealAlarmRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmDealAlarmRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(AlarmDealAlarmRecord::getId);
        lqw.eq(bo.getAlarmType() != null, AlarmDealAlarmRecord::getAlarmType, bo.getAlarmType());
        lqw.eq(bo.getAlarmId() != null, AlarmDealAlarmRecord::getAlarmId, bo.getAlarmId());
        lqw.eq(StringUtils.isNotBlank(bo.getDealPerson()), AlarmDealAlarmRecord::getDealPerson, bo.getDealPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getDealTel()), AlarmDealAlarmRecord::getDealTel, bo.getDealTel());
        lqw.eq(StringUtils.isNotBlank(bo.getDealOption()), AlarmDealAlarmRecord::getDealOption, bo.getDealOption());
        lqw.eq(bo.getDealTime() != null, AlarmDealAlarmRecord::getDealTime, bo.getDealTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDealSituation()), AlarmDealAlarmRecord::getDealSituation, bo.getDealSituation());
        lqw.eq(bo.getDealResult() != null, AlarmDealAlarmRecord::getDealResult, bo.getDealResult());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), AlarmDealAlarmRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增报警处理记录
     *
     * @param bo 报警处理记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AlarmDealAlarmRecordBo bo) {
        AlarmDealAlarmRecord add = MapstructUtils.convert(bo, AlarmDealAlarmRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            if (add.getAlarmType() != null && add.getAlarmId() != null) {
                if (add.getAlarmType() == 1L) {
                    AlarmSensorAlarmRecord sensorAlarm = new AlarmSensorAlarmRecord();
                    sensorAlarm.setId(add.getAlarmId());
                    sensorAlarm.setDealStatus(1L);
                    sensorAlarm.setAlarmState(1L);
                    sensorAlarm.setAlarmEndTime(new Date());
                    alarmSensorAlarmRecordMapper.updateById(sensorAlarm);
                } else if (add.getAlarmType() == 2L) {
                    AlarmVideoAlarmRecord videoAlarm = new AlarmVideoAlarmRecord();
                    videoAlarm.setId(add.getAlarmId());
                    videoAlarm.setDealStatus(1L);
                    videoAlarm.setAlarmStatus(1L);
                    videoAlarm.setAlarmEndTime(new Date());
                    alarmVideoAlarmRecordMapper.updateById(videoAlarm);
                }
            }
        }
        return flag;
    }

    /**
     * 修改报警处理记录
     *
     * @param bo 报警处理记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AlarmDealAlarmRecordBo bo) {
        AlarmDealAlarmRecord update = MapstructUtils.convert(bo, AlarmDealAlarmRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AlarmDealAlarmRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除报警处理记录信息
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
