package org.dromara.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.PrevKnowCardBo;
import org.dromara.domain.vo.PrevKnowCardVo;
import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.domain.PrevKnowCard;
import org.dromara.mapper.PrevKnowCardMapper;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.service.IPrevKnowCardService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 三卡信息-应知卡Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevKnowCardServiceImpl implements IPrevKnowCardService {

    private final PrevKnowCardMapper baseMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final DeptService deptService;

    /**
     * 查询三卡信息-应知卡
     *
     * @param id 主键
     * @return 三卡信息-应知卡
     */
    @Override
    public PrevKnowCardVo queryById(Long id){
        PrevKnowCardVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询三卡信息-应知卡列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三卡信息-应知卡分页列表
     */
    @Override
    public TableDataInfo<PrevKnowCardVo> queryPageList(PrevKnowCardBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevKnowCard> lqw = buildQueryWrapper(bo);
        Page<PrevKnowCardVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三卡信息-应知卡列表
     *
     * @param bo 查询条件
     * @return 三卡信息-应知卡列表
     */
    @Override
    public List<PrevKnowCardVo> queryList(PrevKnowCardBo bo) {
        LambdaQueryWrapper<PrevKnowCard> lqw = buildQueryWrapper(bo);
        List<PrevKnowCardVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<PrevKnowCard> buildQueryWrapper(PrevKnowCardBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevKnowCard> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevKnowCard::getId);
        lqw.eq(bo.getRiskObjectId() != null, PrevKnowCard::getRiskObjectId, bo.getRiskObjectId());
        lqw.like(StringUtils.isNotBlank(bo.getKnowName()), PrevKnowCard::getKnowName, bo.getKnowName());
        lqw.eq(StringUtils.isNotBlank(bo.getKnower()), PrevKnowCard::getKnower, bo.getKnower());
        lqw.eq(StringUtils.isNotBlank(bo.getPosition()), PrevKnowCard::getPosition, bo.getPosition());
        lqw.eq(bo.getKnowDate() != null, PrevKnowCard::getKnowDate, bo.getKnowDate());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardous()), PrevKnowCard::getHazardous, bo.getHazardous());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentRisk()), PrevKnowCard::getAccidentRisk, bo.getAccidentRisk());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), PrevKnowCard::getFile, bo.getFile());
        lqw.eq(bo.getRiskLevel() != null, PrevKnowCard::getRiskLevel, bo.getRiskLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskMeasure()), PrevKnowCard::getRiskMeasure, bo.getRiskMeasure());
        lqw.eq(StringUtils.isNotBlank(bo.getEmergencyMeasures()), PrevKnowCard::getEmergencyMeasures, bo.getEmergencyMeasures());
        lqw.eq(bo.getSafetyWarningSign() != null, PrevKnowCard::getSafetyWarningSign, bo.getSafetyWarningSign());
        lqw.eq(bo.getDeptId() != null, PrevKnowCard::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevKnowCard::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三卡信息-应知卡
     *
     * @param bo 三卡信息-应知卡
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevKnowCardBo bo) {
        PrevKnowCard add = MapstructUtils.convert(bo, PrevKnowCard.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三卡信息-应知卡
     *
     * @param bo 三卡信息-应知卡
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevKnowCardBo bo) {
        PrevKnowCard update = MapstructUtils.convert(bo, PrevKnowCard.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevKnowCard entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（风险分析对象名称、部门名称）
     */
    private void fillExtraFieldsBatch(List<PrevKnowCardVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        // 填充 riskObjectName
        Set<Long> riskObjectIds = new HashSet<>();
        for (PrevKnowCardVo vo : voList) {
            if (vo.getRiskObjectId() != null) {
                riskObjectIds.add(vo.getRiskObjectId());
            }
        }
        Map<Long, PrevRiskObjectVo> riskObjectMap = new HashMap<>();
        if (!riskObjectIds.isEmpty()) {
            List<PrevRiskObjectVo> riskObjects = prevRiskObjectMapper.selectVoByIds(riskObjectIds);
            riskObjectMap = riskObjects.stream().collect(Collectors.toMap(PrevRiskObjectVo::getId, Function.identity(), (v1, v2) -> v1));
        }
        // 填充 deptName
        Set<Long> deptIds = new HashSet<>();
        for (PrevKnowCardVo vo : voList) {
            if (vo.getDeptId() != null) {
                deptIds.add(vo.getDeptId());
            }
        }
        Map<Long, String> deptNameMap = deptIds.isEmpty() ? Collections.emptyMap() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        for (PrevKnowCardVo vo : voList) {
            if (vo.getRiskObjectId() != null) {
                PrevRiskObjectVo riskObjectVo = riskObjectMap.get(vo.getRiskObjectId());
                if (riskObjectVo != null) {
                    vo.setRiskObjectName(riskObjectVo.getRiskObjectName());
                }
            }
            if (vo.getDeptId() != null) {
                vo.setDeptName(deptNameMap.get(vo.getDeptId()));
            }
        }
    }

    /**
     * 校验并批量删除三卡信息-应知卡信息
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
