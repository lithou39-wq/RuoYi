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
import org.dromara.domain.bo.EmeEmeSdsBaseInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsBaseInfoRelVo;
import org.dromara.domain.EmeEmeSdsBaseInfoRel;
import org.dromara.mapper.EmeEmeSdsBaseInfoRelMapper;
import org.dromara.service.IEmeEmeSdsBaseInfoRelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 危化品基础信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeSdsBaseInfoRelServiceImpl implements IEmeEmeSdsBaseInfoRelService {

    private final EmeEmeSdsBaseInfoRelMapper baseMapper;

    /**
     * 查询危化品基础信息
     *
     * @param id 主键
     * @return 危化品基础信息
     */
    @Override
    public EmeEmeSdsBaseInfoRelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询危化品基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 危化品基础信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeSdsBaseInfoRelVo> queryPageList(EmeEmeSdsBaseInfoRelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeSdsBaseInfoRel> lqw = buildQueryWrapper(bo);
        Page<EmeEmeSdsBaseInfoRelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的危化品基础信息列表
     *
     * @param bo 查询条件
     * @return 危化品基础信息列表
     */
    @Override
    public List<EmeEmeSdsBaseInfoRelVo> queryList(EmeEmeSdsBaseInfoRelBo bo) {
        LambdaQueryWrapper<EmeEmeSdsBaseInfoRel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeSdsBaseInfoRel> buildQueryWrapper(EmeEmeSdsBaseInfoRelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeSdsBaseInfoRel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeSdsBaseInfoRel::getId);
        lqw.eq(bo.getSdsId() != null, EmeEmeSdsBaseInfoRel::getSdsId, bo.getSdsId());
        lqw.like(StringUtils.isNotBlank(bo.getEnglishName()), EmeEmeSdsBaseInfoRel::getEnglishName, bo.getEnglishName());
        lqw.eq(StringUtils.isNotBlank(bo.getMolecularFormula()), EmeEmeSdsBaseInfoRel::getMolecularFormula, bo.getMolecularFormula());
        lqw.eq(StringUtils.isNotBlank(bo.getRelativeMolecularMass()), EmeEmeSdsBaseInfoRel::getRelativeMolecularMass, bo.getRelativeMolecularMass());
        lqw.eq(StringUtils.isNotBlank(bo.getRecommendedRestricted()), EmeEmeSdsBaseInfoRel::getRecommendedRestricted, bo.getRecommendedRestricted());
        lqw.eq(bo.getSupervisionStatus() != null, EmeEmeSdsBaseInfoRel::getSupervisionStatus, bo.getSupervisionStatus());
        lqw.eq(bo.getControlStatus() != null, EmeEmeSdsBaseInfoRel::getControlStatus, bo.getControlStatus());
        lqw.eq(bo.getPoisonStatus() != null, EmeEmeSdsBaseInfoRel::getPoisonStatus, bo.getPoisonStatus());
        lqw.eq(bo.getToxicStatus() != null, EmeEmeSdsBaseInfoRel::getToxicStatus, bo.getToxicStatus());
        lqw.eq(bo.getBlastingStatus() != null, EmeEmeSdsBaseInfoRel::getBlastingStatus, bo.getBlastingStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerDesc()), EmeEmeSdsBaseInfoRel::getDangerDesc, bo.getDangerDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getGhsDangerType()), EmeEmeSdsBaseInfoRel::getGhsDangerType, bo.getGhsDangerType());
        lqw.eq(StringUtils.isNotBlank(bo.getReplenishDangerType()), EmeEmeSdsBaseInfoRel::getReplenishDangerType, bo.getReplenishDangerType());
        lqw.eq(StringUtils.isNotBlank(bo.getPhysicalChemicalDanger()), EmeEmeSdsBaseInfoRel::getPhysicalChemicalDanger, bo.getPhysicalChemicalDanger());
        lqw.eq(StringUtils.isNotBlank(bo.getHealthDanger()), EmeEmeSdsBaseInfoRel::getHealthDanger, bo.getHealthDanger());
        lqw.eq(StringUtils.isNotBlank(bo.getEnvironmentalHazards()), EmeEmeSdsBaseInfoRel::getEnvironmentalHazards, bo.getEnvironmentalHazards());
        lqw.eq(bo.getMixtureStatus() != null, EmeEmeSdsBaseInfoRel::getMixtureStatus, bo.getMixtureStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getConstituentSubstance()), EmeEmeSdsBaseInfoRel::getConstituentSubstance, bo.getConstituentSubstance());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeSdsBaseInfoRel::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增危化品基础信息
     *
     * @param bo 危化品基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeSdsBaseInfoRelBo bo) {
        EmeEmeSdsBaseInfoRel add = MapstructUtils.convert(bo, EmeEmeSdsBaseInfoRel.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改危化品基础信息
     *
     * @param bo 危化品基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeSdsBaseInfoRelBo bo) {
        EmeEmeSdsBaseInfoRel update = MapstructUtils.convert(bo, EmeEmeSdsBaseInfoRel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeSdsBaseInfoRel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除危化品基础信息信息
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
