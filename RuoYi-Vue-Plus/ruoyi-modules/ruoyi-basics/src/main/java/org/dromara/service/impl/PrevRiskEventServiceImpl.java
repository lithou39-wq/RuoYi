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
import org.dromara.domain.PrevRiskEvent;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.domain.bo.PrevRiskEventBo;
import org.dromara.domain.vo.PrevRiskEventVo;
import org.dromara.mapper.PrevRiskEventMapper;
import org.dromara.mapper.PrevRiskUnitMapper;
import org.dromara.service.IPrevRiskEventService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 风险事件信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskEventServiceImpl implements IPrevRiskEventService {

    private final PrevRiskEventMapper baseMapper;
    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final DeptService deptService;

    /**
     * 查询风险事件信息
     *
     * @param id 主键
     * @return 风险事件信息
     */
    @Override
    public PrevRiskEventVo queryById(Long id){
        PrevRiskEventVo prevRiskEventVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskEventVo);
        return prevRiskEventVo;
    }

    /**
     * 分页查询风险事件信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险事件信息分页列表
     */
    @Override
    public TableDataInfo<PrevRiskEventVo> queryPageList(PrevRiskEventBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskEvent> lqw = buildQueryWrapper(bo);
        Page<PrevRiskEventVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险事件信息列表
     *
     * @param bo 查询条件
     * @return 风险事件信息列表
     */
    @Override
    public List<PrevRiskEventVo> queryList(PrevRiskEventBo bo) {
        LambdaQueryWrapper<PrevRiskEvent> lqw = buildQueryWrapper(bo);
        List<PrevRiskEventVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskEventVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> unitIds = new HashSet<>();
        for (PrevRiskEventVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getRiskUnitId() != null) unitIds.add(vo.getRiskUnitId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, String> unitMap = unitIds.isEmpty() ? Map.of() :
            prevRiskUnitMapper.selectList(Wrappers.lambdaQuery(PrevRiskUnit.class).in(PrevRiskUnit::getId, unitIds))
                .stream().collect(Collectors.toMap(PrevRiskUnit::getId, PrevRiskUnit::getRiskUnitName, (k1, k2) -> k1));

        for (PrevRiskEventVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            vo.setRiskUnitName(unitMap.get(vo.getRiskUnitId()));
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevRiskEventVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskEvent> buildQueryWrapper(PrevRiskEventBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskEvent> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskEvent::getId);
        lqw.eq(bo.getRiskUnitId() != null, PrevRiskEvent::getRiskUnitId, bo.getRiskUnitId());
        lqw.like(StringUtils.isNotBlank(bo.getRiskEventName()), PrevRiskEvent::getRiskEventName, bo.getRiskEventName());
        lqw.eq(StringUtils.isNotBlank(bo.getEventType()), PrevRiskEvent::getEventType, bo.getEventType());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentConsequence()), PrevRiskEvent::getAccidentConsequence, bo.getAccidentConsequence());
        lqw.eq(bo.getLsL() != null, PrevRiskEvent::getLsL, bo.getLsL());
        lqw.eq(bo.getLsS() != null, PrevRiskEvent::getLsS, bo.getLsS());
        lqw.eq(bo.getLecL() != null, PrevRiskEvent::getLecL, bo.getLecL());
        lqw.eq(bo.getLecE() != null, PrevRiskEvent::getLecE, bo.getLecE());
        lqw.eq(bo.getLecC() != null, PrevRiskEvent::getLecC, bo.getLecC());
        lqw.eq(bo.getLevel() != null, PrevRiskEvent::getLevel, bo.getLevel());
        lqw.eq(bo.getControlLevel() != null, PrevRiskEvent::getControlLevel, bo.getControlLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getControlPerson()), PrevRiskEvent::getControlPerson, bo.getControlPerson());
        lqw.eq(bo.getDeptId() != null, PrevRiskEvent::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskEvent::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增风险事件信息
     *
     * @param bo 风险事件信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskEventBo bo) {
        PrevRiskEvent add = MapstructUtils.convert(bo, PrevRiskEvent.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改风险事件信息
     *
     * @param bo 风险事件信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskEventBo bo) {
        PrevRiskEvent update = MapstructUtils.convert(bo, PrevRiskEvent.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskEvent entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险事件信息信息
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
