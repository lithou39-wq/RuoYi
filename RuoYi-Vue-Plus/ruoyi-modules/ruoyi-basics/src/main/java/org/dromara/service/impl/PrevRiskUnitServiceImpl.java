package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.PrevRiskObject;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.domain.bo.PrevRiskUnitBo;
import org.dromara.domain.vo.PrevRiskUnitVo;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.mapper.PrevRiskUnitMapper;
import org.dromara.service.IPrevRiskUnitService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 风险分析单元Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskUnitServiceImpl implements IPrevRiskUnitService {

    private final PrevRiskUnitMapper baseMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final DeptService deptService;

    /**
     * 查询风险分析单元
     *
     * @param id 主键
     * @return 风险分析单元
     */
    @Override
    public PrevRiskUnitVo queryById(Long id){
        PrevRiskUnitVo prevRiskUnitVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskUnitVo);
        return prevRiskUnitVo;
    }

    /**
     * 分页查询风险分析单元列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险分析单元分页列表
     */
    @Override
    public TableDataInfo<PrevRiskUnitVo> queryPageList(PrevRiskUnitBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskUnit> lqw = buildQueryWrapper(bo);
        Page<PrevRiskUnitVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险分析单元列表
     *
     * @param bo 查询条件
     * @return 风险分析单元列表
     */
    @Override
    public List<PrevRiskUnitVo> queryList(PrevRiskUnitBo bo) {
        LambdaQueryWrapper<PrevRiskUnit> lqw = buildQueryWrapper(bo);
        List<PrevRiskUnitVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskUnitVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> riskObjectIds = new HashSet<>();
        for (PrevRiskUnitVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getRiskObjectId() != null) riskObjectIds.add(vo.getRiskObjectId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, String> riskObjectMap = riskObjectIds.isEmpty() ? Map.of() :
            prevRiskObjectMapper.selectList(Wrappers.lambdaQuery(PrevRiskObject.class).in(PrevRiskObject::getId, riskObjectIds))
                .stream().collect(Collectors.toMap(PrevRiskObject::getId, PrevRiskObject::getRiskObjectName, (k1, k2) -> k1));

        for (PrevRiskUnitVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            vo.setRiskObjectName(riskObjectMap.get(vo.getRiskObjectId()));
        }
    }

    @Override
    public void fillExtraFields(PrevRiskUnitVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskUnit> buildQueryWrapper(PrevRiskUnitBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskUnit> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskUnit::getId);
        lqw.eq(bo.getRiskObjectId() != null, PrevRiskUnit::getRiskObjectId, bo.getRiskObjectId());
        lqw.like(StringUtils.isNotBlank(bo.getRiskUnitName()), PrevRiskUnit::getRiskUnitName, bo.getRiskUnitName());
        lqw.eq(bo.getPointType() != null, PrevRiskUnit::getPointType, bo.getPointType());
        lqw.eq(bo.getJudgmentMethod() != null, PrevRiskUnit::getJudgmentMethod, bo.getJudgmentMethod());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), PrevRiskUnit::getDeviceName, bo.getDeviceName());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviceCode()), PrevRiskUnit::getDeviceCode, bo.getDeviceCode());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecialWorkType()), PrevRiskUnit::getSpecialWorkType, bo.getSpecialWorkType());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecialWorkContent()), PrevRiskUnit::getSpecialWorkContent, bo.getSpecialWorkContent());
        lqw.eq(bo.getReviewDate() != null, PrevRiskUnit::getReviewDate, bo.getReviewDate());
        lqw.eq(bo.getDeptId() != null, PrevRiskUnit::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskUnit::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增风险分析单元
     *
     * @param bo 风险分析单元
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskUnitBo bo) {
        PrevRiskUnit add = MapstructUtils.convert(bo, PrevRiskUnit.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改风险分析单元
     *
     * @param bo 风险分析单元
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskUnitBo bo) {
        PrevRiskUnit update = MapstructUtils.convert(bo, PrevRiskUnit.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskUnit entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险分析单元信息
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
