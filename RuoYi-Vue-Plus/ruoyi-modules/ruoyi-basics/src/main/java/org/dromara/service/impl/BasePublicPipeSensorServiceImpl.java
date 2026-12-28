package org.dromara.service.impl;import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BasePublicPipeSensorBo;
import org.dromara.domain.vo.BasePublicPipeSensorVo;
import org.dromara.domain.BasePublicPipeSensor;
import org.dromara.mapper.BasePublicPipeSensorMapper;
import org.dromara.service.IBasePublicPipeSensorService;

import cn.hutool.core.collection.CollUtil;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 公共管廊检测指标Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BasePublicPipeSensorServiceImpl implements IBasePublicPipeSensorService {

    private final BasePublicPipeSensorMapper baseMapper;
    private final org.dromara.mapper.BasePublicPipeMapper pipeMapper;
    private final org.dromara.mapper.BasePublicPipelineMapper pipelineMapper;

    /**
     * 查询公共管廊检测指标
     *
     * @param id 主键
     * @return 公共管廊检测指标
     */
    @Override
    public BasePublicPipeSensorVo queryById(Long id){
        BasePublicPipeSensorVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询公共管廊检测指标列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管廊检测指标分页列表
     */
    @Override
    public TableDataInfo<BasePublicPipeSensorVo> queryPageList(BasePublicPipeSensorBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BasePublicPipeSensor> lqw = buildQueryWrapper(bo);
        Page<BasePublicPipeSensorVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公共管廊检测指标列表
     *
     * @param bo 查询条件
     * @return 公共管廊检测指标列表
     */
    @Override
    public List<BasePublicPipeSensorVo> queryList(BasePublicPipeSensorBo bo) {
        LambdaQueryWrapper<BasePublicPipeSensor> lqw = buildQueryWrapper(bo);
        List<BasePublicPipeSensorVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    private void fillExtraFields(BasePublicPipeSensorVo vo) {
        if (vo != null) {
            if (vo.getPipeId() != null) {
                org.dromara.domain.vo.BasePublicPipeVo pipeVo = pipeMapper.selectVoById(vo.getPipeId());
                if (pipeVo != null) {
                    vo.setPipeName(pipeVo.getPipeName());
                }
            }
            if (vo.getPipelineId() != null) {
                org.dromara.domain.vo.BasePublicPipelineVo pipelineVo = pipelineMapper.selectVoById(vo.getPipelineId());
                if (pipelineVo != null) {
                    vo.setPipelineName(pipelineVo.getPipelineName());
                }
            }
        }
    }

    private void fillExtraFields(List<BasePublicPipeSensorVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        
        List<Long> pipeIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipeSensorVo::getPipeId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
            
        Map<Long, String> pipeNameMap = new java.util.HashMap<>();
        if (CollUtil.isNotEmpty(pipeIds)) {
            List<org.dromara.domain.vo.BasePublicPipeVo> pipeList = pipeMapper.selectVoByIds(pipeIds);
            if (CollUtil.isNotEmpty(pipeList)) {
                pipeNameMap = pipeList.stream()
                    .collect(Collectors.toMap(org.dromara.domain.vo.BasePublicPipeVo::getId, org.dromara.domain.vo.BasePublicPipeVo::getPipeName, (key1, key2) -> key2));
            }
        }
        
        List<Long> pipelineIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(BasePublicPipeSensorVo::getPipelineId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
            
        Map<Long, String> pipelineNameMap = new java.util.HashMap<>();
        if (CollUtil.isNotEmpty(pipelineIds)) {
            List<org.dromara.domain.vo.BasePublicPipelineVo> pipelineList = pipelineMapper.selectVoByIds(pipelineIds);
            if (CollUtil.isNotEmpty(pipelineList)) {
                pipelineNameMap = pipelineList.stream()
                    .collect(Collectors.toMap(org.dromara.domain.vo.BasePublicPipelineVo::getId, org.dromara.domain.vo.BasePublicPipelineVo::getPipelineName, (key1, key2) -> key2));
            }
        }
        
        for (BasePublicPipeSensorVo vo : list) {
            if (vo != null) {
                if (vo.getPipeId() != null) {
                    vo.setPipeName(pipeNameMap.get(vo.getPipeId()));
                }
                if (vo.getPipelineId() != null) {
                    vo.setPipelineName(pipelineNameMap.get(vo.getPipelineId()));
                }
            }
        }
    }

    private LambdaQueryWrapper<BasePublicPipeSensor> buildQueryWrapper(BasePublicPipeSensorBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BasePublicPipeSensor> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BasePublicPipeSensor::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getIndicatorCode()), BasePublicPipeSensor::getIndicatorCode, bo.getIndicatorCode());
        lqw.like(StringUtils.isNotBlank(bo.getIndicatorName()), BasePublicPipeSensor::getIndicatorName, bo.getIndicatorName());
        lqw.eq(bo.getRelatedDeviceCategory() != null, BasePublicPipeSensor::getRelatedDeviceCategory, bo.getRelatedDeviceCategory());
        lqw.eq(bo.getTagNumber() != null, BasePublicPipeSensor::getTagNumber, bo.getTagNumber());
        lqw.eq(bo.getIndicatorType() != null, BasePublicPipeSensor::getIndicatorType, bo.getIndicatorType());
        lqw.eq(StringUtils.isNotBlank(bo.getUnitOfMeasurement()), BasePublicPipeSensor::getUnitOfMeasurement, bo.getUnitOfMeasurement());
        lqw.eq(StringUtils.isNotBlank(bo.getIndicatorDescription()), BasePublicPipeSensor::getIndicatorDescription, bo.getIndicatorDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getFirstLevelThresholdUpper()), BasePublicPipeSensor::getFirstLevelThresholdUpper, bo.getFirstLevelThresholdUpper());
        lqw.eq(StringUtils.isNotBlank(bo.getSecondLevelThresholdUpper()), BasePublicPipeSensor::getSecondLevelThresholdUpper, bo.getSecondLevelThresholdUpper());
        lqw.eq(StringUtils.isNotBlank(bo.getFirstLevelThresholdLower()), BasePublicPipeSensor::getFirstLevelThresholdLower, bo.getFirstLevelThresholdLower());
        lqw.eq(StringUtils.isNotBlank(bo.getSecondLevelThresholdLower()), BasePublicPipeSensor::getSecondLevelThresholdLower, bo.getSecondLevelThresholdLower());
        lqw.eq(StringUtils.isNotBlank(bo.getRangeUpperLimit()), BasePublicPipeSensor::getRangeUpperLimit, bo.getRangeUpperLimit());
        lqw.eq(StringUtils.isNotBlank(bo.getRangeLowerLimit()), BasePublicPipeSensor::getRangeLowerLimit, bo.getRangeLowerLimit());
        lqw.eq(bo.getPipeId() != null, BasePublicPipeSensor::getPipeId, bo.getPipeId());
        lqw.eq(bo.getPipelineId() != null, BasePublicPipeSensor::getPipelineId, bo.getPipelineId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BasePublicPipeSensor::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公共管廊检测指标
     *
     * @param bo 公共管廊检测指标
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BasePublicPipeSensorBo bo) {
        BasePublicPipeSensor add = MapstructUtils.convert(bo, BasePublicPipeSensor.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公共管廊检测指标
     *
     * @param bo 公共管廊检测指标
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BasePublicPipeSensorBo bo) {
        BasePublicPipeSensor update = MapstructUtils.convert(bo, BasePublicPipeSensor.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BasePublicPipeSensor entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公共管廊检测指标信息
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
