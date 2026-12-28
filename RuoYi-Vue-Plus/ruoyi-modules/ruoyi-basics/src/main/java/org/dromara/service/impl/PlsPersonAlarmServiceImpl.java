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
import org.dromara.domain.bo.PlsPersonAlarmBo;
import org.dromara.domain.vo.PlsPersonAlarmVo;
import org.dromara.domain.vo.PlsZoneInfoVo;
import org.dromara.domain.PlsPersonAlarm;
import org.dromara.mapper.PlsPersonAlarmMapper;
import org.dromara.mapper.PlsZoneInfoMapper;
import org.dromara.service.IPlsPersonAlarmService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 人员报警数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsPersonAlarmServiceImpl implements IPlsPersonAlarmService {

    private final PlsPersonAlarmMapper baseMapper;
    private final PlsZoneInfoMapper plsZoneInfoMapper;

    /**
     * 查询人员报警数据
     */
    @Override
    public PlsPersonAlarmVo queryById(Long id){
        PlsPersonAlarmVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询人员报警数据列表
     */
    @Override
    public TableDataInfo<PlsPersonAlarmVo> queryPageList(PlsPersonAlarmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsPersonAlarm> lqw = buildQueryWrapper(bo);
        Page<PlsPersonAlarmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员报警数据列表
     */
    @Override
    public List<PlsPersonAlarmVo> queryList(PlsPersonAlarmBo bo) {
        LambdaQueryWrapper<PlsPersonAlarm> lqw = buildQueryWrapper(bo);
        List<PlsPersonAlarmVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    /**
     * 批量填充额外字段（优化：减少数据库查询次数）
     */
    private void fillExtraFieldsBatch(List<PlsPersonAlarmVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }

        // 1. 收集所有区域ID
        Set<Long> zoneIds = new HashSet<>();
        for (PlsPersonAlarmVo vo : voList) {
            if (vo.getZoneId() != null) {
                zoneIds.add(vo.getZoneId());
            }
        }

        // 2. 批量查询并构建缓存Map
        Map<Long, String> zoneNameMap = new HashMap<>();
        if (!zoneIds.isEmpty()) {
            List<PlsZoneInfoVo> zones = plsZoneInfoMapper.selectVoByIds(zoneIds);
            zoneNameMap = zones.stream()
                .collect(Collectors.toMap(PlsZoneInfoVo::getId, PlsZoneInfoVo::getZoneName, (v1, v2) -> v1));
        }

        // 3. 遍历填充
        for (PlsPersonAlarmVo vo : voList) {
            if (vo.getZoneId() != null) {
                vo.setZoneName(zoneNameMap.get(vo.getZoneId()));
            }
        }
    }

    private LambdaQueryWrapper<PlsPersonAlarm> buildQueryWrapper(PlsPersonAlarmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsPersonAlarm> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsPersonAlarm::getId);
        lqw.eq(bo.getZoneId() != null, PlsPersonAlarm::getZoneId, bo.getZoneId());
        lqw.eq(bo.getAlarmType() != null, PlsPersonAlarm::getAlarmType, bo.getAlarmType());
        lqw.eq(bo.getPersonType() != null, PlsPersonAlarm::getPersonType, bo.getPersonType());
        lqw.eq(bo.getPersonId() != null, PlsPersonAlarm::getPersonId, bo.getPersonId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), PlsPersonAlarm::getPersonName, bo.getPersonName());
        lqw.eq(bo.getAlarmTime() != null, PlsPersonAlarm::getAlarmTime, bo.getAlarmTime());
        lqw.eq(bo.getDispelTime() != null, PlsPersonAlarm::getDispelTime, bo.getDispelTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDescribe()), PlsPersonAlarm::getDescribe, bo.getDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsPersonAlarm::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsPersonAlarm::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员报警数据
     *
     * @param bo 人员报警数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsPersonAlarmBo bo) {
        PlsPersonAlarm add = MapstructUtils.convert(bo, PlsPersonAlarm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员报警数据
     *
     * @param bo 人员报警数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsPersonAlarmBo bo) {
        PlsPersonAlarm update = MapstructUtils.convert(bo, PlsPersonAlarm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsPersonAlarm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员报警数据信息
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
