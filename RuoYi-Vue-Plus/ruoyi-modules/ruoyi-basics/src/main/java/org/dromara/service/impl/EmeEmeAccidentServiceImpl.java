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
import org.dromara.domain.bo.EmeEmeAccidentBo;
import org.dromara.domain.vo.EmeEmeAccidentVo;
import org.dromara.domain.EmeEmeAccident;
import org.dromara.mapper.EmeEmeAccidentMapper;
import org.dromara.service.IEmeEmeAccidentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 事故事件信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeAccidentServiceImpl implements IEmeEmeAccidentService {

    private final EmeEmeAccidentMapper baseMapper;
    private final org.dromara.mapper.EmeEmeSdsMapper emeEmeSdsMapper;
    private final org.dromara.mapper.EmeEmePlanInfoMapper emeEmePlanInfoMapper;

    /**
     * 查询事故事件信息
     *
     * @param id 主键
     * @return 事故事件信息
     */
    @Override
    public EmeEmeAccidentVo queryById(Long id){
        EmeEmeAccidentVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询事故事件信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 事故事件信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeAccidentVo> queryPageList(EmeEmeAccidentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeAccident> lqw = buildQueryWrapper(bo);
        Page<EmeEmeAccidentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的事故事件信息列表
     *
     * @param bo 查询条件
     * @return 事故事件信息列表
     */
    @Override
    public List<EmeEmeAccidentVo> queryList(EmeEmeAccidentBo bo) {
        LambdaQueryWrapper<EmeEmeAccident> lqw = buildQueryWrapper(bo);
        List<EmeEmeAccidentVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(EmeEmeAccidentVo vo) {
        if (vo != null) {
            if (vo.getPlanId() != null) {
                org.dromara.domain.vo.EmeEmePlanInfoVo planVo = emeEmePlanInfoMapper.selectVoById(vo.getPlanId());
                if (planVo != null) {
                    vo.setPlanName(planVo.getPlanName());
                }
            }
            if (StringUtils.isNotBlank(vo.getSdsId())) {
                List<Long> ids = java.util.Arrays.stream(vo.getSdsId().split(","))
                    .filter(StringUtils::isNotBlank)
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(java.util.stream.Collectors.toList());
                if (cn.hutool.core.collection.CollUtil.isNotEmpty(ids)) {
                    List<org.dromara.domain.vo.EmeEmeSdsVo> sdsList = emeEmeSdsMapper.selectVoByIds(ids);
                    if (cn.hutool.core.collection.CollUtil.isNotEmpty(sdsList)) {
                        String names = sdsList.stream().map(org.dromara.domain.vo.EmeEmeSdsVo::getSdsName).collect(java.util.stream.Collectors.joining(","));
                        vo.setSdsName(names);
                    }
                }
            }
        }
    }

    private void fillExtraFields(List<EmeEmeAccidentVo> list) {
        if (cn.hutool.core.collection.CollUtil.isEmpty(list)) {
            return;
        }
        
        List<Long> planIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(EmeEmeAccidentVo::getPlanId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(java.util.stream.Collectors.toList());
        if (cn.hutool.core.collection.CollUtil.isNotEmpty(planIds)) {
            List<org.dromara.domain.vo.EmeEmePlanInfoVo> planList = emeEmePlanInfoMapper.selectVoByIds(planIds);
            if (cn.hutool.core.collection.CollUtil.isNotEmpty(planList)) {
                Map<Long, String> planNameMap = planList.stream()
                    .collect(java.util.stream.Collectors.toMap(org.dromara.domain.vo.EmeEmePlanInfoVo::getId, org.dromara.domain.vo.EmeEmePlanInfoVo::getPlanName, (key1, key2) -> key2));
                for (EmeEmeAccidentVo vo : list) {
                    if (vo != null && vo.getPlanId() != null) {
                        vo.setPlanName(planNameMap.get(vo.getPlanId()));
                    }
                }
            }
        }

        List<Long> sdsIdsAll = new java.util.ArrayList<>();
        for (EmeEmeAccidentVo vo : list) {
            if (vo != null && StringUtils.isNotBlank(vo.getSdsId())) {
                List<Long> ids = java.util.Arrays.stream(vo.getSdsId().split(","))
                    .filter(StringUtils::isNotBlank)
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(java.util.stream.Collectors.toList());
                sdsIdsAll.addAll(ids);
            }
        }
        sdsIdsAll = sdsIdsAll.stream().distinct().collect(java.util.stream.Collectors.toList());
        
        if (cn.hutool.core.collection.CollUtil.isNotEmpty(sdsIdsAll)) {
            List<org.dromara.domain.vo.EmeEmeSdsVo> sdsList = emeEmeSdsMapper.selectVoByIds(sdsIdsAll);
            if (cn.hutool.core.collection.CollUtil.isNotEmpty(sdsList)) {
                Map<Long, String> sdsNameMap = sdsList.stream()
                    .collect(java.util.stream.Collectors.toMap(org.dromara.domain.vo.EmeEmeSdsVo::getId, org.dromara.domain.vo.EmeEmeSdsVo::getSdsName, (key1, key2) -> key2));
                for (EmeEmeAccidentVo vo : list) {
                    if (vo != null && StringUtils.isNotBlank(vo.getSdsId())) {
                        List<Long> ids = java.util.Arrays.stream(vo.getSdsId().split(","))
                            .filter(StringUtils::isNotBlank)
                            .map(String::trim)
                            .map(Long::parseLong)
                            .collect(java.util.stream.Collectors.toList());
                        List<String> names = new java.util.ArrayList<>();
                        for (Long id : ids) {
                            if (sdsNameMap.containsKey(id)) {
                                names.add(sdsNameMap.get(id));
                            }
                        }
                        if (cn.hutool.core.collection.CollUtil.isNotEmpty(names)) {
                            vo.setSdsName(String.join(",", names));
                        }
                    }
                }
            }
        }
    }

    private LambdaQueryWrapper<EmeEmeAccident> buildQueryWrapper(EmeEmeAccidentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeAccident> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeAccident::getId);
        lqw.like(StringUtils.isNotBlank(bo.getAccidentName()), EmeEmeAccident::getAccidentName, bo.getAccidentName());
        lqw.eq(bo.getAccidentTime() != null, EmeEmeAccident::getAccidentTime, bo.getAccidentTime());
        lqw.eq(bo.getAccidentLevel() != null, EmeEmeAccident::getAccidentLevel, bo.getAccidentLevel());
        lqw.eq(bo.getPlanId() != null, EmeEmeAccident::getPlanId, bo.getPlanId());
        lqw.eq(StringUtils.isNotBlank(bo.getSdsId()), EmeEmeAccident::getSdsId, bo.getSdsId());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentDevice()), EmeEmeAccident::getAccidentDevice, bo.getAccidentDevice());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentType()), EmeEmeAccident::getAccidentType, bo.getAccidentType());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentLocation()), EmeEmeAccident::getAccidentLocation, bo.getAccidentLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentContent()), EmeEmeAccident::getAccidentContent, bo.getAccidentContent());
        lqw.eq(StringUtils.isNotBlank(bo.getDispatcher()), EmeEmeAccident::getDispatcher, bo.getDispatcher());
        lqw.eq(StringUtils.isNotBlank(bo.getCaller()), EmeEmeAccident::getCaller, bo.getCaller());
        lqw.eq(StringUtils.isNotBlank(bo.getPoliceCall()), EmeEmeAccident::getPoliceCall, bo.getPoliceCall());
        lqw.eq(bo.getPoliceTime() != null, EmeEmeAccident::getPoliceTime, bo.getPoliceTime());
        lqw.eq(bo.getDeathToll() != null, EmeEmeAccident::getDeathToll, bo.getDeathToll());
        lqw.eq(bo.getSeriouslyInjuredNumber() != null, EmeEmeAccident::getSeriouslyInjuredNumber, bo.getSeriouslyInjuredNumber());
        lqw.eq(bo.getMinorInjuriesNumber() != null, EmeEmeAccident::getMinorInjuriesNumber, bo.getMinorInjuriesNumber());
        lqw.eq(bo.getMissingNumber() != null, EmeEmeAccident::getMissingNumber, bo.getMissingNumber());
        lqw.eq(bo.getTrappedNumber() != null, EmeEmeAccident::getTrappedNumber, bo.getTrappedNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentOverview()), EmeEmeAccident::getAccidentOverview, bo.getAccidentOverview());
        lqw.eq(bo.getDispositionStatus() != null, EmeEmeAccident::getDispositionStatus, bo.getDispositionStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentPic()), EmeEmeAccident::getAccidentPic, bo.getAccidentPic());
        lqw.eq(bo.getAccidentStatus() != null, EmeEmeAccident::getAccidentStatus, bo.getAccidentStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeAccident::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeAccident::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增事故事件信息
     *
     * @param bo 事故事件信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeAccidentBo bo) {
        EmeEmeAccident add = MapstructUtils.convert(bo, EmeEmeAccident.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改事故事件信息
     *
     * @param bo 事故事件信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeAccidentBo bo) {
        EmeEmeAccident update = MapstructUtils.convert(bo, EmeEmeAccident.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeAccident entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除事故事件信息信息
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
