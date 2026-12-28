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
import org.dromara.domain.PrevRiskEvent;
import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.domain.bo.PrevRiskEventMeasuresBo;
import org.dromara.domain.vo.PrevRiskEventMeasuresVo;
import org.dromara.mapper.PrevRiskEventMapper;
import org.dromara.mapper.PrevRiskEventMeasuresMapper;
import org.dromara.service.IPrevRiskEventMeasuresService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 风险管控措施数据Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskEventMeasuresServiceImpl implements IPrevRiskEventMeasuresService {

    private final PrevRiskEventMeasuresMapper baseMapper;
    private final PrevRiskEventMapper prevRiskEventMapper;

    /**
     * 查询风险管控措施数据
     *
     * @param id 主键
     * @return 风险管控措施数据
     */
    @Override
    public PrevRiskEventMeasuresVo queryById(Long id){
        PrevRiskEventMeasuresVo prevRiskEventMeasuresVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskEventMeasuresVo);
        return prevRiskEventMeasuresVo;
    }

    /**
     * 分页查询风险管控措施数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险管控措施数据分页列表
     */
    @Override
    public TableDataInfo<PrevRiskEventMeasuresVo> queryPageList(PrevRiskEventMeasuresBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskEventMeasures> lqw = buildQueryWrapper(bo);
        Page<PrevRiskEventMeasuresVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险管控措施数据列表
     *
     * @param bo 查询条件
     * @return 风险管控措施数据列表
     */
    @Override
    public List<PrevRiskEventMeasuresVo> queryList(PrevRiskEventMeasuresBo bo) {
        LambdaQueryWrapper<PrevRiskEventMeasures> lqw = buildQueryWrapper(bo);
        List<PrevRiskEventMeasuresVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskEventMeasuresVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> eventIds = vos.stream()
            .map(PrevRiskEventMeasuresVo::getRiskEventId)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        Map<Long, String> eventMap = eventIds.isEmpty() ? Map.of() :
            prevRiskEventMapper.selectList(Wrappers.lambdaQuery(PrevRiskEvent.class).in(PrevRiskEvent::getId, eventIds))
                .stream().collect(Collectors.toMap(PrevRiskEvent::getId, PrevRiskEvent::getRiskEventName, (k1, k2) -> k1));

        for (PrevRiskEventMeasuresVo vo : vos) {
            vo.setRiskEventName(eventMap.get(vo.getRiskEventId()));
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevRiskEventMeasuresVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskEventMeasures> buildQueryWrapper(PrevRiskEventMeasuresBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskEventMeasures> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskEventMeasures::getId);
        lqw.eq(bo.getRiskEventId() != null, PrevRiskEventMeasures::getRiskEventId, bo.getRiskEventId());
        lqw.eq(bo.getDataSrc() != null, PrevRiskEventMeasures::getDataSrc, bo.getDataSrc());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskMeasureDesc()), PrevRiskEventMeasures::getRiskMeasureDesc, bo.getRiskMeasureDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getTroubleshootContent()), PrevRiskEventMeasures::getTroubleshootContent, bo.getTroubleshootContent());
        lqw.eq(bo.getClassify1() != null, PrevRiskEventMeasures::getClassify1, bo.getClassify1());
        lqw.eq(StringUtils.isNotBlank(bo.getClassify2()), PrevRiskEventMeasures::getClassify2, bo.getClassify2());
        lqw.eq(StringUtils.isNotBlank(bo.getClassify3()), PrevRiskEventMeasures::getClassify3, bo.getClassify3());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskEventMeasures::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增风险管控措施数据
     *
     * @param bo 风险管控措施数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskEventMeasuresBo bo) {
        PrevRiskEventMeasures add = MapstructUtils.convert(bo, PrevRiskEventMeasures.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改风险管控措施数据
     *
     * @param bo 风险管控措施数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskEventMeasuresBo bo) {
        PrevRiskEventMeasures update = MapstructUtils.convert(bo, PrevRiskEventMeasures.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskEventMeasures entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险管控措施数据信息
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
