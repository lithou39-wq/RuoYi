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
import org.dromara.domain.bo.EmeEmeProcessBo;
import org.dromara.domain.vo.EmeEmeProcessVo;
import org.dromara.domain.EmeEmeProcess;
import org.dromara.mapper.EmeEmeProcessMapper;
import org.dromara.service.IEmeEmeProcessService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急工艺库Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeProcessServiceImpl implements IEmeEmeProcessService {

    private final EmeEmeProcessMapper baseMapper;

    /**
     * 查询应急工艺库
     *
     * @param id 主键
     * @return 应急工艺库
     */
    @Override
    public EmeEmeProcessVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急工艺库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急工艺库分页列表
     */
    @Override
    public TableDataInfo<EmeEmeProcessVo> queryPageList(EmeEmeProcessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeProcess> lqw = buildQueryWrapper(bo);
        Page<EmeEmeProcessVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急工艺库列表
     *
     * @param bo 查询条件
     * @return 应急工艺库列表
     */
    @Override
    public List<EmeEmeProcessVo> queryList(EmeEmeProcessBo bo) {
        LambdaQueryWrapper<EmeEmeProcess> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeProcess> buildQueryWrapper(EmeEmeProcessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeProcess> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeProcess::getId);
        lqw.like(StringUtils.isNotBlank(bo.getProcessName()), EmeEmeProcess::getProcessName, bo.getProcessName());
        lqw.eq(StringUtils.isNotBlank(bo.getReactionTypeCode()), EmeEmeProcess::getReactionTypeCode, bo.getReactionTypeCode());
        lqw.eq(StringUtils.isNotBlank(bo.getKeyMonitoringUnit()), EmeEmeProcess::getKeyMonitoringUnit, bo.getKeyMonitoringUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessIntroduction()), EmeEmeProcess::getProcessIntroduction, bo.getProcessIntroduction());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessHazardInformation()), EmeEmeProcess::getProcessHazardInformation, bo.getProcessHazardInformation());
        lqw.eq(StringUtils.isNotBlank(bo.getTypicalProcess()), EmeEmeProcess::getTypicalProcess, bo.getTypicalProcess());
        lqw.eq(StringUtils.isNotBlank(bo.getKeyMonitoringProcessParameters()), EmeEmeProcess::getKeyMonitoringProcessParameters, bo.getKeyMonitoringProcessParameters());
        lqw.eq(StringUtils.isNotBlank(bo.getBasicRequiermentsForSafetyControl()), EmeEmeProcess::getBasicRequiermentsForSafetyControl, bo.getBasicRequiermentsForSafetyControl());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptableControlMethod()), EmeEmeProcess::getAcceptableControlMethod, bo.getAcceptableControlMethod());
        lqw.eq(bo.getProcessStatus() != null, EmeEmeProcess::getProcessStatus, bo.getProcessStatus());
        lqw.eq(bo.getPresetDataStatus() != null, EmeEmeProcess::getPresetDataStatus, bo.getPresetDataStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeProcess::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急工艺库
     *
     * @param bo 应急工艺库
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeProcessBo bo) {
        EmeEmeProcess add = MapstructUtils.convert(bo, EmeEmeProcess.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急工艺库
     *
     * @param bo 应急工艺库
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeProcessBo bo) {
        EmeEmeProcess update = MapstructUtils.convert(bo, EmeEmeProcess.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeProcess entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急工艺库信息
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
