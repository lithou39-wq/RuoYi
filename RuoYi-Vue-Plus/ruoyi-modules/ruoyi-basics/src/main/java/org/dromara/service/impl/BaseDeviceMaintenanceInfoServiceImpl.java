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
import org.dromara.domain.bo.BaseDeviceMaintenanceInfoBo;
import org.dromara.domain.vo.BaseDeviceMaintenanceInfoVo;
import org.dromara.domain.BaseDeviceMaintenanceInfo;
import org.dromara.mapper.BaseDeviceMaintenanceInfoMapper;
import org.dromara.service.IBaseDeviceMaintenanceInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 装置大检修备案信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDeviceMaintenanceInfoServiceImpl implements IBaseDeviceMaintenanceInfoService {

    private final BaseDeviceMaintenanceInfoMapper baseMapper;

    /**
     * 查询装置大检修备案信息
     *
     * @param id 主键
     * @return 装置大检修备案信息
     */
    @Override
    public BaseDeviceMaintenanceInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询装置大检修备案信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装置大检修备案信息分页列表
     */
    @Override
    public TableDataInfo<BaseDeviceMaintenanceInfoVo> queryPageList(BaseDeviceMaintenanceInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDeviceMaintenanceInfo> lqw = buildQueryWrapper(bo);
        Page<BaseDeviceMaintenanceInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的装置大检修备案信息列表
     *
     * @param bo 查询条件
     * @return 装置大检修备案信息列表
     */
    @Override
    public List<BaseDeviceMaintenanceInfoVo> queryList(BaseDeviceMaintenanceInfoBo bo) {
        LambdaQueryWrapper<BaseDeviceMaintenanceInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseDeviceMaintenanceInfo> buildQueryWrapper(BaseDeviceMaintenanceInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDeviceMaintenanceInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDeviceMaintenanceInfo::getId);
        lqw.eq(bo.getProductionFacilityId() != null, BaseDeviceMaintenanceInfo::getProductionFacilityId, bo.getProductionFacilityId());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionFacilityCode()), BaseDeviceMaintenanceInfo::getProductionFacilityCode, bo.getProductionFacilityCode());
        lqw.like(StringUtils.isNotBlank(bo.getProductionFacilityName()), BaseDeviceMaintenanceInfo::getProductionFacilityName, bo.getProductionFacilityName());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), BaseDeviceMaintenanceInfo::getHazardCode, bo.getHazardCode());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviceOwner()), BaseDeviceMaintenanceInfo::getDeviceOwner, bo.getDeviceOwner());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviceOwnerTelephone()), BaseDeviceMaintenanceInfo::getDeviceOwnerTelephone, bo.getDeviceOwnerTelephone());
        lqw.like(StringUtils.isNotBlank(bo.getMaintenanceName()), BaseDeviceMaintenanceInfo::getMaintenanceName, bo.getMaintenanceName());
        lqw.eq(StringUtils.isNotBlank(bo.getMaintenanceContent()), BaseDeviceMaintenanceInfo::getMaintenanceContent, bo.getMaintenanceContent());
        lqw.eq(bo.getMaintenanceStartTime() != null, BaseDeviceMaintenanceInfo::getMaintenanceStartTime, bo.getMaintenanceStartTime());
        lqw.eq(bo.getMaintenanceExpireTime() != null, BaseDeviceMaintenanceInfo::getMaintenanceExpireTime, bo.getMaintenanceExpireTime());
        lqw.eq(bo.getMaintenanceEndTime() != null, BaseDeviceMaintenanceInfo::getMaintenanceEndTime, bo.getMaintenanceEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getMaintenanceResponsiblePerson()), BaseDeviceMaintenanceInfo::getMaintenanceResponsiblePerson, bo.getMaintenanceResponsiblePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getContactInformation()), BaseDeviceMaintenanceInfo::getContactInformation, bo.getContactInformation());
        lqw.eq(bo.getWhetherRemove() != null, BaseDeviceMaintenanceInfo::getWhetherRemove, bo.getWhetherRemove());
        lqw.eq(bo.getOperationStatus() != null, BaseDeviceMaintenanceInfo::getOperationStatus, bo.getOperationStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getEmergencyFile()), BaseDeviceMaintenanceInfo::getEmergencyFile, bo.getEmergencyFile());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanFile()), BaseDeviceMaintenanceInfo::getPlanFile, bo.getPlanFile());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDeviceMaintenanceInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增装置大检修备案信息
     *
     * @param bo 装置大检修备案信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDeviceMaintenanceInfoBo bo) {
        BaseDeviceMaintenanceInfo add = MapstructUtils.convert(bo, BaseDeviceMaintenanceInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改装置大检修备案信息
     *
     * @param bo 装置大检修备案信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDeviceMaintenanceInfoBo bo) {
        BaseDeviceMaintenanceInfo update = MapstructUtils.convert(bo, BaseDeviceMaintenanceInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDeviceMaintenanceInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除装置大检修备案信息信息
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
