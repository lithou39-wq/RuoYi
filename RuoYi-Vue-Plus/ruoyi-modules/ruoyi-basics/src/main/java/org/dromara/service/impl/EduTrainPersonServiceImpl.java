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
import org.dromara.domain.bo.EduTrainPersonBo;
import org.dromara.domain.vo.EduTrainPersonVo;
import org.dromara.domain.vo.EduTrainPlanVo;
import org.dromara.domain.EduTrainPerson;
import org.dromara.mapper.EduTrainPersonMapper;
import org.dromara.mapper.EduTrainPlanMapper;
import org.dromara.service.IEduTrainPersonService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 安全培训人员考试记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EduTrainPersonServiceImpl implements IEduTrainPersonService {

    private final EduTrainPersonMapper baseMapper;
    private final EduTrainPlanMapper eduTrainPlanMapper;

    /**
     * 查询安全培训人员考试记录
     */
    @Override
    public EduTrainPersonVo queryById(Long id){
        EduTrainPersonVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询安全培训人员考试记录列表
     */
    @Override
    public TableDataInfo<EduTrainPersonVo> queryPageList(EduTrainPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EduTrainPerson> lqw = buildQueryWrapper(bo);
        Page<EduTrainPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的安全培训人员考试记录列表
     */
    @Override
    public List<EduTrainPersonVo> queryList(EduTrainPersonBo bo) {
        LambdaQueryWrapper<EduTrainPerson> lqw = buildQueryWrapper(bo);
        List<EduTrainPersonVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    /**
     * 批量填充额外字段（优化：减少数据库查询次数）
     */
    private void fillExtraFieldsBatch(List<EduTrainPersonVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }

        // 1. 收集所有需要查询的培训计划ID
        Set<Long> trainIds = new HashSet<>();
        for (EduTrainPersonVo vo : voList) {
            if (vo.getTrainId() != null) {
                trainIds.add(vo.getTrainId());
            }
        }

        // 2. 批量查询并构建缓存Map
        Map<Long, EduTrainPlanVo> planMap = new HashMap<>();
        if (!trainIds.isEmpty()) {
            List<EduTrainPlanVo> plans = eduTrainPlanMapper.selectVoByIds(trainIds);
            planMap = plans.stream()
                .collect(Collectors.toMap(EduTrainPlanVo::getId, Function.identity(), (v1, v2) -> v1));
        }

        // 3. 遍历填充
        for (EduTrainPersonVo vo : voList) {
            if (vo.getTrainId() != null) {
                EduTrainPlanVo planVo = planMap.get(vo.getTrainId());
                if (planVo != null) {
                    vo.setTrainName(planVo.getTrainName());
                }
            }
        }
    }

    private LambdaQueryWrapper<EduTrainPerson> buildQueryWrapper(EduTrainPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EduTrainPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EduTrainPerson::getId);
        lqw.eq(bo.getTrainId() != null, EduTrainPerson::getTrainId, bo.getTrainId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), EduTrainPerson::getPersonName, bo.getPersonName());
        lqw.eq(bo.getExamDate() != null, EduTrainPerson::getExamDate, bo.getExamDate());
        lqw.eq(bo.getExameResult() != null, EduTrainPerson::getExameResult, bo.getExameResult());
        lqw.eq(bo.getTotalScore() != null, EduTrainPerson::getTotalScore, bo.getTotalScore());
        lqw.eq(bo.getPassScore() != null, EduTrainPerson::getPassScore, bo.getPassScore());
        lqw.eq(bo.getExameScore() != null, EduTrainPerson::getExameScore, bo.getExameScore());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EduTrainPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增安全培训人员考试记录
     *
     * @param bo 安全培训人员考试记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EduTrainPersonBo bo) {
        EduTrainPerson add = MapstructUtils.convert(bo, EduTrainPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改安全培训人员考试记录
     *
     * @param bo 安全培训人员考试记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EduTrainPersonBo bo) {
        EduTrainPerson update = MapstructUtils.convert(bo, EduTrainPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EduTrainPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除安全培训人员考试记录信息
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
