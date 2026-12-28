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
import org.dromara.domain.bo.EmeEmePlanInfoBo;
import org.dromara.domain.vo.EmeEmePlanInfoVo;
import org.dromara.domain.EmeEmePlanInfo;
import org.dromara.mapper.EmeEmePlanInfoMapper;
import org.dromara.service.IEmeEmePlanInfoService;

import cn.hutool.core.collection.CollUtil;
import org.dromara.common.core.service.DeptService;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 应急预案管理Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmePlanInfoServiceImpl implements IEmeEmePlanInfoService {

    private final EmeEmePlanInfoMapper baseMapper;
    private final DeptService deptService;

    /**
     * 查询应急预案管理
     *
     * @param id 主键
     * @return 应急预案管理
     */
    @Override
    public EmeEmePlanInfoVo queryById(Long id){
        EmeEmePlanInfoVo vo = baseMapper.selectVoById(id);
        fillDeptName(vo);
        return vo;
    }

    /**
     * 分页查询应急预案管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急预案管理分页列表
     */
    @Override
    public TableDataInfo<EmeEmePlanInfoVo> queryPageList(EmeEmePlanInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmePlanInfo> lqw = buildQueryWrapper(bo);
        Page<EmeEmePlanInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillDeptName(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急预案管理列表
     *
     * @param bo 查询条件
     * @return 应急预案管理列表
     */
    @Override
    public List<EmeEmePlanInfoVo> queryList(EmeEmePlanInfoBo bo) {
        LambdaQueryWrapper<EmeEmePlanInfo> lqw = buildQueryWrapper(bo);
        List<EmeEmePlanInfoVo> list = baseMapper.selectVoList(lqw);
        fillDeptName(list);
        return list;
    }

    private void fillDeptName(EmeEmePlanInfoVo vo) {
        if (vo != null && vo.getDeptId() != null) {
            String deptName = deptService.selectDeptNameByIds(String.valueOf(vo.getDeptId()));
            vo.setDeptName(deptName);
        }
    }

    private void fillDeptName(List<EmeEmePlanInfoVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<Long> deptIds = list.stream()
            .filter(java.util.Objects::nonNull)
            .map(EmeEmePlanInfoVo::getDeptId)
            .filter(java.util.Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());
        if (CollUtil.isEmpty(deptIds)) {
            return;
        }
        Map<Long, String> deptNameMap = deptService.selectDeptNamesByIds(deptIds);
        for (EmeEmePlanInfoVo vo : list) {
            if (vo != null && vo.getDeptId() != null) {
                vo.setDeptName(deptNameMap.get(vo.getDeptId()));
            }
        }
    }

    private LambdaQueryWrapper<EmeEmePlanInfo> buildQueryWrapper(EmeEmePlanInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmePlanInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmePlanInfo::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getPlanCode()), EmeEmePlanInfo::getPlanCode, bo.getPlanCode());
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), EmeEmePlanInfo::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmePlanInfo::getAreaCode, bo.getAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPreparationOrg()), EmeEmePlanInfo::getPreparationOrg, bo.getPreparationOrg());
        lqw.eq(bo.getPlanType() != null, EmeEmePlanInfo::getPlanType, bo.getPlanType());
        lqw.eq(bo.getPlanLevel() != null, EmeEmePlanInfo::getPlanLevel, bo.getPlanLevel());
        lqw.eq(bo.getResponseLevel() != null, EmeEmePlanInfo::getResponseLevel, bo.getResponseLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentType()), EmeEmePlanInfo::getAccidentType, bo.getAccidentType());
        lqw.eq(bo.getRiskHasToldYesOrNo() != null, EmeEmePlanInfo::getRiskHasToldYesOrNo, bo.getRiskHasToldYesOrNo());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskHasToldMaterial()), EmeEmePlanInfo::getRiskHasToldMaterial, bo.getRiskHasToldMaterial());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanReviewerSign()), EmeEmePlanInfo::getPlanReviewerSign, bo.getPlanReviewerSign());
        lqw.eq(bo.getPlanReviewDate() != null, EmeEmePlanInfo::getPlanReviewDate, bo.getPlanReviewDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanReviewComments()), EmeEmePlanInfo::getPlanReviewComments, bo.getPlanReviewComments());
        lqw.eq(bo.getPublishedFirstTimeDate() != null, EmeEmePlanInfo::getPublishedFirstTimeDate, bo.getPublishedFirstTimeDate());
        lqw.eq(bo.getRecordFirstTimeDate() != null, EmeEmePlanInfo::getRecordFirstTimeDate, bo.getRecordFirstTimeDate());
        lqw.eq(StringUtils.isNotBlank(bo.getRecordDepart()), EmeEmePlanInfo::getRecordDepart, bo.getRecordDepart());
        lqw.eq(bo.getRecordDepartNature() != null, EmeEmePlanInfo::getRecordDepartNature, bo.getRecordDepartNature());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanToRecordMaterial()), EmeEmePlanInfo::getPlanToRecordMaterial, bo.getPlanToRecordMaterial());
        lqw.eq(bo.getPublishedRecentlyDate() != null, EmeEmePlanInfo::getPublishedRecentlyDate, bo.getPublishedRecentlyDate());
        lqw.eq(bo.getReviewedRecentlyDate() != null, EmeEmePlanInfo::getReviewedRecentlyDate, bo.getReviewedRecentlyDate());
        lqw.eq(bo.getRecordedRecentlyDate() != null, EmeEmePlanInfo::getRecordedRecentlyDate, bo.getRecordedRecentlyDate());
        lqw.eq(bo.getReviewedRecentlyCycle() != null, EmeEmePlanInfo::getReviewedRecentlyCycle, bo.getReviewedRecentlyCycle());
        lqw.eq(bo.getPlanReviewedState() != null, EmeEmePlanInfo::getPlanReviewedState, bo.getPlanReviewedState());
        lqw.eq(bo.getPlanReviewedComments() != null, EmeEmePlanInfo::getPlanReviewedComments, bo.getPlanReviewedComments());
        lqw.eq(bo.getDeptId() != null, EmeEmePlanInfo::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmePlanInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急预案管理
     *
     * @param bo 应急预案管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmePlanInfoBo bo) {
        EmeEmePlanInfo add = MapstructUtils.convert(bo, EmeEmePlanInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急预案管理
     *
     * @param bo 应急预案管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmePlanInfoBo bo) {
        EmeEmePlanInfo update = MapstructUtils.convert(bo, EmeEmePlanInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmePlanInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急预案管理信息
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
