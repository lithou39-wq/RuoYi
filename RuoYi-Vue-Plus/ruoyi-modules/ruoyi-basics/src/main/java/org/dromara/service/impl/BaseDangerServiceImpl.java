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
import org.dromara.domain.bo.BaseDangerBo;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.BaseDanger;
import org.dromara.mapper.BaseDangerMapper;
import org.dromara.service.IBaseDangerService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重大危险源信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDangerServiceImpl implements IBaseDangerService {

    private final BaseDangerMapper baseMapper;

    /**
     * 查询重大危险源信息
     *
     * @param id 主键
     * @return 重大危险源信息
     */
    @Override
    public BaseDangerVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询重大危险源信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源信息分页列表
     */
    @Override
    public TableDataInfo<BaseDangerVo> queryPageList(BaseDangerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDanger> lqw = buildQueryWrapper(bo);
        Page<BaseDangerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重大危险源信息列表
     *
     * @param bo 查询条件
     * @return 重大危险源信息列表
     */
    @Override
    public List<BaseDangerVo> queryList(BaseDangerBo bo) {
        LambdaQueryWrapper<BaseDanger> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseDanger> buildQueryWrapper(BaseDangerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDanger> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDanger::getId);
        lqw.like(StringUtils.isNotBlank(bo.getHazardName()), BaseDanger::getHazardName, bo.getHazardName());
        lqw.like(StringUtils.isNotBlank(bo.getHazardShortName()), BaseDanger::getHazardShortName, bo.getHazardShortName());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), BaseDanger::getHazardCode, bo.getHazardCode());
        lqw.eq(bo.getLevelCode() != null, BaseDanger::getLevelCode, bo.getLevelCode());
        lqw.eq(bo.getRValue() != null, BaseDanger::getRValue, bo.getRValue());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), BaseDanger::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getHazardFacility() != null, BaseDanger::getHazardFacility, bo.getHazardFacility());
        lqw.eq(StringUtils.isNotBlank(bo.getLocation()), BaseDanger::getLocation, bo.getLocation());
        lqw.eq(bo.getProductionDate() != null, BaseDanger::getProductionDate, bo.getProductionDate());
        lqw.eq(bo.getValidityPeriodStart() != null, BaseDanger::getValidityPeriodStart, bo.getValidityPeriodStart());
        lqw.eq(bo.getValidityPeriodEnd() != null, BaseDanger::getValidityPeriodEnd, bo.getValidityPeriodEnd());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachmentPath()), BaseDanger::getAttachmentPath, bo.getAttachmentPath());
        lqw.eq(bo.getNearestDistance() != null, BaseDanger::getNearestDistance, bo.getNearestDistance());
        lqw.eq(bo.getExternalBoundaryPersonNum() != null, BaseDanger::getExternalBoundaryPersonNum, bo.getExternalBoundaryPersonNum());
        lqw.eq(bo.getInIndustrialPark() != null, BaseDanger::getInIndustrialPark, bo.getInIndustrialPark());
        lqw.like(StringUtils.isNotBlank(bo.getParkName()), BaseDanger::getParkName, bo.getParkName());
        lqw.eq(StringUtils.isNotBlank(bo.getProduceAbility()), BaseDanger::getProduceAbility, bo.getProduceAbility());
        lqw.eq(bo.getIsHazardCrafts() != null, BaseDanger::getIsHazardCrafts, bo.getIsHazardCrafts());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCrafts()), BaseDanger::getHazardCrafts, bo.getHazardCrafts());
        lqw.eq(bo.getToxicStatus() != null, BaseDanger::getToxicStatus, bo.getToxicStatus());
        lqw.eq(bo.getAutoStatus() != null, BaseDanger::getAutoStatus, bo.getAutoStatus());
        lqw.eq(bo.getParkStatus() != null, BaseDanger::getParkStatus, bo.getParkStatus());
        lqw.eq(bo.getPopulationStatus() != null, BaseDanger::getPopulationStatus, bo.getPopulationStatus());
        lqw.eq(bo.getRunningStatus() != null, BaseDanger::getRunningStatus, bo.getRunningStatus());
        lqw.eq(bo.getGradeMethod() != null, BaseDanger::getGradeMethod, bo.getGradeMethod());
        lqw.eq(bo.getRvalueAlpha() != null, BaseDanger::getRvalueAlpha, bo.getRvalueAlpha());
        lqw.eq(bo.getStaffNum() != null, BaseDanger::getStaffNum, bo.getStaffNum());
        lqw.eq(bo.getSisStatus() != null, BaseDanger::getSisStatus, bo.getSisStatus());
        lqw.eq(bo.getLightningCheckFlag() != null, BaseDanger::getLightningCheckFlag, bo.getLightningCheckFlag());
        lqw.eq(bo.getLightningCheckOverdue() != null, BaseDanger::getLightningCheckOverdue, bo.getLightningCheckOverdue());
        lqw.eq(bo.getLightningCheckTime() != null, BaseDanger::getLightningCheckTime, bo.getLightningCheckTime());
        lqw.eq(StringUtils.isNotBlank(bo.getAccident()), BaseDanger::getAccident, bo.getAccident());
        lqw.eq(StringUtils.isNotBlank(bo.getResponsible()), BaseDanger::getResponsible, bo.getResponsible());
        lqw.eq(StringUtils.isNotBlank(bo.getResponsibleTel()), BaseDanger::getResponsibleTel, bo.getResponsibleTel());
        lqw.eq(StringUtils.isNotBlank(bo.getResponsiblePost()), BaseDanger::getResponsiblePost, bo.getResponsiblePost());
        lqw.eq(StringUtils.isNotBlank(bo.getTechnical()), BaseDanger::getTechnical, bo.getTechnical());
        lqw.eq(StringUtils.isNotBlank(bo.getTechnicalTel()), BaseDanger::getTechnicalTel, bo.getTechnicalTel());
        lqw.eq(StringUtils.isNotBlank(bo.getTechnicalPost()), BaseDanger::getTechnicalPost, bo.getTechnicalPost());
        lqw.eq(StringUtils.isNotBlank(bo.getOperation()), BaseDanger::getOperation, bo.getOperation());
        lqw.eq(StringUtils.isNotBlank(bo.getOperationTel()), BaseDanger::getOperationTel, bo.getOperationTel());
        lqw.eq(StringUtils.isNotBlank(bo.getOperationPost()), BaseDanger::getOperationPost, bo.getOperationPost());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseDanger::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, BaseDanger::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDanger::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重大危险源信息
     *
     * @param bo 重大危险源信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDangerBo bo) {
        BaseDanger add = MapstructUtils.convert(bo, BaseDanger.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重大危险源信息
     *
     * @param bo 重大危险源信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDangerBo bo) {
        BaseDanger update = MapstructUtils.convert(bo, BaseDanger.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDanger entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重大危险源信息信息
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
