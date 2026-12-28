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
import org.dromara.domain.bo.BaseDeviceStartStopInfoBo;
import org.dromara.domain.vo.BaseDeviceStartStopInfoVo;
import org.dromara.domain.BaseDeviceStartStopInfo;
import org.dromara.mapper.BaseDeviceStartStopInfoMapper;
import org.dromara.service.IBaseDeviceStartStopInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 装置开停车管理Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDeviceStartStopInfoServiceImpl implements IBaseDeviceStartStopInfoService {

    private final BaseDeviceStartStopInfoMapper baseMapper;

    /**
     * 查询装置开停车管理
     *
     * @param id 主键
     * @return 装置开停车管理
     */
    @Override
    public BaseDeviceStartStopInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询装置开停车管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装置开停车管理分页列表
     */
    @Override
    public TableDataInfo<BaseDeviceStartStopInfoVo> queryPageList(BaseDeviceStartStopInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseDeviceStartStopInfo> lqw = buildQueryWrapper(bo);
        Page<BaseDeviceStartStopInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的装置开停车管理列表
     *
     * @param bo 查询条件
     * @return 装置开停车管理列表
     */
    @Override
    public List<BaseDeviceStartStopInfoVo> queryList(BaseDeviceStartStopInfoBo bo) {
        LambdaQueryWrapper<BaseDeviceStartStopInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseDeviceStartStopInfo> buildQueryWrapper(BaseDeviceStartStopInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseDeviceStartStopInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseDeviceStartStopInfo::getId);
        lqw.eq(bo.getProductionFacilityId() != null, BaseDeviceStartStopInfo::getProductionFacilityId, bo.getProductionFacilityId());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionFacilityCode()), BaseDeviceStartStopInfo::getProductionFacilityCode, bo.getProductionFacilityCode());
        lqw.like(StringUtils.isNotBlank(bo.getProductionFacilityName()), BaseDeviceStartStopInfo::getProductionFacilityName, bo.getProductionFacilityName());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), BaseDeviceStartStopInfo::getHazardCode, bo.getHazardCode());
        lqw.eq(bo.getStartStopType() != null, BaseDeviceStartStopInfo::getStartStopType, bo.getStartStopType());
        lqw.eq(bo.getOperationStatus() != null, BaseDeviceStartStopInfo::getOperationStatus, bo.getOperationStatus());
        lqw.eq(bo.getStartTime() != null, BaseDeviceStartStopInfo::getStartTime, bo.getStartTime());
        lqw.eq(bo.getExpireTime() != null, BaseDeviceStartStopInfo::getExpireTime, bo.getExpireTime());
        lqw.eq(bo.getEndTime() != null, BaseDeviceStartStopInfo::getEndTime, bo.getEndTime());
        lqw.eq(bo.getWhetherRemove() != null, BaseDeviceStartStopInfo::getWhetherRemove, bo.getWhetherRemove());
        lqw.eq(StringUtils.isNotBlank(bo.getResponsiblePerson()), BaseDeviceStartStopInfo::getResponsiblePerson, bo.getResponsiblePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getContactInformation()), BaseDeviceStartStopInfo::getContactInformation, bo.getContactInformation());
        lqw.eq(StringUtils.isNotBlank(bo.getEmergencyFile()), BaseDeviceStartStopInfo::getEmergencyFile, bo.getEmergencyFile());
        lqw.like(StringUtils.isNotBlank(bo.getRecordName()), BaseDeviceStartStopInfo::getRecordName, bo.getRecordName());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseDeviceStartStopInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增装置开停车管理
     *
     * @param bo 装置开停车管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseDeviceStartStopInfoBo bo) {
        BaseDeviceStartStopInfo add = MapstructUtils.convert(bo, BaseDeviceStartStopInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改装置开停车管理
     *
     * @param bo 装置开停车管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseDeviceStartStopInfoBo bo) {
        BaseDeviceStartStopInfo update = MapstructUtils.convert(bo, BaseDeviceStartStopInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseDeviceStartStopInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除装置开停车管理信息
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
