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
import org.dromara.domain.bo.EmeEmeDrillProcessBo;
import org.dromara.domain.vo.EmeEmeDrillProcessVo;
import org.dromara.domain.vo.EmeEmeDrillPlanVo;
import org.dromara.domain.EmeEmeDrillProcess;
import org.dromara.mapper.EmeEmeDrillProcessMapper;
import org.dromara.mapper.EmeEmeDrillPlanMapper;
import org.dromara.service.IEmeEmeDrillProcessService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 应急演练实施过程记录信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeDrillProcessServiceImpl implements IEmeEmeDrillProcessService {

    private final EmeEmeDrillProcessMapper baseMapper;
    private final EmeEmeDrillPlanMapper emeEmeDrillPlanMapper;

    /**
     * 查询应急演练实施过程记录信息
     *
     * @param id 主键
     * @return 应急演练实施过程记录信息
     */
    @Override
    public EmeEmeDrillProcessVo queryById(Long id){
        EmeEmeDrillProcessVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询应急演练实施过程记录信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急演练实施过程记录信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeDrillProcessVo> queryPageList(EmeEmeDrillProcessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeDrillProcess> lqw = buildQueryWrapper(bo);
        Page<EmeEmeDrillProcessVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急演练实施过程记录信息列表
     *
     * @param bo 查询条件
     * @return 应急演练实施过程记录信息列表
     */
    @Override
    public List<EmeEmeDrillProcessVo> queryList(EmeEmeDrillProcessBo bo) {
        LambdaQueryWrapper<EmeEmeDrillProcess> lqw = buildQueryWrapper(bo);
        List<EmeEmeDrillProcessVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<EmeEmeDrillProcess> buildQueryWrapper(EmeEmeDrillProcessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeDrillProcess> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeDrillProcess::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getRecordCode()), EmeEmeDrillProcess::getRecordCode, bo.getRecordCode());
        lqw.eq(bo.getDrillId() != null, EmeEmeDrillProcess::getDrillId, bo.getDrillId());
        lqw.eq(bo.getDrillStart() != null, EmeEmeDrillProcess::getDrillStart, bo.getDrillStart());
        lqw.eq(bo.getDrillEnd() != null, EmeEmeDrillProcess::getDrillEnd, bo.getDrillEnd());
        lqw.eq(bo.getParticNum() != null, EmeEmeDrillProcess::getParticNum, bo.getParticNum());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillProcess()), EmeEmeDrillProcess::getDrillProcess, bo.getDrillProcess());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillEstimate()), EmeEmeDrillProcess::getDrillEstimate, bo.getDrillEstimate());
        lqw.eq(StringUtils.isNotBlank(bo.getProblem()), EmeEmeDrillProcess::getProblem, bo.getProblem());
        lqw.eq(StringUtils.isNotBlank(bo.getImproveMeansure()), EmeEmeDrillProcess::getImproveMeansure, bo.getImproveMeansure());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillPlan()), EmeEmeDrillProcess::getDrillPlan, bo.getDrillPlan());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillAssementReport()), EmeEmeDrillProcess::getDrillAssementReport, bo.getDrillAssementReport());
        lqw.eq(StringUtils.isNotBlank(bo.getDrillScript()), EmeEmeDrillProcess::getDrillScript, bo.getDrillScript());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeDrillProcess::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急演练实施过程记录信息
     *
     * @param bo 应急演练实施过程记录信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeDrillProcessBo bo) {
        EmeEmeDrillProcess add = MapstructUtils.convert(bo, EmeEmeDrillProcess.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急演练实施过程记录信息
     *
     * @param bo 应急演练实施过程记录信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeDrillProcessBo bo) {
        EmeEmeDrillProcess update = MapstructUtils.convert(bo, EmeEmeDrillProcess.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeDrillProcess entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（演练计划名称）
     */
    private void fillExtraFieldsBatch(List<EmeEmeDrillProcessVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        Set<Long> drillIds = new HashSet<>();
        for (EmeEmeDrillProcessVo vo : voList) {
            if (vo.getDrillId() != null) {
                drillIds.add(vo.getDrillId());
            }
        }
        Map<Long, EmeEmeDrillPlanVo> drillPlanMap = new HashMap<>();
        if (!drillIds.isEmpty()) {
            List<EmeEmeDrillPlanVo> plans = emeEmeDrillPlanMapper.selectVoByIds(drillIds);
            drillPlanMap = plans.stream().collect(Collectors.toMap(EmeEmeDrillPlanVo::getId, Function.identity(), (v1, v2) -> v1));
        }
        for (EmeEmeDrillProcessVo vo : voList) {
            if (vo.getDrillId() != null) {
                EmeEmeDrillPlanVo planVo = drillPlanMap.get(vo.getDrillId());
                if (planVo != null) {
                    vo.setDrillName(planVo.getDrillName());
                }
            }
        }
    }

    /**
     * 校验并批量删除应急演练实施过程记录信息信息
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
