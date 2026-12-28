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
import org.dromara.domain.bo.PlsZoneAlarmBo;
import org.dromara.domain.vo.PlsZoneAlarmVo;
import org.dromara.domain.vo.PlsZoneInfoVo;
import org.dromara.domain.PlsZoneAlarm;
import org.dromara.mapper.PlsZoneAlarmMapper;
import org.dromara.mapper.PlsZoneInfoMapper;
import org.dromara.service.IPlsZoneAlarmService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 区域报警数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsZoneAlarmServiceImpl implements IPlsZoneAlarmService {

    private final PlsZoneAlarmMapper baseMapper;
    private final PlsZoneInfoMapper plsZoneInfoMapper;

    /**
     * 查询区域报警数据
     */
    @Override
    public PlsZoneAlarmVo queryById(Long id){
        PlsZoneAlarmVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询区域报警数据列表
     */
    @Override
    public TableDataInfo<PlsZoneAlarmVo> queryPageList(PlsZoneAlarmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsZoneAlarm> lqw = buildQueryWrapper(bo);
        Page<PlsZoneAlarmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的区域报警数据列表
     */
    @Override
    public List<PlsZoneAlarmVo> queryList(PlsZoneAlarmBo bo) {
        LambdaQueryWrapper<PlsZoneAlarm> lqw = buildQueryWrapper(bo);
        List<PlsZoneAlarmVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    /**
     * 批量填充额外字段（优化：减少数据库查询次数）
     */
    private void fillExtraFieldsBatch(List<PlsZoneAlarmVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }

        // 1. 收集所有区域ID（zoneId为String类型，需转Long）
        Set<Long> zoneIds = new HashSet<>();
        for (PlsZoneAlarmVo vo : voList) {
            if (StringUtils.isNotBlank(vo.getZoneId())) {
                try {
                    zoneIds.add(Long.valueOf(vo.getZoneId()));
                } catch (NumberFormatException ignored) {
                }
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
        for (PlsZoneAlarmVo vo : voList) {
            if (StringUtils.isNotBlank(vo.getZoneId())) {
                try {
                    String name = zoneNameMap.get(Long.valueOf(vo.getZoneId()));
                    vo.setZoneName(name);
                } catch (NumberFormatException ignored) {
                }
            }
        }
    }

    private LambdaQueryWrapper<PlsZoneAlarm> buildQueryWrapper(PlsZoneAlarmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsZoneAlarm> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsZoneAlarm::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getZoneId()), PlsZoneAlarm::getZoneId, bo.getZoneId());
        lqw.eq(bo.getAlarmType() != null, PlsZoneAlarm::getAlarmType, bo.getAlarmType());
        lqw.eq(bo.getTime() != null, PlsZoneAlarm::getTime, bo.getTime());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsZoneAlarm::getGeo, bo.getGeo());
        lqw.eq(bo.getDispelTime() != null, PlsZoneAlarm::getDispelTime, bo.getDispelTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDescribe()), PlsZoneAlarm::getDescribe, bo.getDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsZoneAlarm::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增区域报警数据
     *
     * @param bo 区域报警数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsZoneAlarmBo bo) {
        PlsZoneAlarm add = MapstructUtils.convert(bo, PlsZoneAlarm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改区域报警数据
     *
     * @param bo 区域报警数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsZoneAlarmBo bo) {
        PlsZoneAlarm update = MapstructUtils.convert(bo, PlsZoneAlarm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsZoneAlarm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除区域报警数据信息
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
