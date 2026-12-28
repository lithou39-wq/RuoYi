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
import org.dromara.domain.bo.PrevEmergencyCardBo;
import org.dromara.domain.vo.PrevEmergencyCardVo;
import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.domain.PrevEmergencyCard;
import org.dromara.mapper.PrevEmergencyCardMapper;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.service.IPrevEmergencyCardService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 三卡信息-应急卡Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevEmergencyCardServiceImpl implements IPrevEmergencyCardService {

    private final PrevEmergencyCardMapper baseMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final DeptService deptService;

    /**
     * 查询三卡信息-应急卡
     *
     * @param id 主键
     * @return 三卡信息-应急卡
     */
    @Override
    public PrevEmergencyCardVo queryById(Long id){
        PrevEmergencyCardVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询三卡信息-应急卡列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三卡信息-应急卡分页列表
     */
    @Override
    public TableDataInfo<PrevEmergencyCardVo> queryPageList(PrevEmergencyCardBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevEmergencyCard> lqw = buildQueryWrapper(bo);
        Page<PrevEmergencyCardVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三卡信息-应急卡列表
     *
     * @param bo 查询条件
     * @return 三卡信息-应急卡列表
     */
    @Override
    public List<PrevEmergencyCardVo> queryList(PrevEmergencyCardBo bo) {
        LambdaQueryWrapper<PrevEmergencyCard> lqw = buildQueryWrapper(bo);
        List<PrevEmergencyCardVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<PrevEmergencyCard> buildQueryWrapper(PrevEmergencyCardBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevEmergencyCard> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevEmergencyCard::getId);
        lqw.eq(bo.getRiskObjectId() != null, PrevEmergencyCard::getRiskObjectId, bo.getRiskObjectId());
        lqw.like(StringUtils.isNotBlank(bo.getEmergencyName()), PrevEmergencyCard::getEmergencyName, bo.getEmergencyName());
        lqw.eq(StringUtils.isNotBlank(bo.getEmergencyCode()), PrevEmergencyCard::getEmergencyCode, bo.getEmergencyCode());
        lqw.eq(StringUtils.isNotBlank(bo.getEmergencyer()), PrevEmergencyCard::getEmergencyer, bo.getEmergencyer());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), PrevEmergencyCard::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getPosition()), PrevEmergencyCard::getPosition, bo.getPosition());
        lqw.eq(bo.getEmergencyDate() != null, PrevEmergencyCard::getEmergencyDate, bo.getEmergencyDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentRisk()), PrevEmergencyCard::getAccidentRisk, bo.getAccidentRisk());
        lqw.eq(StringUtils.isNotBlank(bo.getPlace()), PrevEmergencyCard::getPlace, bo.getPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), PrevEmergencyCard::getFile, bo.getFile());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessDesc()), PrevEmergencyCard::getProcessDesc, bo.getProcessDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentFeature()), PrevEmergencyCard::getAccidentFeature, bo.getAccidentFeature());
        lqw.eq(StringUtils.isNotBlank(bo.getHazardDesc()), PrevEmergencyCard::getHazardDesc, bo.getHazardDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getStepInstructions()), PrevEmergencyCard::getStepInstructions, bo.getStepInstructions());
        lqw.eq(StringUtils.isNotBlank(bo.getDisposalMeasures()), PrevEmergencyCard::getDisposalMeasures, bo.getDisposalMeasures());
        lqw.eq(StringUtils.isNotBlank(bo.getPrecautions()), PrevEmergencyCard::getPrecautions, bo.getPrecautions());
        lqw.eq(StringUtils.isNotBlank(bo.getInEmergencyPhone()), PrevEmergencyCard::getInEmergencyPhone, bo.getInEmergencyPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getOutEmergencyPhone()), PrevEmergencyCard::getOutEmergencyPhone, bo.getOutEmergencyPhone());
        lqw.eq(bo.getDeptId() != null, PrevEmergencyCard::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevEmergencyCard::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三卡信息-应急卡
     *
     * @param bo 三卡信息-应急卡
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevEmergencyCardBo bo) {
        PrevEmergencyCard add = MapstructUtils.convert(bo, PrevEmergencyCard.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三卡信息-应急卡
     *
     * @param bo 三卡信息-应急卡
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevEmergencyCardBo bo) {
        PrevEmergencyCard update = MapstructUtils.convert(bo, PrevEmergencyCard.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevEmergencyCard entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（风险分析对象名称、部门名称）
     */
    private void fillExtraFieldsBatch(List<PrevEmergencyCardVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        // 填充 riskObjectName
        Set<Long> riskObjectIds = new HashSet<>();
        for (PrevEmergencyCardVo vo : voList) {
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
        for (PrevEmergencyCardVo vo : voList) {
            if (vo.getDeptId() != null) {
                deptIds.add(vo.getDeptId());
            }
        }
        Map<Long, String> deptNameMap = deptIds.isEmpty() ? Collections.emptyMap() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        for (PrevEmergencyCardVo vo : voList) {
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
     * 校验并批量删除三卡信息-应急卡信息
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
