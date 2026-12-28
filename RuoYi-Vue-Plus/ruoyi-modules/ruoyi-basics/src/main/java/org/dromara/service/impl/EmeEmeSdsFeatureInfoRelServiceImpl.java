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
import org.dromara.domain.bo.EmeEmeSdsFeatureInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsFeatureInfoRelVo;
import org.dromara.domain.EmeEmeSdsFeatureInfoRel;
import org.dromara.mapper.EmeEmeSdsFeatureInfoRelMapper;
import org.dromara.service.IEmeEmeSdsFeatureInfoRelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 危化品特性信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeSdsFeatureInfoRelServiceImpl implements IEmeEmeSdsFeatureInfoRelService {

    private final EmeEmeSdsFeatureInfoRelMapper baseMapper;

    /**
     * 查询危化品特性信息
     *
     * @param id 主键
     * @return 危化品特性信息
     */
    @Override
    public EmeEmeSdsFeatureInfoRelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询危化品特性信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 危化品特性信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeSdsFeatureInfoRelVo> queryPageList(EmeEmeSdsFeatureInfoRelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeSdsFeatureInfoRel> lqw = buildQueryWrapper(bo);
        Page<EmeEmeSdsFeatureInfoRelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的危化品特性信息列表
     *
     * @param bo 查询条件
     * @return 危化品特性信息列表
     */
    @Override
    public List<EmeEmeSdsFeatureInfoRelVo> queryList(EmeEmeSdsFeatureInfoRelBo bo) {
        LambdaQueryWrapper<EmeEmeSdsFeatureInfoRel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeSdsFeatureInfoRel> buildQueryWrapper(EmeEmeSdsFeatureInfoRelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeSdsFeatureInfoRel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeSdsFeatureInfoRel::getId);
        lqw.eq(bo.getSdsId() != null, EmeEmeSdsFeatureInfoRel::getSdsId, bo.getSdsId());
        lqw.eq(StringUtils.isNotBlank(bo.getAppearanceCharacter()), EmeEmeSdsFeatureInfoRel::getAppearanceCharacter, bo.getAppearanceCharacter());
        lqw.eq(StringUtils.isNotBlank(bo.getSmell()), EmeEmeSdsFeatureInfoRel::getSmell, bo.getSmell());
        lqw.eq(StringUtils.isNotBlank(bo.getPh()), EmeEmeSdsFeatureInfoRel::getPh, bo.getPh());
        lqw.eq(StringUtils.isNotBlank(bo.getMeltingPoint()), EmeEmeSdsFeatureInfoRel::getMeltingPoint, bo.getMeltingPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getBoilingPoint()), EmeEmeSdsFeatureInfoRel::getBoilingPoint, bo.getBoilingPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getSublimationPoint()), EmeEmeSdsFeatureInfoRel::getSublimationPoint, bo.getSublimationPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getCriticalTemperature()), EmeEmeSdsFeatureInfoRel::getCriticalTemperature, bo.getCriticalTemperature());
        lqw.eq(StringUtils.isNotBlank(bo.getCriticalPressure()), EmeEmeSdsFeatureInfoRel::getCriticalPressure, bo.getCriticalPressure());
        lqw.eq(StringUtils.isNotBlank(bo.getSaturatedVaporPressure()), EmeEmeSdsFeatureInfoRel::getSaturatedVaporPressure, bo.getSaturatedVaporPressure());
        lqw.eq(StringUtils.isNotBlank(bo.getRelativeVaporDensity()), EmeEmeSdsFeatureInfoRel::getRelativeVaporDensity, bo.getRelativeVaporDensity());
        lqw.eq(StringUtils.isNotBlank(bo.getRelativeDensity()), EmeEmeSdsFeatureInfoRel::getRelativeDensity, bo.getRelativeDensity());
        lqw.eq(StringUtils.isNotBlank(bo.getOctanolWaterPartitionCoefficient()), EmeEmeSdsFeatureInfoRel::getOctanolWaterPartitionCoefficient, bo.getOctanolWaterPartitionCoefficient());
        lqw.eq(StringUtils.isNotBlank(bo.getDecompositionTemperature()), EmeEmeSdsFeatureInfoRel::getDecompositionTemperature, bo.getDecompositionTemperature());
        lqw.eq(StringUtils.isNotBlank(bo.getAutoignitionTemperature()), EmeEmeSdsFeatureInfoRel::getAutoignitionTemperature, bo.getAutoignitionTemperature());
        lqw.eq(StringUtils.isNotBlank(bo.getHeatCombustion()), EmeEmeSdsFeatureInfoRel::getHeatCombustion, bo.getHeatCombustion());
        lqw.eq(StringUtils.isNotBlank(bo.getCalorificValue()), EmeEmeSdsFeatureInfoRel::getCalorificValue, bo.getCalorificValue());
        lqw.eq(StringUtils.isNotBlank(bo.getHeatVaporization()), EmeEmeSdsFeatureInfoRel::getHeatVaporization, bo.getHeatVaporization());
        lqw.eq(StringUtils.isNotBlank(bo.getFlashPoint()), EmeEmeSdsFeatureInfoRel::getFlashPoint, bo.getFlashPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getUpperExplosionLimit()), EmeEmeSdsFeatureInfoRel::getUpperExplosionLimit, bo.getUpperExplosionLimit());
        lqw.eq(StringUtils.isNotBlank(bo.getLowerExplosiveLimit()), EmeEmeSdsFeatureInfoRel::getLowerExplosiveLimit, bo.getLowerExplosiveLimit());
        lqw.eq(StringUtils.isNotBlank(bo.getMinIgnitionEnergyMie()), EmeEmeSdsFeatureInfoRel::getMinIgnitionEnergyMie, bo.getMinIgnitionEnergyMie());
        lqw.eq(StringUtils.isNotBlank(bo.getMinExplosiveConcentrationMec()), EmeEmeSdsFeatureInfoRel::getMinExplosiveConcentrationMec, bo.getMinExplosiveConcentrationMec());
        lqw.eq(StringUtils.isNotBlank(bo.getViscosity()), EmeEmeSdsFeatureInfoRel::getViscosity, bo.getViscosity());
        lqw.eq(StringUtils.isNotBlank(bo.getAdiabaticIndex()), EmeEmeSdsFeatureInfoRel::getAdiabaticIndex, bo.getAdiabaticIndex());
        lqw.eq(bo.getRadioactivity() != null, EmeEmeSdsFeatureInfoRel::getRadioactivity, bo.getRadioactivity());
        lqw.eq(StringUtils.isNotBlank(bo.getSofteningPoint()), EmeEmeSdsFeatureInfoRel::getSofteningPoint, bo.getSofteningPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getSolubility()), EmeEmeSdsFeatureInfoRel::getSolubility, bo.getSolubility());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecificHeatCapacityConstantPressure()), EmeEmeSdsFeatureInfoRel::getSpecificHeatCapacityConstantPressure, bo.getSpecificHeatCapacityConstantPressure());
        lqw.eq(StringUtils.isNotBlank(bo.getStability()), EmeEmeSdsFeatureInfoRel::getStability, bo.getStability());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardousReactions()), EmeEmeSdsFeatureInfoRel::getHazardousReactions, bo.getHazardousReactions());
        lqw.eq(StringUtils.isNotBlank(bo.getConditionsAvoidContact()), EmeEmeSdsFeatureInfoRel::getConditionsAvoidContact, bo.getConditionsAvoidContact());
        lqw.eq(StringUtils.isNotBlank(bo.getForbiddenCompound()), EmeEmeSdsFeatureInfoRel::getForbiddenCompound, bo.getForbiddenCompound());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardousDecompositionProducts()), EmeEmeSdsFeatureInfoRel::getHazardousDecompositionProducts, bo.getHazardousDecompositionProducts());
        lqw.eq(StringUtils.isNotBlank(bo.getAcuteToxicity()), EmeEmeSdsFeatureInfoRel::getAcuteToxicity, bo.getAcuteToxicity());
        lqw.eq(StringUtils.isNotBlank(bo.getSkinIrritationCorrosion()), EmeEmeSdsFeatureInfoRel::getSkinIrritationCorrosion, bo.getSkinIrritationCorrosion());
        lqw.eq(StringUtils.isNotBlank(bo.getEyeIrritationCorrosion()), EmeEmeSdsFeatureInfoRel::getEyeIrritationCorrosion, bo.getEyeIrritationCorrosion());
        lqw.eq(StringUtils.isNotBlank(bo.getRespiratorySkinAllergy()), EmeEmeSdsFeatureInfoRel::getRespiratorySkinAllergy, bo.getRespiratorySkinAllergy());
        lqw.eq(StringUtils.isNotBlank(bo.getGermCellMutagenicity()), EmeEmeSdsFeatureInfoRel::getGermCellMutagenicity, bo.getGermCellMutagenicity());
        lqw.eq(StringUtils.isNotBlank(bo.getCarcinogenicity()), EmeEmeSdsFeatureInfoRel::getCarcinogenicity, bo.getCarcinogenicity());
        lqw.eq(StringUtils.isNotBlank(bo.getReproductiveToxicity()), EmeEmeSdsFeatureInfoRel::getReproductiveToxicity, bo.getReproductiveToxicity());
        lqw.eq(StringUtils.isNotBlank(bo.getOneContact()), EmeEmeSdsFeatureInfoRel::getOneContact, bo.getOneContact());
        lqw.eq(StringUtils.isNotBlank(bo.getRepeatedContact()), EmeEmeSdsFeatureInfoRel::getRepeatedContact, bo.getRepeatedContact());
        lqw.eq(StringUtils.isNotBlank(bo.getInhalationHazard()), EmeEmeSdsFeatureInfoRel::getInhalationHazard, bo.getInhalationHazard());
        lqw.eq(StringUtils.isNotBlank(bo.getToxicEndPointConcentration1()), EmeEmeSdsFeatureInfoRel::getToxicEndPointConcentration1, bo.getToxicEndPointConcentration1());
        lqw.eq(StringUtils.isNotBlank(bo.getToxicEndPointConcentration2()), EmeEmeSdsFeatureInfoRel::getToxicEndPointConcentration2, bo.getToxicEndPointConcentration2());
        lqw.eq(StringUtils.isNotBlank(bo.getEcotoxicity()), EmeEmeSdsFeatureInfoRel::getEcotoxicity, bo.getEcotoxicity());
        lqw.eq(StringUtils.isNotBlank(bo.getBiodegradability()), EmeEmeSdsFeatureInfoRel::getBiodegradability, bo.getBiodegradability());
        lqw.eq(StringUtils.isNotBlank(bo.getNonBiodegradable()), EmeEmeSdsFeatureInfoRel::getNonBiodegradable, bo.getNonBiodegradable());
        lqw.eq(StringUtils.isNotBlank(bo.getPotentialBioaccumulation()), EmeEmeSdsFeatureInfoRel::getPotentialBioaccumulation, bo.getPotentialBioaccumulation());
        lqw.eq(StringUtils.isNotBlank(bo.getMobilitySoil()), EmeEmeSdsFeatureInfoRel::getMobilitySoil, bo.getMobilitySoil());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeSdsFeatureInfoRel::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增危化品特性信息
     *
     * @param bo 危化品特性信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeSdsFeatureInfoRelBo bo) {
        EmeEmeSdsFeatureInfoRel add = MapstructUtils.convert(bo, EmeEmeSdsFeatureInfoRel.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改危化品特性信息
     *
     * @param bo 危化品特性信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeSdsFeatureInfoRelBo bo) {
        EmeEmeSdsFeatureInfoRel update = MapstructUtils.convert(bo, EmeEmeSdsFeatureInfoRel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeSdsFeatureInfoRel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除危化品特性信息信息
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
