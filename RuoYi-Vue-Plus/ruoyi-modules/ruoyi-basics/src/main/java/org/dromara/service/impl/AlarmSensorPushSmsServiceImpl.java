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
import org.dromara.domain.AlarmSensorPushSms;
import org.dromara.domain.bo.AlarmSensorPushSmsBo;
import org.dromara.domain.vo.AlarmSensorPushSmsVo;
import org.dromara.mapper.AlarmSensorPushSmsMapper;
import org.dromara.service.IAlarmSensorPushSmsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 感知报警推送记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmSensorPushSmsServiceImpl implements IAlarmSensorPushSmsService {

    private final AlarmSensorPushSmsMapper baseMapper;

    /**
     * 查询感知报警推送记录
     *
     * @param id 主键
     * @return 感知报警推送记录
     */
    @Override
    public AlarmSensorPushSmsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询感知报警推送记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 感知报警推送记录分页列表
     */
    @Override
    public TableDataInfo<AlarmSensorPushSmsVo> queryPageList(AlarmSensorPushSmsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmSensorPushSms> lqw = buildQueryWrapper(bo);
        Page<AlarmSensorPushSmsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的感知报警推送记录列表
     *
     * @param bo 查询条件
     * @return 感知报警推送记录列表
     */
    @Override
    public List<AlarmSensorPushSmsVo> queryList(AlarmSensorPushSmsBo bo) {
        LambdaQueryWrapper<AlarmSensorPushSms> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AlarmSensorPushSms> buildQueryWrapper(AlarmSensorPushSmsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmSensorPushSms> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(AlarmSensorPushSms::getId);
        lqw.eq(bo.getAlarmId() != null, AlarmSensorPushSms::getAlarmId, bo.getAlarmId());
        lqw.eq(StringUtils.isNotBlank(bo.getUserId()), AlarmSensorPushSms::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), AlarmSensorPushSms::getUserName, bo.getUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getUserPhone()), AlarmSensorPushSms::getUserPhone, bo.getUserPhone());
        lqw.eq(bo.getPushType() != null, AlarmSensorPushSms::getPushType, bo.getPushType());
        lqw.eq(StringUtils.isNotBlank(bo.getPushContent()), AlarmSensorPushSms::getPushContent, bo.getPushContent());
        return lqw;
    }

    /**
     * 新增感知报警推送记录
     *
     * @param bo 感知报警推送记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AlarmSensorPushSmsBo bo) {
        AlarmSensorPushSms add = MapstructUtils.convert(bo, AlarmSensorPushSms.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改感知报警推送记录
     *
     * @param bo 感知报警推送记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AlarmSensorPushSmsBo bo) {
        AlarmSensorPushSms update = MapstructUtils.convert(bo, AlarmSensorPushSms.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AlarmSensorPushSms entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除感知报警推送记录信息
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
