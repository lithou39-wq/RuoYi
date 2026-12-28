package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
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
import org.dromara.domain.bo.BaseEquipmentRecordBo;
import org.dromara.domain.vo.BaseEquipmentRecordVo;
import org.dromara.domain.BaseEquipmentRecord;
import org.dromara.mapper.BaseEquipmentRecordMapper;
import org.dromara.service.IBaseEquipmentRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 设备台账管理Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseEquipmentRecordServiceImpl implements IBaseEquipmentRecordService {

    private final BaseEquipmentRecordMapper baseMapper;
    private final DeptService deptService;

    /**
     * 查询设备台账管理
     *
     * @param id 主键
     * @return 设备台账管理
     */
    @Override
    public BaseEquipmentRecordVo queryById(Long id){
        BaseEquipmentRecordVo baseEquipmentRecordVo = baseMapper.selectVoById(id);
        fillExtraFields(baseEquipmentRecordVo);
        return baseEquipmentRecordVo;
    }

    /**
     * 分页查询设备台账管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备台账管理分页列表
     */
    @Override
    public TableDataInfo<BaseEquipmentRecordVo> queryPageList(BaseEquipmentRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseEquipmentRecord> lqw = buildQueryWrapper(bo);
        Page<BaseEquipmentRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的设备台账管理列表
     *
     * @param bo 查询条件
     * @return 设备台账管理列表
     */
    @Override
    public List<BaseEquipmentRecordVo> queryList(BaseEquipmentRecordBo bo) {
        LambdaQueryWrapper<BaseEquipmentRecord> lqw = buildQueryWrapper(bo);
        List<BaseEquipmentRecordVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseEquipmentRecordVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
    }

    private LambdaQueryWrapper<BaseEquipmentRecord> buildQueryWrapper(BaseEquipmentRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseEquipmentRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseEquipmentRecord::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), BaseEquipmentRecord::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getMachineNo()), BaseEquipmentRecord::getMachineNo, bo.getMachineNo());
        lqw.eq(bo.getType() != null, BaseEquipmentRecord::getType, bo.getType());
        lqw.eq(bo.getRelation() != null, BaseEquipmentRecord::getRelation, bo.getRelation());
        lqw.eq(bo.getIsSpecialEquipment() != null, BaseEquipmentRecord::getIsSpecialEquipment, bo.getIsSpecialEquipment());
        lqw.eq(bo.getSpecialCategory() != null, BaseEquipmentRecord::getSpecialCategory, bo.getSpecialCategory());
        lqw.eq(bo.getIsSafetyAccessory() != null, BaseEquipmentRecord::getIsSafetyAccessory, bo.getIsSafetyAccessory());
        lqw.eq(bo.getSafetyCategory() != null, BaseEquipmentRecord::getSafetyCategory, bo.getSafetyCategory());
        lqw.eq(bo.getLevel() != null, BaseEquipmentRecord::getLevel, bo.getLevel());
        lqw.eq(bo.getEquipmentStatus() != null, BaseEquipmentRecord::getEquipmentStatus, bo.getEquipmentStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getModel()), BaseEquipmentRecord::getModel, bo.getModel());
        lqw.eq(bo.getProduceDate() != null, BaseEquipmentRecord::getProduceDate, bo.getProduceDate());
        lqw.eq(StringUtils.isNotBlank(bo.getProduceManufacturers()), BaseEquipmentRecord::getProduceManufacturers, bo.getProduceManufacturers());
        lqw.eq(StringUtils.isNotBlank(bo.getManufacturesNum()), BaseEquipmentRecord::getManufacturesNum, bo.getManufacturesNum());
        lqw.eq(StringUtils.isNotBlank(bo.getWeight()), BaseEquipmentRecord::getWeight, bo.getWeight());
        lqw.eq(bo.getUseYear() != null, BaseEquipmentRecord::getUseYear, bo.getUseYear());
        lqw.eq(StringUtils.isNotBlank(bo.getFixedAssetsNum()), BaseEquipmentRecord::getFixedAssetsNum, bo.getFixedAssetsNum());
        lqw.eq(bo.getInstallDate() != null, BaseEquipmentRecord::getInstallDate, bo.getInstallDate());
        lqw.eq(StringUtils.isNotBlank(bo.getInstallManufactures()), BaseEquipmentRecord::getInstallManufactures, bo.getInstallManufactures());
        lqw.eq(StringUtils.isNotBlank(bo.getLocation()), BaseEquipmentRecord::getLocation, bo.getLocation());
        lqw.eq(bo.getUseDate() != null, BaseEquipmentRecord::getUseDate, bo.getUseDate());
        lqw.eq(bo.getScrap() != null, BaseEquipmentRecord::getScrap, bo.getScrap());
        lqw.eq(StringUtils.isNotBlank(bo.getTexture()), BaseEquipmentRecord::getTexture, bo.getTexture());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyPerson()), BaseEquipmentRecord::getDutyPerson, bo.getDutyPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getDutyPersonTel()), BaseEquipmentRecord::getDutyPersonTel, bo.getDutyPersonTel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseEquipmentRecord::getGeo, bo.getGeo());
        lqw.eq(bo.getDeptId() != null, BaseEquipmentRecord::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseEquipmentRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增设备台账管理
     *
     * @param bo 设备台账管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseEquipmentRecordBo bo) {
        BaseEquipmentRecord add = MapstructUtils.convert(bo, BaseEquipmentRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改设备台账管理
     *
     * @param bo 设备台账管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseEquipmentRecordBo bo) {
        BaseEquipmentRecord update = MapstructUtils.convert(bo, BaseEquipmentRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseEquipmentRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除设备台账管理信息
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
