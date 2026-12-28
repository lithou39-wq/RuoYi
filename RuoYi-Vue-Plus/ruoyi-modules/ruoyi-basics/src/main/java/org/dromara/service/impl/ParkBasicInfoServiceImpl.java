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
import org.dromara.domain.bo.ParkBasicInfoBo;
import org.dromara.domain.vo.ParkBasicInfoVo;
import org.dromara.domain.ParkBasicInfo;
import org.dromara.mapper.ParkBasicInfoMapper;
import org.dromara.service.IParkBasicInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 园区基础信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ParkBasicInfoServiceImpl implements IParkBasicInfoService {

    private final ParkBasicInfoMapper baseMapper;

    /**
     * 查询园区基础信息
     *
     * @return 园区基础信息
     */
    @Override
    public ParkBasicInfoVo queryById(){
        List<ParkBasicInfoVo> parkBasicInfoVos = queryList(new ParkBasicInfoBo());
        if(parkBasicInfoVos.size() > 0){
            return parkBasicInfoVos.get(0);
        }
        return new ParkBasicInfoVo();
    }

    /**
     * 分页查询园区基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 园区基础信息分页列表
     */
    @Override
    public TableDataInfo<ParkBasicInfoVo> queryPageList(ParkBasicInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ParkBasicInfo> lqw = buildQueryWrapper(bo);
        Page<ParkBasicInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的园区基础信息列表
     *
     * @param bo 查询条件
     * @return 园区基础信息列表
     */
    @Override
    public List<ParkBasicInfoVo> queryList(ParkBasicInfoBo bo) {
        LambdaQueryWrapper<ParkBasicInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ParkBasicInfo> buildQueryWrapper(ParkBasicInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ParkBasicInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(ParkBasicInfo::getId);
        lqw.like(StringUtils.isNotBlank(bo.getBasicDataTitleName()), ParkBasicInfo::getBasicDataTitleName, bo.getBasicDataTitleName());
        lqw.eq(StringUtils.isNotBlank(bo.getParkOverviewContent()), ParkBasicInfo::getParkOverviewContent, bo.getParkOverviewContent());
        lqw.eq(StringUtils.isNotBlank(bo.getBasicDataAttachment()), ParkBasicInfo::getBasicDataAttachment, bo.getBasicDataAttachment());
        lqw.like(StringUtils.isNotBlank(bo.getParkPlanningTitleName()), ParkBasicInfo::getParkPlanningTitleName, bo.getParkPlanningTitleName());
        lqw.eq(StringUtils.isNotBlank(bo.getParkPlanningContent()), ParkBasicInfo::getParkPlanningContent, bo.getParkPlanningContent());
        lqw.eq(StringUtils.isNotBlank(bo.getParkPlanningAttachment()), ParkBasicInfo::getParkPlanningAttachment, bo.getParkPlanningAttachment());
        lqw.like(StringUtils.isNotBlank(bo.getParkName()), ParkBasicInfo::getParkName, bo.getParkName());
        lqw.eq(StringUtils.isNotBlank(bo.getLocation()), ParkBasicInfo::getLocation, bo.getLocation());
        lqw.eq(bo.getRecognitionAnnouncementTime() != null, ParkBasicInfo::getRecognitionAnnouncementTime, bo.getRecognitionAnnouncementTime());
        lqw.eq(bo.getSafetyAssessmentRiskLevel() != null, ParkBasicInfo::getSafetyAssessmentRiskLevel, bo.getSafetyAssessmentRiskLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getClusterSafetyManagementAgency()), ParkBasicInfo::getClusterSafetyManagementAgency, bo.getClusterSafetyManagementAgency());
        lqw.eq(StringUtils.isNotBlank(bo.getParkContactPerson()), ParkBasicInfo::getParkContactPerson, bo.getParkContactPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getPhoneNumber()), ParkBasicInfo::getPhoneNumber, bo.getPhoneNumber());
        lqw.eq(bo.getContactMobileNumber() != null, ParkBasicInfo::getContactMobileNumber, bo.getContactMobileNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), ParkBasicInfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getAttachment()), ParkBasicInfo::getAttachment, bo.getAttachment());
        lqw.eq(bo.getOutputValueScale() != null, ParkBasicInfo::getOutputValueScale, bo.getOutputValueScale());
        lqw.eq(bo.getChemicalEnterpriseCount() != null, ParkBasicInfo::getChemicalEnterpriseCount, bo.getChemicalEnterpriseCount());
        lqw.eq(bo.getChemicalProjectCount() != null, ParkBasicInfo::getChemicalProjectCount, bo.getChemicalProjectCount());
        lqw.eq(bo.getMajorHazardCount() != null, ParkBasicInfo::getMajorHazardCount, bo.getMajorHazardCount());
        lqw.eq(bo.getAvgOutputGrowth() != null, ParkBasicInfo::getAvgOutputGrowth, bo.getAvgOutputGrowth());
        lqw.eq(bo.getHasMasterPlan() != null, ParkBasicInfo::getHasMasterPlan, bo.getHasMasterPlan());
        lqw.eq(bo.getHasIndustryPlan() != null, ParkBasicInfo::getHasIndustryPlan, bo.getHasIndustryPlan());
        lqw.eq(bo.getSafetyEntryCriteria() != null, ParkBasicInfo::getSafetyEntryCriteria, bo.getSafetyEntryCriteria());
        lqw.eq(bo.getFourBoundaries() != null, ParkBasicInfo::getFourBoundaries, bo.getFourBoundaries());
        lqw.eq(bo.getManagementAgency() != null, ParkBasicInfo::getManagementAgency, bo.getManagementAgency());
        lqw.eq(bo.getSafetySupervisorsCount() != null, ParkBasicInfo::getSafetySupervisorsCount, bo.getSafetySupervisorsCount());
        lqw.eq(bo.getDigitalSafetyPlatform() != null, ParkBasicInfo::getDigitalSafetyPlatform, bo.getDigitalSafetyPlatform());
        lqw.eq(bo.getDedicatedLine() != null, ParkBasicInfo::getDedicatedLine, bo.getDedicatedLine());
        lqw.eq(bo.getDedicatedServerRoom() != null, ParkBasicInfo::getDedicatedServerRoom, bo.getDedicatedServerRoom());
        lqw.eq(bo.getClosedManagement() != null, ParkBasicInfo::getClosedManagement, bo.getClosedManagement());
        lqw.eq(bo.getManagementSystem() != null, ParkBasicInfo::getManagementSystem, bo.getManagementSystem());
        lqw.eq(bo.getFullProcessSupervision() != null, ParkBasicInfo::getFullProcessSupervision, bo.getFullProcessSupervision());
        lqw.eq(StringUtils.isNotBlank(bo.getDigitalSmartConstruction()), ParkBasicInfo::getDigitalSmartConstruction, bo.getDigitalSmartConstruction());
        lqw.eq(bo.getPlannedInvestment() != null, ParkBasicInfo::getPlannedInvestment, bo.getPlannedInvestment());
        lqw.eq(StringUtils.isNotBlank(bo.getFundingSource()), ParkBasicInfo::getFundingSource, bo.getFundingSource());
        lqw.eq(StringUtils.isNotBlank(bo.getConstructionPlan()), ParkBasicInfo::getConstructionPlan, bo.getConstructionPlan());
        lqw.eq(StringUtils.isNotBlank(bo.getParkOpinion()), ParkBasicInfo::getParkOpinion, bo.getParkOpinion());
        lqw.eq(StringUtils.isNotBlank(bo.getCityDepartmentOpinion()), ParkBasicInfo::getCityDepartmentOpinion, bo.getCityDepartmentOpinion());
        lqw.eq(StringUtils.isNotBlank(bo.getProvincialDepartmentOpinion()), ParkBasicInfo::getProvincialDepartmentOpinion, bo.getProvincialDepartmentOpinion());
        lqw.eq(bo.getDeptId() != null, ParkBasicInfo::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ParkBasicInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增园区基础信息
     *
     * @param bo 园区基础信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ParkBasicInfoBo bo) {
        ParkBasicInfo add = MapstructUtils.convert(bo, ParkBasicInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改园区基础信息
     *
     * @param bo 园区基础信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ParkBasicInfoBo bo) {
        ParkBasicInfo update = MapstructUtils.convert(bo, ParkBasicInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ParkBasicInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除园区基础信息信息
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
