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
import org.dromara.domain.bo.EnforcementTroubleBo;
import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.vo.EnforcementTroubleVo;
import org.dromara.domain.EnforcementTrouble;
import org.dromara.mapper.EnforcementTroubleMapper;
import org.dromara.service.IEnforcementPlanService;
import org.dromara.service.IEnforcementTroubleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 执法检查隐患Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EnforcementTroubleServiceImpl implements IEnforcementTroubleService {

    private final EnforcementTroubleMapper baseMapper;
    @Lazy
    private final IEnforcementPlanService enforcementPlanService;

    /**
     * 查询执法检查隐患
     *
     * @param id 主键
     * @return 执法检查隐患
     */
    @Override
    public EnforcementTroubleVo queryById(Long id){
        EnforcementTroubleVo vo = baseMapper.selectVoById(id);
        fillEnforcementCode(vo);
        return vo;
    }

    /**
     * 分页查询执法检查隐患列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查隐患分页列表
     */
    @Override
    public TableDataInfo<EnforcementTroubleVo> queryPageList(EnforcementTroubleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EnforcementTrouble> lqw = buildQueryWrapper(bo);
        Page<EnforcementTroubleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillEnforcementCode(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的执法检查隐患列表
     *
     * @param bo 查询条件
     * @return 执法检查隐患列表
     */
    @Override
    public List<EnforcementTroubleVo> queryList(EnforcementTroubleBo bo) {
        LambdaQueryWrapper<EnforcementTrouble> lqw = buildQueryWrapper(bo);
        List<EnforcementTroubleVo> list = baseMapper.selectVoList(lqw);
        fillEnforcementCode(list);
        return list;
    }

    private void fillEnforcementCode(EnforcementTroubleVo vo) {
        if (vo != null && vo.getEnforcementId() != null) {
            EnforcementPlanVo plan = enforcementPlanService.queryById(vo.getEnforcementId());
            if (plan != null) {
                vo.setEnforcementCode(plan.getEnforcementCode());
            }
        }
    }

    private void fillEnforcementCode(List<EnforcementTroubleVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (EnforcementTroubleVo vo : list) {
            fillEnforcementCode(vo);
        }
    }

    private LambdaQueryWrapper<EnforcementTrouble> buildQueryWrapper(EnforcementTroubleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EnforcementTrouble> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EnforcementTrouble::getId);
        lqw.eq(bo.getEnforcementId() != null, EnforcementTrouble::getEnforcementId, bo.getEnforcementId());
        lqw.eq(bo.getTroubleLevel() != null, EnforcementTrouble::getTroubleLevel, bo.getTroubleLevel());
        lqw.eq(bo.getTroubleStatus() != null, EnforcementTrouble::getTroubleStatus, bo.getTroubleStatus());
        lqw.eq(bo.getTroubleType() != null, EnforcementTrouble::getTroubleType, bo.getTroubleType());
        lqw.eq(StringUtils.isNotBlank(bo.getTroubleContent()), EnforcementTrouble::getTroubleContent, bo.getTroubleContent());
        lqw.eq(bo.getCheckDate() != null, EnforcementTrouble::getCheckDate, bo.getCheckDate());
        lqw.eq(bo.getDealTime() != null, EnforcementTrouble::getDealTime, bo.getDealTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDealContent()), EnforcementTrouble::getDealContent, bo.getDealContent());
        lqw.eq(bo.getPay() != null, EnforcementTrouble::getPay, bo.getPay());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EnforcementTrouble::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增执法检查隐患
     *
     * @param bo 执法检查隐患
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EnforcementTroubleBo bo) {
        EnforcementTrouble add = MapstructUtils.convert(bo, EnforcementTrouble.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改执法检查隐患
     *
     * @param bo 执法检查隐患
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EnforcementTroubleBo bo) {
        EnforcementTrouble update = MapstructUtils.convert(bo, EnforcementTrouble.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EnforcementTrouble entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除执法检查隐患信息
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
