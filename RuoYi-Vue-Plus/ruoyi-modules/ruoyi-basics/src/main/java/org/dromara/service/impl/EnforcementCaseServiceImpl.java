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
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.EnforcementCaseBo;
import org.dromara.domain.vo.EnforcementCaseVo;
import org.dromara.domain.vo.EnforcementPersonnelVo;
import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.EnforcementCase;
import org.dromara.mapper.EnforcementCaseMapper;
import org.dromara.service.IEnforcementCaseService;
import org.dromara.service.IEnforcementPersonnelService;
import org.dromara.service.IEnforcementPlanService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 执法案件管理Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EnforcementCaseServiceImpl implements IEnforcementCaseService {

    private final EnforcementCaseMapper baseMapper;
    @Lazy
    private final IEnforcementPlanService enforcementPlanService;
    private final IEnforcementPersonnelService enforcementPersonnelService;

    /**
     * 查询执法案件管理
     *
     * @param id 主键
     * @return 执法案件管理
     */
    @Override
    public EnforcementCaseVo queryById(Long id){
        EnforcementCaseVo vo = baseMapper.selectVoById(id);
        fillRelated(vo);
        return vo;
    }

    /**
     * 分页查询执法案件管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法案件管理分页列表
     */
    @Override
    public TableDataInfo<EnforcementCaseVo> queryPageList(EnforcementCaseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EnforcementCase> lqw = buildQueryWrapper(bo);
        Page<EnforcementCaseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillRelated(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的执法案件管理列表
     *
     * @param bo 查询条件
     * @return 执法案件管理列表
     */
    @Override
    public List<EnforcementCaseVo> queryList(EnforcementCaseBo bo) {
        LambdaQueryWrapper<EnforcementCase> lqw = buildQueryWrapper(bo);
        List<EnforcementCaseVo> list = baseMapper.selectVoList(lqw);
        fillRelated(list);
        return list;
    }

    private void fillRelated(EnforcementCaseVo vo) {
        if (vo == null) {
            return;
        }
        // 填充执法检查计划编号
        if (vo.getEnforcementId() != null) {
            EnforcementPlanVo plan = enforcementPlanService.queryById(vo.getEnforcementId());
            if (plan != null) {
                vo.setEnforcementCode(plan.getEnforcementCode());
            }
        }
        // 填充执法人员姓名
        if (vo.getInspectionPersonId() != null) {
            EnforcementPersonnelVo personnel = enforcementPersonnelService.queryById(vo.getInspectionPersonId());
            if (personnel != null) {
                vo.setInspectionPersonName(personnel.getPersonnelName());
            }
        }
    }

    private void fillRelated(List<EnforcementCaseVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (EnforcementCaseVo vo : list) {
            fillRelated(vo);
        }
    }

    private LambdaQueryWrapper<EnforcementCase> buildQueryWrapper(EnforcementCaseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EnforcementCase> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EnforcementCase::getId);
        lqw.eq(bo.getEnforcementId() != null, EnforcementCase::getEnforcementId, bo.getEnforcementId());
        lqw.like(StringUtils.isNotBlank(bo.getCaseName()), EnforcementCase::getCaseName, bo.getCaseName());
        lqw.eq(StringUtils.isNotBlank(bo.getCaseCode()), EnforcementCase::getCaseCode, bo.getCaseCode());
        lqw.eq(StringUtils.isNotBlank(bo.getLawEnforcementDepartment()), EnforcementCase::getLawEnforcementDepartment, bo.getLawEnforcementDepartment());
        lqw.eq(bo.getInspectionPersonId() != null, EnforcementCase::getInspectionPersonId, bo.getInspectionPersonId());
        lqw.eq(bo.getIlingTime() != null, EnforcementCase::getIlingTime, bo.getIlingTime());
        lqw.eq(bo.getClosingTime() != null, EnforcementCase::getClosingTime, bo.getClosingTime());
        lqw.eq(StringUtils.isNotBlank(bo.getEnforceDoc()), EnforcementCase::getEnforceDoc, bo.getEnforceDoc());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EnforcementCase::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增执法案件管理
     *
     * @param bo 执法案件管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EnforcementCaseBo bo) {
        EnforcementCase add = MapstructUtils.convert(bo, EnforcementCase.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改执法案件管理
     *
     * @param bo 执法案件管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EnforcementCaseBo bo) {
        EnforcementCase update = MapstructUtils.convert(bo, EnforcementCase.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EnforcementCase entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除执法案件管理信息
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
