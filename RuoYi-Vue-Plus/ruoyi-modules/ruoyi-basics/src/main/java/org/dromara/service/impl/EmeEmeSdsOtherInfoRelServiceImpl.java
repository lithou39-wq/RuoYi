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
import org.dromara.domain.bo.EmeEmeSdsOtherInfoRelBo;
import org.dromara.domain.vo.EmeEmeSdsOtherInfoRelVo;
import org.dromara.domain.EmeEmeSdsOtherInfoRel;
import org.dromara.mapper.EmeEmeSdsOtherInfoRelMapper;
import org.dromara.service.IEmeEmeSdsOtherInfoRelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 危化品其他信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeSdsOtherInfoRelServiceImpl implements IEmeEmeSdsOtherInfoRelService {

    private final EmeEmeSdsOtherInfoRelMapper baseMapper;

    /**
     * 查询危化品其他信息
     *
     * @param id 主键
     * @return 危化品其他信息
     */
    @Override
    public EmeEmeSdsOtherInfoRelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询危化品其他信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 危化品其他信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeSdsOtherInfoRelVo> queryPageList(EmeEmeSdsOtherInfoRelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeSdsOtherInfoRel> lqw = buildQueryWrapper(bo);
        Page<EmeEmeSdsOtherInfoRelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的危化品其他信息列表
     *
     * @param bo 查询条件
     * @return 危化品其他信息列表
     */
    @Override
    public List<EmeEmeSdsOtherInfoRelVo> queryList(EmeEmeSdsOtherInfoRelBo bo) {
        LambdaQueryWrapper<EmeEmeSdsOtherInfoRel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeSdsOtherInfoRel> buildQueryWrapper(EmeEmeSdsOtherInfoRelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeSdsOtherInfoRel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeSdsOtherInfoRel::getId);
        lqw.eq(bo.getSdsId() != null, EmeEmeSdsOtherInfoRel::getSdsId, bo.getSdsId());
        lqw.eq(StringUtils.isNotBlank(bo.getDisposalWasteChemicals()), EmeEmeSdsOtherInfoRel::getDisposalWasteChemicals, bo.getDisposalWasteChemicals());
        lqw.eq(StringUtils.isNotBlank(bo.getDisposalContaminatedPackaging()), EmeEmeSdsOtherInfoRel::getDisposalContaminatedPackaging, bo.getDisposalContaminatedPackaging());
        lqw.eq(StringUtils.isNotBlank(bo.getAbandonmentPrecautions()), EmeEmeSdsOtherInfoRel::getAbandonmentPrecautions, bo.getAbandonmentPrecautions());
        lqw.eq(StringUtils.isNotBlank(bo.getUnDangerGoodsNumber()), EmeEmeSdsOtherInfoRel::getUnDangerGoodsNumber, bo.getUnDangerGoodsNumber());
        lqw.like(StringUtils.isNotBlank(bo.getUnShippingName()), EmeEmeSdsOtherInfoRel::getUnShippingName, bo.getUnShippingName());
        lqw.eq(StringUtils.isNotBlank(bo.getUnHazardClassification()), EmeEmeSdsOtherInfoRel::getUnHazardClassification, bo.getUnHazardClassification());
        lqw.eq(StringUtils.isNotBlank(bo.getPackingCategory()), EmeEmeSdsOtherInfoRel::getPackingCategory, bo.getPackingCategory());
        lqw.eq(StringUtils.isNotBlank(bo.getPackagingMethod()), EmeEmeSdsOtherInfoRel::getPackagingMethod, bo.getPackagingMethod());
        lqw.eq(bo.getMarinePollutantStatus() != null, EmeEmeSdsOtherInfoRel::getMarinePollutantStatus, bo.getMarinePollutantStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPrecautionsTransportation()), EmeEmeSdsOtherInfoRel::getPrecautionsTransportation, bo.getPrecautionsTransportation());
        lqw.eq(StringUtils.isNotBlank(bo.getRegulatoryInformation()), EmeEmeSdsOtherInfoRel::getRegulatoryInformation, bo.getRegulatoryInformation());
        lqw.eq(StringUtils.isNotBlank(bo.getAbbreviationNotes()), EmeEmeSdsOtherInfoRel::getAbbreviationNotes, bo.getAbbreviationNotes());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherInformation()), EmeEmeSdsOtherInfoRel::getOtherInformation, bo.getOtherInformation());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeSdsOtherInfoRel::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增危化品其他信息
     *
     * @param bo 危化品其他信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeSdsOtherInfoRelBo bo) {
        EmeEmeSdsOtherInfoRel add = MapstructUtils.convert(bo, EmeEmeSdsOtherInfoRel.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改危化品其他信息
     *
     * @param bo 危化品其他信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeSdsOtherInfoRelBo bo) {
        EmeEmeSdsOtherInfoRel update = MapstructUtils.convert(bo, EmeEmeSdsOtherInfoRel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeSdsOtherInfoRel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除危化品其他信息信息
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
