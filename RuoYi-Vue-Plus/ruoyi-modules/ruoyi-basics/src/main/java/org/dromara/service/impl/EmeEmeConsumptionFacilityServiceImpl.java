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
import org.dromara.domain.bo.EmeEmeConsumptionFacilityBo;
import org.dromara.domain.vo.EmeEmeConsumptionFacilityVo;
import org.dromara.domain.EmeEmeConsumptionFacility;
import org.dromara.mapper.EmeEmeConsumptionFacilityMapper;
import org.dromara.service.IEmeEmeConsumptionFacilityService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急消防设施Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeConsumptionFacilityServiceImpl implements IEmeEmeConsumptionFacilityService {

    private final EmeEmeConsumptionFacilityMapper baseMapper;

    /**
     * 查询应急消防设施
     *
     * @param id 主键
     * @return 应急消防设施
     */
    @Override
    public EmeEmeConsumptionFacilityVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急消防设施列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急消防设施分页列表
     */
    @Override
    public TableDataInfo<EmeEmeConsumptionFacilityVo> queryPageList(EmeEmeConsumptionFacilityBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeConsumptionFacility> lqw = buildQueryWrapper(bo);
        Page<EmeEmeConsumptionFacilityVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急消防设施列表
     *
     * @param bo 查询条件
     * @return 应急消防设施列表
     */
    @Override
    public List<EmeEmeConsumptionFacilityVo> queryList(EmeEmeConsumptionFacilityBo bo) {
        LambdaQueryWrapper<EmeEmeConsumptionFacility> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeConsumptionFacility> buildQueryWrapper(EmeEmeConsumptionFacilityBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeConsumptionFacility> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeConsumptionFacility::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getFacilityCode()), EmeEmeConsumptionFacility::getFacilityCode, bo.getFacilityCode());
        lqw.like(StringUtils.isNotBlank(bo.getFacilityName()), EmeEmeConsumptionFacility::getFacilityName, bo.getFacilityName());
        lqw.eq(bo.getFacilityType() != null, EmeEmeConsumptionFacility::getFacilityType, bo.getFacilityType());
        lqw.eq(bo.getNumber() != null, EmeEmeConsumptionFacility::getNumber, bo.getNumber());
        lqw.eq(bo.getUnit() != null, EmeEmeConsumptionFacility::getUnit, bo.getUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeConsumptionFacility::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeConsumptionFacility::getLeaderTel, bo.getLeaderTel());
        lqw.eq(bo.getManufacturingDate() != null, EmeEmeConsumptionFacility::getManufacturingDate, bo.getManufacturingDate());
        lqw.eq(bo.getValidityDate() != null, EmeEmeConsumptionFacility::getValidityDate, bo.getValidityDate());
        lqw.eq(StringUtils.isNotBlank(bo.getManufacturer()), EmeEmeConsumptionFacility::getManufacturer, bo.getManufacturer());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeConsumptionFacility::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeConsumptionFacility::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeConsumptionFacility::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急消防设施
     *
     * @param bo 应急消防设施
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeConsumptionFacilityBo bo) {
        EmeEmeConsumptionFacility add = MapstructUtils.convert(bo, EmeEmeConsumptionFacility.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急消防设施
     *
     * @param bo 应急消防设施
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeConsumptionFacilityBo bo) {
        EmeEmeConsumptionFacility update = MapstructUtils.convert(bo, EmeEmeConsumptionFacility.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeConsumptionFacility entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急消防设施信息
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
