package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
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
import org.dromara.domain.bo.EnforcementPlanBo;
import org.dromara.domain.vo.BaseCompanyRecordVo;
import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.EnforcementPlan;
import org.dromara.mapper.EnforcementPlanMapper;
import org.dromara.service.IBaseCompanyRecordService;
import org.dromara.service.IEnforcementPlanService;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 执法检查计划Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EnforcementPlanServiceImpl implements IEnforcementPlanService {

    private final EnforcementPlanMapper baseMapper;
    private final IBaseCompanyRecordService companyRecordService;

    /**
     * 查询执法检查计划
     *
     * @param id 主键
     * @return 执法检查计划
     */
    @Override
    public EnforcementPlanVo queryById(Long id){
        EnforcementPlanVo vo = baseMapper.selectVoById(id);
        fillCompanyName(vo);
        return vo;
    }

    /**
     * 分页查询执法检查计划列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查计划分页列表
     */
    @Override
    public TableDataInfo<EnforcementPlanVo> queryPageList(EnforcementPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EnforcementPlan> lqw = buildQueryWrapper(bo);
        Page<EnforcementPlanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillCompanyName(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的执法检查计划列表
     *
     * @param bo 查询条件
     * @return 执法检查计划列表
     */
    @Override
    public List<EnforcementPlanVo> queryList(EnforcementPlanBo bo) {
        LambdaQueryWrapper<EnforcementPlan> lqw = buildQueryWrapper(bo);
        List<EnforcementPlanVo> list = baseMapper.selectVoList(lqw);
        fillCompanyName(list);
        return list;
    }

    private void fillCompanyName(EnforcementPlanVo vo) {
        if (vo != null && vo.getEnforcementUnit() != null) {
            BaseCompanyRecordVo company = companyRecordService.queryById(vo.getEnforcementUnit());
            if (company != null) {
                vo.setEnforcementUnitName(company.getCompanyName());
            }
        }
    }

    private void fillCompanyName(List<EnforcementPlanVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (EnforcementPlanVo vo : list) {
            fillCompanyName(vo);
        }
    }

    private LambdaQueryWrapper<EnforcementPlan> buildQueryWrapper(EnforcementPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EnforcementPlan> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EnforcementPlan::getId);
        lqw.eq(bo.getEnforcementUnit() != null, EnforcementPlan::getEnforcementUnit, bo.getEnforcementUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getEnforcementCode()), EnforcementPlan::getEnforcementCode, bo.getEnforcementCode());
        lqw.eq(bo.getEnforcementType() != null, EnforcementPlan::getEnforcementType, bo.getEnforcementType());
        lqw.eq(bo.getEnforcementStartTime() != null, EnforcementPlan::getEnforcementStartTime, bo.getEnforcementStartTime());
        lqw.eq(bo.getEnforcementEndTime() != null, EnforcementPlan::getEnforcementEndTime, bo.getEnforcementEndTime());
        lqw.eq(bo.getIsCovertInspection() != null, EnforcementPlan::getIsCovertInspection, bo.getIsCovertInspection());
        lqw.eq(bo.getIsReportVerification() != null, EnforcementPlan::getIsReportVerification, bo.getIsReportVerification());
        lqw.eq(StringUtils.isNotBlank(bo.getLawEnTaskStatus()), EnforcementPlan::getLawEnTaskStatus, bo.getLawEnTaskStatus());
        lqw.like(StringUtils.isNotBlank(bo.getInitiatorName()), EnforcementPlan::getInitiatorName, bo.getInitiatorName());
        lqw.eq(bo.getNitiatorTime() != null, EnforcementPlan::getNitiatorTime, bo.getNitiatorTime());
        lqw.eq(StringUtils.isNotBlank(bo.getLawEnTaskDes()), EnforcementPlan::getLawEnTaskDes, bo.getLawEnTaskDes());
        lqw.eq(StringUtils.isNotBlank(bo.getLawEnTaskMission()), EnforcementPlan::getLawEnTaskMission, bo.getLawEnTaskMission());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EnforcementPlan::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增执法检查计划
     *
     * @param bo 执法检查计划
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EnforcementPlanBo bo) {
        EnforcementPlan add = MapstructUtils.convert(bo, EnforcementPlan.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改执法检查计划
     *
     * @param bo 执法检查计划
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EnforcementPlanBo bo) {
        EnforcementPlan update = MapstructUtils.convert(bo, EnforcementPlan.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EnforcementPlan entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除执法检查计划信息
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
