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
import org.dromara.domain.vo.*;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseProductionFacilityBo;
import org.dromara.domain.BaseProductionFacility;
import org.dromara.mapper.BaseProductionFacilityMapper;
import org.dromara.service.IBaseProductionFacilityService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 生产装置Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseProductionFacilityServiceImpl implements IBaseProductionFacilityService {

    private final BaseProductionFacilityMapper baseMapper;
    private final BaseDangerServiceImpl baseDangerService;
    private final BaseEquipmentRecordServiceImpl baseEquipmentRecordService;
    private final BaseSdsServiceImpl baseSdsService;
    private final BaseProcessServiceImpl baseProcessService;
    /**
     * 查询生产装置
     *
     * @param id 主键
     * @return 生产装置
     */
    @Override
    public BaseProductionFacilityVo queryById(Long id){
        BaseProductionFacilityVo baseProductionFacilityVo = baseMapper.selectVoById(id);
        if (baseProductionFacilityVo != null) {
            fillExtraFields(baseProductionFacilityVo);
        }
        return baseProductionFacilityVo;
    }

    /**
     * 分页查询生产装置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 生产装置分页列表
     */
    @Override
    public TableDataInfo<BaseProductionFacilityVo> queryPageList(BaseProductionFacilityBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseProductionFacility> lqw = buildQueryWrapper(bo);
        Page<BaseProductionFacilityVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的生产装置列表
     *
     * @param bo 查询条件
     * @return 生产装置列表
     */
    @Override
    public List<BaseProductionFacilityVo> queryList(BaseProductionFacilityBo bo) {
        LambdaQueryWrapper<BaseProductionFacility> lqw = buildQueryWrapper(bo);
        List<BaseProductionFacilityVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段信息
     * 统一管理返回数据的额外字段补充逻辑
     *
     * @param vo 生产装置VO对象
     */
    private void fillExtraFields(BaseProductionFacilityVo vo) {
        // 填充危险源信息
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
                vo.setHazardCode(baseDangerVo.getHazardCode());
            }
        }
        // 填充设备信息
        if (vo.getEquipmentId() != null) {
            BaseEquipmentRecordVo baseEquipmentRecordVo = baseEquipmentRecordService.queryById(vo.getEquipmentId());
            if (baseEquipmentRecordVo != null) {
                vo.setEquipmentName(baseEquipmentRecordVo.getName());
            }
        }
        // 填充 SDS 信息
        if (vo.getSdsId() != null) {
            BaseSdsVo baseSdsVo = baseSdsService.queryById(vo.getSdsId());
            if (baseSdsVo != null) {
                vo.setSdsName(baseSdsVo.getSdsName());
            }
        }
        // 填充工艺信息
        if (vo.getProcessId() != null) {
            BaseProcessVo baseProcessVo = baseProcessService.queryById(vo.getProcessId());
            if (baseProcessVo != null) {
                vo.setProcessName(baseProcessVo.getProcessName());
            }
        }
    }

    private LambdaQueryWrapper<BaseProductionFacility> buildQueryWrapper(BaseProductionFacilityBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseProductionFacility> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseProductionFacility::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProductionFacilityName()), BaseProductionFacility::getProductionFacilityName, bo.getProductionFacilityName());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionFacilityCode()), BaseProductionFacility::getProductionFacilityCode, bo.getProductionFacilityCode());
        lqw.eq(bo.getDangerId() != null, BaseProductionFacility::getDangerId, bo.getDangerId());
        lqw.eq(bo.getUseDate() != null, BaseProductionFacility::getUseDate, bo.getUseDate());
        lqw.eq(bo.getRunningStatus() != null, BaseProductionFacility::getRunningStatus, bo.getRunningStatus());
        lqw.eq(bo.getIsKeyImport() != null, BaseProductionFacility::getIsKeyImport, bo.getIsKeyImport());
        lqw.eq(StringUtils.isNotBlank(bo.getProductionCapacity()), BaseProductionFacility::getProductionCapacity, bo.getProductionCapacity());
        lqw.eq(StringUtils.isNotBlank(bo.getLocation()), BaseProductionFacility::getLocation, bo.getLocation());
        lqw.eq(bo.getSdsId() != null, BaseProductionFacility::getSdsId, bo.getSdsId());
        lqw.eq(bo.getProcessId() != null, BaseProductionFacility::getProcessId, bo.getProcessId());
        lqw.eq(StringUtils.isNotBlank(bo.getAutoControlMethod()), BaseProductionFacility::getAutoControlMethod, bo.getAutoControlMethod());
        lqw.eq(StringUtils.isNotBlank(bo.getMainSwitchStatusTargetCode()), BaseProductionFacility::getMainSwitchStatusTargetCode, bo.getMainSwitchStatusTargetCode());
        lqw.eq(StringUtils.isNotBlank(bo.getBypassSwitchTotalTargetCode()), BaseProductionFacility::getBypassSwitchTotalTargetCode, bo.getBypassSwitchTotalTargetCode());
        lqw.eq(StringUtils.isNotBlank(bo.getFunction()), BaseProductionFacility::getFunction, bo.getFunction());
        lqw.eq(bo.getInterlockingCount() != null, BaseProductionFacility::getInterlockingCount, bo.getInterlockingCount());
        lqw.eq(bo.getEquipmentId() != null, BaseProductionFacility::getEquipmentId, bo.getEquipmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseProductionFacility::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseProductionFacility::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增生产装置
     *
     * @param bo 生产装置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseProductionFacilityBo bo) {
        BaseProductionFacility add = MapstructUtils.convert(bo, BaseProductionFacility.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改生产装置
     *
     * @param bo 生产装置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseProductionFacilityBo bo) {
        BaseProductionFacility update = MapstructUtils.convert(bo, BaseProductionFacility.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseProductionFacility entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除生产装置信息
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
