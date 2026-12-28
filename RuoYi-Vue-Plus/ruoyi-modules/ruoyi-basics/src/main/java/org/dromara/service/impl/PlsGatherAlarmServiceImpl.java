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
import org.dromara.domain.bo.PlsGatherAlarmBo;
import org.dromara.domain.vo.PlsGatherAlarmVo;
import org.dromara.domain.vo.PlsGatherAlarmPersonVo;
import org.dromara.domain.PlsGatherAlarm;
import org.dromara.domain.PlsGatherAlarmPerson;
import org.dromara.mapper.PlsGatherAlarmMapper;
import org.dromara.mapper.PlsGatherAlarmPersonMapper;
import org.dromara.service.IPlsGatherAlarmService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 人员聚集数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsGatherAlarmServiceImpl implements IPlsGatherAlarmService {

    private final PlsGatherAlarmMapper baseMapper;
    private final PlsGatherAlarmPersonMapper plsGatherAlarmPersonMapper;

    /**
     * 查询人员聚集数据
     */
    @Override
    public PlsGatherAlarmVo queryById(Long id){
        PlsGatherAlarmVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询人员聚集数据列表
     */
    @Override
    public TableDataInfo<PlsGatherAlarmVo> queryPageList(PlsGatherAlarmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsGatherAlarm> lqw = buildQueryWrapper(bo);
        Page<PlsGatherAlarmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员聚集数据列表
     */
    @Override
    public List<PlsGatherAlarmVo> queryList(PlsGatherAlarmBo bo) {
        LambdaQueryWrapper<PlsGatherAlarm> lqw = buildQueryWrapper(bo);
        List<PlsGatherAlarmVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    /**
     * 批量填充额外字段（优化：减少数据库查询次数）
     */
    private void fillExtraFieldsBatch(List<PlsGatherAlarmVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }

        // 1. 收集所有报警ID
        Set<Long> alarmIds = new HashSet<>();
        for (PlsGatherAlarmVo vo : voList) {
            if (vo.getId() != null) {
                alarmIds.add(vo.getId());
            }
        }

        // 2. 批量查询所有关联人员，按gatherAlarmId分组
        Map<Long, List<PlsGatherAlarmPersonVo>> personGroupMap = new HashMap<>();
        if (!alarmIds.isEmpty()) {
            LambdaQueryWrapper<PlsGatherAlarmPerson> lqw = Wrappers.lambdaQuery();
            lqw.in(PlsGatherAlarmPerson::getGatherAlarmId, alarmIds);
            List<PlsGatherAlarmPersonVo> personList = plsGatherAlarmPersonMapper.selectVoList(lqw);
            personGroupMap = personList.stream()
                .collect(Collectors.groupingBy(PlsGatherAlarmPersonVo::getGatherAlarmId));
        }

        // 3. 遍历填充personNames
        for (PlsGatherAlarmVo vo : voList) {
            List<PlsGatherAlarmPersonVo> persons = personGroupMap.get(vo.getId());
            if (persons != null && !persons.isEmpty()) {
                String names = persons.stream()
                    .map(PlsGatherAlarmPersonVo::getPersonName)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.joining(","));
                vo.setPersonNames(names);
            }
        }
    }

    private LambdaQueryWrapper<PlsGatherAlarm> buildQueryWrapper(PlsGatherAlarmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsGatherAlarm> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsGatherAlarm::getId);
        lqw.like(StringUtils.isNotBlank(bo.getGatherAreaName()), PlsGatherAlarm::getGatherAreaName, bo.getGatherAreaName());
        lqw.eq(bo.getGatherLevel() != null, PlsGatherAlarm::getGatherLevel, bo.getGatherLevel());
        lqw.eq(bo.getTime() != null, PlsGatherAlarm::getTime, bo.getTime());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsGatherAlarm::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, PlsGatherAlarm::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsGatherAlarm::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员聚集数据
     *
     * @param bo 人员聚集数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsGatherAlarmBo bo) {
        PlsGatherAlarm add = MapstructUtils.convert(bo, PlsGatherAlarm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员聚集数据
     *
     * @param bo 人员聚集数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsGatherAlarmBo bo) {
        PlsGatherAlarm update = MapstructUtils.convert(bo, PlsGatherAlarm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsGatherAlarm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员聚集数据信息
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
