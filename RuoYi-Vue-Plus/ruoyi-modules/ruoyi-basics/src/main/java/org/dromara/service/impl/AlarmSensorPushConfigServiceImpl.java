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
import org.dromara.domain.bo.AlarmSensorPushConfigBo;
import org.dromara.domain.vo.AlarmSensorPushConfigVo;
import org.dromara.domain.AlarmSensorPushConfig;
import org.dromara.mapper.AlarmSensorPushConfigMapper;
import org.dromara.service.IAlarmSensorPushConfigService;
import org.dromara.common.core.exception.ServiceException;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 感知报警推送配置Service业务层处理
 *
 * @author Lion Li
 * @date 2026-06-11
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AlarmSensorPushConfigServiceImpl implements IAlarmSensorPushConfigService {

    private final AlarmSensorPushConfigMapper baseMapper;

    /**
     * 查询感知报警推送配置
     *
     * @param id 主键
     * @return 感知报警推送配置
     */
    @Override
    public AlarmSensorPushConfigVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询感知报警推送配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 感知报警推送配置分页列表
     */
    @Override
    public TableDataInfo<AlarmSensorPushConfigVo> queryPageList(AlarmSensorPushConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmSensorPushConfig> lqw = buildQueryWrapper(bo);
        Page<AlarmSensorPushConfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的感知报警推送配置列表
     *
     * @param bo 查询条件
     * @return 感知报警推送配置列表
     */
    @Override
    public List<AlarmSensorPushConfigVo> queryList(AlarmSensorPushConfigBo bo) {
        LambdaQueryWrapper<AlarmSensorPushConfig> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AlarmSensorPushConfig> buildQueryWrapper(AlarmSensorPushConfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmSensorPushConfig> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(AlarmSensorPushConfig::getId);
        lqw.eq(bo.getAlarmLevel() != null, AlarmSensorPushConfig::getAlarmLevel, bo.getAlarmLevel());
        lqw.eq(bo.getPersonnelType() != null, AlarmSensorPushConfig::getPersonnelType, bo.getPersonnelType());
        lqw.eq(bo.getPushAppMsg() != null, AlarmSensorPushConfig::getPushAppMsg, bo.getPushAppMsg());
        lqw.eq(bo.getPushSms() != null, AlarmSensorPushConfig::getPushSms, bo.getPushSms());
        lqw.eq(bo.getRetryTimes() != null, AlarmSensorPushConfig::getRetryTimes, bo.getRetryTimes());
        lqw.eq(bo.getRetryInterval() != null, AlarmSensorPushConfig::getRetryInterval, bo.getRetryInterval());
        lqw.eq(bo.getResponseTime() != null, AlarmSensorPushConfig::getResponseTime, bo.getResponseTime());
        return lqw;
    }

    /**
     * 新增感知报警推送配置
     *
     * @param bo 感知报警推送配置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AlarmSensorPushConfigBo bo) {
        AlarmSensorPushConfig add = MapstructUtils.convert(bo, AlarmSensorPushConfig.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改感知报警推送配置
     *
     * @param bo 感知报警推送配置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AlarmSensorPushConfigBo bo) {
        AlarmSensorPushConfig update = MapstructUtils.convert(bo, AlarmSensorPushConfig.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AlarmSensorPushConfig entity){
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<AlarmSensorPushConfig>()
            .eq(AlarmSensorPushConfig::getAlarmLevel, entity.getAlarmLevel())
            .ne(entity.getId() != null, AlarmSensorPushConfig::getId, entity.getId()));
        if (exists) {
            throw new ServiceException("当前预警级别已存在配置，每个预警级别只能有一条数据");
        }
    }

    /**
     * 校验并批量删除感知报警推送配置信息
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
