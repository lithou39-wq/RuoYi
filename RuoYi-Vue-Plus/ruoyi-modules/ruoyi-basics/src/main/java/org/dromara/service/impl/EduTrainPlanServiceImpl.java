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
import org.dromara.domain.bo.EduTrainPlanBo;
import org.dromara.domain.vo.EduTrainPlanVo;
import org.dromara.domain.EduTrainPlan;
import org.dromara.mapper.EduTrainPlanMapper;
import org.dromara.service.IEduTrainPlanService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 安全教育培训Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EduTrainPlanServiceImpl implements IEduTrainPlanService {

    private final EduTrainPlanMapper baseMapper;

    /**
     * 查询安全教育培训
     *
     * @param id 主键
     * @return 安全教育培训
     */
    @Override
    public EduTrainPlanVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询安全教育培训列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全教育培训分页列表
     */
    @Override
    public TableDataInfo<EduTrainPlanVo> queryPageList(EduTrainPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EduTrainPlan> lqw = buildQueryWrapper(bo);
        Page<EduTrainPlanVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的安全教育培训列表
     *
     * @param bo 查询条件
     * @return 安全教育培训列表
     */
    @Override
    public List<EduTrainPlanVo> queryList(EduTrainPlanBo bo) {
        LambdaQueryWrapper<EduTrainPlan> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EduTrainPlan> buildQueryWrapper(EduTrainPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EduTrainPlan> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EduTrainPlan::getId);
        lqw.like(StringUtils.isNotBlank(bo.getTrainName()), EduTrainPlan::getTrainName, bo.getTrainName());
        lqw.eq(bo.getTrainType() != null, EduTrainPlan::getTrainType, bo.getTrainType());
        lqw.eq(bo.getTrainWay() != null, EduTrainPlan::getTrainWay, bo.getTrainWay());
        lqw.eq(bo.getTrainApproach() != null, EduTrainPlan::getTrainApproach, bo.getTrainApproach());
        lqw.eq(bo.getTrainStudyHour() != null, EduTrainPlan::getTrainStudyHour, bo.getTrainStudyHour());
        lqw.eq(bo.getTrainDateStart() != null, EduTrainPlan::getTrainDateStart, bo.getTrainDateStart());
        lqw.eq(bo.getTrainDateEnd() != null, EduTrainPlan::getTrainDateEnd, bo.getTrainDateEnd());
        lqw.eq(bo.getTrainLevel() != null, EduTrainPlan::getTrainLevel, bo.getTrainLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getTrainOrgnizeDepart()), EduTrainPlan::getTrainOrgnizeDepart, bo.getTrainOrgnizeDepart());
        lqw.eq(StringUtils.isNotBlank(bo.getTrainLocate()), EduTrainPlan::getTrainLocate, bo.getTrainLocate());
        lqw.eq(bo.getParticipantNum() != null, EduTrainPlan::getParticipantNum, bo.getParticipantNum());
        lqw.eq(bo.getQualifyTrainNum() != null, EduTrainPlan::getQualifyTrainNum, bo.getQualifyTrainNum());
        lqw.eq(bo.getUnqualifyTrainNum() != null, EduTrainPlan::getUnqualifyTrainNum, bo.getUnqualifyTrainNum());
        lqw.eq(StringUtils.isNotBlank(bo.getTrainMaterialDocument()), EduTrainPlan::getTrainMaterialDocument, bo.getTrainMaterialDocument());
        lqw.eq(bo.getExameResult() != null, EduTrainPlan::getExameResult, bo.getExameResult());
        lqw.eq(StringUtils.isNotBlank(bo.getAssessor()), EduTrainPlan::getAssessor, bo.getAssessor());
        lqw.eq(bo.getExameDate() != null, EduTrainPlan::getExameDate, bo.getExameDate());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EduTrainPlan::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增安全教育培训
     *
     * @param bo 安全教育培训
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EduTrainPlanBo bo) {
        EduTrainPlan add = MapstructUtils.convert(bo, EduTrainPlan.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改安全教育培训
     *
     * @param bo 安全教育培训
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EduTrainPlanBo bo) {
        EduTrainPlan update = MapstructUtils.convert(bo, EduTrainPlan.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EduTrainPlan entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除安全教育培训信息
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
