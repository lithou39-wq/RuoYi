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
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.BaseTankAreaVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseSensorBo;
import org.dromara.domain.vo.BaseSensorVo;
import org.dromara.domain.BaseSensor;
import org.dromara.mapper.BaseSensorMapper;
import org.dromara.service.IBaseSensorService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 传感器基础Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseSensorServiceImpl implements IBaseSensorService {

    private final BaseSensorMapper baseMapper;
    private final DeptService deptService;

    /**
     * 查询传感器基础
     *
     * @param id 主键
     * @return 传感器基础
     */
    @Override
    public BaseSensorVo queryById(Long id){
        BaseSensorVo baseSensorVo = baseMapper.selectVoById(id);
        fillExtraFields(baseSensorVo);
        return baseSensorVo;
    }

    /**
     * 分页查询传感器基础列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 传感器基础分页列表
     */
    @Override
    public TableDataInfo<BaseSensorVo> queryPageList(BaseSensorBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseSensor> lqw = buildQueryWrapper(bo);
        Page<BaseSensorVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的传感器基础列表
     *
     * @param bo 查询条件
     * @return 传感器基础列表
     */
    @Override
    public List<BaseSensorVo> queryList(BaseSensorBo bo) {
        LambdaQueryWrapper<BaseSensor> lqw = buildQueryWrapper(bo);
        List<BaseSensorVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseSensorVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
    }

    private LambdaQueryWrapper<BaseSensor> buildQueryWrapper(BaseSensorBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseSensor> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseSensor::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), BaseSensor::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getNum()), BaseSensor::getNum, bo.getNum());
        lqw.eq(StringUtils.isNotBlank(bo.getSysNum()), BaseSensor::getSysNum, bo.getSysNum());
        lqw.eq(bo.getPoiId() != null, BaseSensor::getPoiId, bo.getPoiId());
        lqw.eq(bo.getPoiType() != null, BaseSensor::getPoiType, bo.getPoiType());
        lqw.like(StringUtils.isNotBlank(bo.getPoiName()), BaseSensor::getPoiName, bo.getPoiName());
        lqw.eq(bo.getSensorType() != null, BaseSensor::getSensorType, bo.getSensorType());
        lqw.eq(bo.getIndicatorType() != null, BaseSensor::getIndicatorType, bo.getIndicatorType());
        lqw.eq(bo.getIndicatorUnit() != null, BaseSensor::getIndicatorUnit, bo.getIndicatorUnit());
        lqw.eq(bo.getRunningStatus() != null, BaseSensor::getRunningStatus, bo.getRunningStatus());
        lqw.eq(bo.getRangeTop() != null, BaseSensor::getRangeTop, bo.getRangeTop());
        lqw.eq(bo.getRangeBottom() != null, BaseSensor::getRangeBottom, bo.getRangeBottom());
        lqw.eq(StringUtils.isNotBlank(bo.getNorms()), BaseSensor::getNorms, bo.getNorms());
        lqw.eq(StringUtils.isNotBlank(bo.getCollectorId()), BaseSensor::getCollectorId, bo.getCollectorId());
        lqw.eq(StringUtils.isNotBlank(bo.getManufacturer()), BaseSensor::getManufacturer, bo.getManufacturer());
        lqw.eq(bo.getSignalType() != null, BaseSensor::getSignalType, bo.getSignalType());
        lqw.eq(bo.getHighHigh() != null, BaseSensor::getHighHigh, bo.getHighHigh());
        lqw.eq(bo.getHigh() != null, BaseSensor::getHigh, bo.getHigh());
        lqw.eq(bo.getLow() != null, BaseSensor::getLow, bo.getLow());
        lqw.eq(bo.getLowLow() != null, BaseSensor::getLowLow, bo.getLowLow());
        lqw.eq(bo.getDeptId() != null, BaseSensor::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseSensor::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseSensor::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增传感器基础
     *
     * @param bo 传感器基础
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseSensorBo bo) {
        BaseSensor add = MapstructUtils.convert(bo, BaseSensor.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改传感器基础
     *
     * @param bo 传感器基础
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseSensorBo bo) {
        BaseSensor update = MapstructUtils.convert(bo, BaseSensor.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseSensor entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除传感器基础信息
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
