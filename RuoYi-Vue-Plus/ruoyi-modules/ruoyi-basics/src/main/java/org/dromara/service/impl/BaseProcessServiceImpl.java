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
import org.dromara.domain.bo.BaseProcessBo;
import org.dromara.domain.vo.BaseProcessVo;
import org.dromara.domain.BaseProcess;
import org.dromara.mapper.BaseProcessMapper;
import org.dromara.service.IBaseProcessService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重点监管工艺信息Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseProcessServiceImpl implements IBaseProcessService {

    private final BaseProcessMapper baseMapper;

    /**
     * 查询重点监管工艺信息
     *
     * @param id 主键
     * @return 重点监管工艺信息
     */
    @Override
    public BaseProcessVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询重点监管工艺信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重点监管工艺信息分页列表
     */
    @Override
    public TableDataInfo<BaseProcessVo> queryPageList(BaseProcessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseProcess> lqw = buildQueryWrapper(bo);
        Page<BaseProcessVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重点监管工艺信息列表
     *
     * @param bo 查询条件
     * @return 重点监管工艺信息列表
     */
    @Override
    public List<BaseProcessVo> queryList(BaseProcessBo bo) {
        LambdaQueryWrapper<BaseProcess> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BaseProcess> buildQueryWrapper(BaseProcessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseProcess> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseProcess::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProcessName()), BaseProcess::getProcessName, bo.getProcessName());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessCode()), BaseProcess::getProcessCode, bo.getProcessCode());
        lqw.eq(bo.getIsKeyCrafts() != null, BaseProcess::getIsKeyCrafts, bo.getIsKeyCrafts());
        lqw.eq(bo.getIsKeyCountryNeed() != null, BaseProcess::getIsKeyCountryNeed, bo.getIsKeyCountryNeed());
        lqw.eq(bo.getProcessType() != null, BaseProcess::getProcessType, bo.getProcessType());
        lqw.eq(bo.getUseDate() != null, BaseProcess::getUseDate, bo.getUseDate());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessParameters()), BaseProcess::getProcessParameters, bo.getProcessParameters());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessHazardPoint()), BaseProcess::getProcessHazardPoint, bo.getProcessHazardPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getControlMeasure()), BaseProcess::getControlMeasure, bo.getControlMeasure());
        lqw.eq(StringUtils.isNotBlank(bo.getFinalProduct()), BaseProcess::getFinalProduct, bo.getFinalProduct());
        lqw.eq(bo.getFinalMaterialForm() != null, BaseProcess::getFinalMaterialForm, bo.getFinalMaterialForm());
        lqw.eq(StringUtils.isNotBlank(bo.getIntermediateProduct()), BaseProcess::getIntermediateProduct, bo.getIntermediateProduct());
        lqw.eq(bo.getIntermediateMaterialForm() != null, BaseProcess::getIntermediateMaterialForm, bo.getIntermediateMaterialForm());
        lqw.eq(StringUtils.isNotBlank(bo.getDesignUnits()), BaseProcess::getDesignUnits, bo.getDesignUnits());
        lqw.eq(bo.getContinuity() != null, BaseProcess::getContinuity, bo.getContinuity());
        lqw.eq(bo.getControlMode() != null, BaseProcess::getControlMode, bo.getControlMode());
        lqw.eq(StringUtils.isNotBlank(bo.getAssessment()), BaseProcess::getAssessment, bo.getAssessment());
        lqw.eq(StringUtils.isNotBlank(bo.getChemistryInfo()), BaseProcess::getChemistryInfo, bo.getChemistryInfo());
        lqw.eq(StringUtils.isNotBlank(bo.getSystemOverview()), BaseProcess::getSystemOverview, bo.getSystemOverview());
        lqw.eq(bo.getHolderNumber() != null, BaseProcess::getHolderNumber, bo.getHolderNumber());
        lqw.eq(bo.getReactionType() != null, BaseProcess::getReactionType, bo.getReactionType());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationLevel()), BaseProcess::getQualificationLevel, bo.getQualificationLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getMonitoringUnit()), BaseProcess::getMonitoringUnit, bo.getMonitoringUnit());
        lqw.eq(bo.getOperatorsNumber() != null, BaseProcess::getOperatorsNumber, bo.getOperatorsNumber());
        lqw.eq(bo.getTemperature() != null, BaseProcess::getTemperature, bo.getTemperature());
        lqw.eq(bo.getPressure() != null, BaseProcess::getPressure, bo.getPressure());
        lqw.eq(bo.getMaxStorageCapacity() != null, BaseProcess::getMaxStorageCapacity, bo.getMaxStorageCapacity());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseProcess::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重点监管工艺信息
     *
     * @param bo 重点监管工艺信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseProcessBo bo) {
        BaseProcess add = MapstructUtils.convert(bo, BaseProcess.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重点监管工艺信息
     *
     * @param bo 重点监管工艺信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseProcessBo bo) {
        BaseProcess update = MapstructUtils.convert(bo, BaseProcess.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseProcess entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重点监管工艺信息信息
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
