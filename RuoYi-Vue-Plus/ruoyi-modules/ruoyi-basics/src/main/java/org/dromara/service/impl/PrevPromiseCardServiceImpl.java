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
import org.dromara.domain.bo.PrevPromiseCardBo;
import org.dromara.domain.vo.PrevPromiseCardVo;
import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.domain.PrevPromiseCard;
import org.dromara.mapper.PrevPromiseCardMapper;
import org.dromara.mapper.PrevRiskObjectMapper;
import org.dromara.service.IPrevPromiseCardService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 三卡信息-承诺卡Service业务层处理
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevPromiseCardServiceImpl implements IPrevPromiseCardService {

    private final PrevPromiseCardMapper baseMapper;
    private final PrevRiskObjectMapper prevRiskObjectMapper;
    private final DeptService deptService;

    /**
     * 查询三卡信息-承诺卡
     *
     * @param id 主键
     * @return 三卡信息-承诺卡
     */
    @Override
    public PrevPromiseCardVo queryById(Long id){
        PrevPromiseCardVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFieldsBatch(Collections.singletonList(vo));
        }
        return vo;
    }

    /**
     * 分页查询三卡信息-承诺卡列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三卡信息-承诺卡分页列表
     */
    @Override
    public TableDataInfo<PrevPromiseCardVo> queryPageList(PrevPromiseCardBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevPromiseCard> lqw = buildQueryWrapper(bo);
        Page<PrevPromiseCardVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFieldsBatch(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的三卡信息-承诺卡列表
     *
     * @param bo 查询条件
     * @return 三卡信息-承诺卡列表
     */
    @Override
    public List<PrevPromiseCardVo> queryList(PrevPromiseCardBo bo) {
        LambdaQueryWrapper<PrevPromiseCard> lqw = buildQueryWrapper(bo);
        List<PrevPromiseCardVo> list = baseMapper.selectVoList(lqw);
        fillExtraFieldsBatch(list);
        return list;
    }

    private LambdaQueryWrapper<PrevPromiseCard> buildQueryWrapper(PrevPromiseCardBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevPromiseCard> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevPromiseCard::getId);
        lqw.eq(bo.getRiskObjectId() != null, PrevPromiseCard::getRiskObjectId, bo.getRiskObjectId());
        lqw.like(StringUtils.isNotBlank(bo.getPromiseName()), PrevPromiseCard::getPromiseName, bo.getPromiseName());
        lqw.eq(StringUtils.isNotBlank(bo.getPromiser()), PrevPromiseCard::getPromiser, bo.getPromiser());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), PrevPromiseCard::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getPosition()), PrevPromiseCard::getPosition, bo.getPosition());
        lqw.eq(bo.getPromiseDate() != null, PrevPromiseCard::getPromiseDate, bo.getPromiseDate());
        lqw.eq(StringUtils.isNotBlank(bo.getCommitments()), PrevPromiseCard::getCommitments, bo.getCommitments());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), PrevPromiseCard::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getFile()), PrevPromiseCard::getFile, bo.getFile());
        lqw.eq(bo.getDeptId() != null, PrevPromiseCard::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevPromiseCard::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增三卡信息-承诺卡
     *
     * @param bo 三卡信息-承诺卡
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevPromiseCardBo bo) {
        PrevPromiseCard add = MapstructUtils.convert(bo, PrevPromiseCard.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改三卡信息-承诺卡
     *
     * @param bo 三卡信息-承诺卡
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevPromiseCardBo bo) {
        PrevPromiseCard update = MapstructUtils.convert(bo, PrevPromiseCard.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevPromiseCard entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量填充额外字段（风险分析对象名称、部门名称）
     */
    private void fillExtraFieldsBatch(List<PrevPromiseCardVo> voList) {
        if (voList == null || voList.isEmpty()) {
            return;
        }
        // 填充 riskObjectName
        Set<Long> riskObjectIds = new HashSet<>();
        for (PrevPromiseCardVo vo : voList) {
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
        for (PrevPromiseCardVo vo : voList) {
            if (vo.getDeptId() != null) {
                deptIds.add(vo.getDeptId());
            }
        }
        Map<Long, String> deptNameMap = deptIds.isEmpty() ? Collections.emptyMap() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        for (PrevPromiseCardVo vo : voList) {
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
     * 校验并批量删除三卡信息-承诺卡信息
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
