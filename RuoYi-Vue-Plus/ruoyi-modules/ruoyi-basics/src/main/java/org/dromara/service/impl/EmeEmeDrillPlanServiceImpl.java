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
import org.dromara.domain.bo.EmeEmeDrillPlanBo;
import org.dromara.domain.vo.EmeEmeDrillPlanVo;
import org.dromara.domain.vo.EmeEmePlanInfoVo;
import org.dromara.domain.EmeEmeDrillPlan;
import org.dromara.mapper.EmeEmeDrillPlanMapper;
import org.dromara.mapper.EmeEmePlanInfoMapper;
import org.dromara.service.IEmeEmeDrillPlanService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 应急演练计划信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeDrillPlanServiceImpl implements IEmeEmeDrillPlanService {

    private final EmeEmeDrillPlanMapper baseMapper;
    private final EmeEmePlanInfoMapper emeEmePlanInfoMapper;

    /**
     * 查询应急演练计划信息
     *
     * @param id 主键
     * @return 应急演练计划信息
     */
    @Override
    public EmeEmeDrillPlanVo queryById(Long id){
        EmeEmeDrillPlanVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询应急演练计划信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急演练计划信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeDrillPlanVo> queryPageList(EmeEmeDrillPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeDrillPlan> lqw = buildQueryWrapper(bo);
        Page<EmeEmeDrillPlanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急演练计划信息列表
     *
     * @param bo 查询条件
     * @return 应急演练计划信息列表
     */
    @Override
    public List<EmeEmeDrillPlanVo> queryList(EmeEmeDrillPlanBo bo) {
        LambdaQueryWrapper<EmeEmeDrillPlan> lqw = buildQueryWrapper(bo);
        List<EmeEmeDrillPlanVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<EmeEmeDrillPlan> buildQueryWrapper(EmeEmeDrillPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeDrillPlan> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeDrillPlan::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getDrillCode()), EmeEmeDrillPlan::getDrillCode, bo.getDrillCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrillName()), EmeEmeDrillPlan::getDrillName, bo.getDrillName());
        lqw.eq(bo.getDrillType() != null, EmeEmeDrillPlan::getDrillType, bo.getDrillType());
        lqw.eq(bo.getPlanId() != null, EmeEmeDrillPlan::getPlanId, bo.getPlanId());
        lqw.eq(bo.getDrillLevel() != null, EmeEmeDrillPlan::getDrillLevel, bo.getDrillLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillScene()), EmeEmeDrillPlan::getDrillScene, bo.getDrillScene());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillPlace()), EmeEmeDrillPlan::getDrillPlace, bo.getDrillPlace());
        lqw.eq(bo.getFinishDate() != null, EmeEmeDrillPlan::getFinishDate, bo.getFinishDate());
        lqw.eq(bo.getParticNum() != null, EmeEmeDrillPlan::getParticNum, bo.getParticNum());
        lqw.eq(StringUtils.isNotBlank(bo.getAttach()), EmeEmeDrillPlan::getAttach, bo.getAttach());
        lqw.eq(bo.getPlanState() != null, EmeEmeDrillPlan::getPlanState, bo.getPlanState());
        lqw.like(StringUtils.isNotBlank(bo.getWriterByName()), EmeEmeDrillPlan::getWriterByName, bo.getWriterByName());
        lqw.like(StringUtils.isNotBlank(bo.getCheckByName()), EmeEmeDrillPlan::getCheckByName, bo.getCheckByName());
        lqw.eq(bo.getAuthorizeTime() != null, EmeEmeDrillPlan::getAuthorizeTime, bo.getAuthorizeTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeDrillPlan::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急演练计划信息
     *
     * @param bo 应急演练计划信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeDrillPlanBo bo) {
        EmeEmeDrillPlan add = MapstructUtils.convert(bo, EmeEmeDrillPlan.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急演练计划信息
     *
     * @param bo 应急演练计划信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeDrillPlanBo bo) {
        EmeEmeDrillPlan update = MapstructUtils.convert(bo, EmeEmeDrillPlan.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeDrillPlan entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（预案名称）
     */
    private void fillExtraFieldsBatch(List<EmeEmeDrillPlanVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        Set<Long> planIds = new HashSet<>();
        for (EmeEmeDrillPlanVo vo : voList) {
            if (vo.getPlanId() != null) {
                planIds.add(vo.getPlanId());
            }
        }
        Map<Long, EmeEmePlanInfoVo> planMap = new HashMap<>();
        if (!planIds.isEmpty()) {
            List<EmeEmePlanInfoVo> plans = emeEmePlanInfoMapper.selectVoByIds(planIds);
            planMap = plans.stream().collect(Collectors.toMap(EmeEmePlanInfoVo::getId, Function.identity(), (v1, v2) -> v1));
        }
        for (EmeEmeDrillPlanVo vo : voList) {
            if (vo.getPlanId() != null) {
                EmeEmePlanInfoVo planVo = planMap.get(vo.getPlanId());
                if (planVo != null) {
                    vo.setPlanName(planVo.getPlanName());
                }
            }
        }
    }

    /**
     * 校验并批量删除应急演练计划信息信息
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
