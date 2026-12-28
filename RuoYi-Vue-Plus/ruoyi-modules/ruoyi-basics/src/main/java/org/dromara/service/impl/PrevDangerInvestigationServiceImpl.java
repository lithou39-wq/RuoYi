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
import org.dromara.domain.BaseDanger;
import org.dromara.domain.PrevDangerInvestigation;
import org.dromara.domain.bo.PrevDangerInvestigationBo;
import org.dromara.domain.vo.PrevDangerInvestigationVo;
import org.dromara.domain.vo.PrevRiskTaskRecordVo;
import org.dromara.mapper.BaseDangerMapper;
import org.dromara.mapper.PrevDangerInvestigationMapper;
import org.dromara.mapper.PrevRiskTaskRecordMapper;
import org.dromara.service.IPrevDangerInvestigationService;
import org.dromara.service.IPrevRiskTaskRecordService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 隐患信息数据Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevDangerInvestigationServiceImpl implements IPrevDangerInvestigationService {

    private final PrevDangerInvestigationMapper baseMapper;
    private final BaseDangerMapper baseDangerMapper;
    private final PrevRiskTaskRecordMapper prevRiskTaskRecordMapper;
    private final IPrevRiskTaskRecordService prevRiskTaskRecordService;
    private final DeptService deptService;

    /**
     * 查询隐患信息数据
     *
     * @param id 主键
     * @return 隐患信息数据
     */
    @Override
    public PrevDangerInvestigationVo queryById(Long id){
        PrevDangerInvestigationVo prevDangerInvestigationVo = baseMapper.selectVoById(id);
        fillExtraFields(prevDangerInvestigationVo);
        return prevDangerInvestigationVo;
    }

    /**
     * 分页查询隐患信息数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 隐患信息数据分页列表
     */
    @Override
    public TableDataInfo<PrevDangerInvestigationVo> queryPageList(PrevDangerInvestigationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevDangerInvestigation> lqw = buildQueryWrapper(bo);
        Page<PrevDangerInvestigationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的隐患信息数据列表
     *
     * @param bo 查询条件
     * @return 隐患信息数据列表
     */
    @Override
    public List<PrevDangerInvestigationVo> queryList(PrevDangerInvestigationBo bo) {
        LambdaQueryWrapper<PrevDangerInvestigation> lqw = buildQueryWrapper(bo);
        List<PrevDangerInvestigationVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevDangerInvestigationVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> dangerIds = new HashSet<>();
        Set<Long> recordIds = new HashSet<>();

        for (PrevDangerInvestigationVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getDangerId() != null) dangerIds.add(vo.getDangerId());
            if (vo.getCheckRecordId() != null) recordIds.add(vo.getCheckRecordId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, String> hazardMap = dangerIds.isEmpty() ? Map.of() :
            baseDangerMapper.selectList(Wrappers.lambdaQuery(BaseDanger.class).in(BaseDanger::getId, dangerIds))
                .stream().collect(Collectors.toMap(BaseDanger::getId, BaseDanger::getHazardName, (k1, k2) -> k1));
        
        Map<Long, PrevRiskTaskRecordVo> recordVoMap = new HashMap<>();
        if (!recordIds.isEmpty()) {
            List<PrevRiskTaskRecordVo> recordVos = prevRiskTaskRecordMapper.selectVoByIds(recordIds);
            // 调用其批量填充方法以获取多级关联字段（排查内容、措施等）
            prevRiskTaskRecordService.fillExtraFields(recordVos);
            recordVoMap = recordVos.stream().collect(Collectors.toMap(PrevRiskTaskRecordVo::getId, v -> v, (k1, k2) -> k1));
        }

        for (PrevDangerInvestigationVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            vo.setHazardName(hazardMap.get(vo.getDangerId()));

            PrevRiskTaskRecordVo recordVo = recordVoMap.get(vo.getCheckRecordId());
            if (recordVo != null) {
                vo.setTroubleshootContent(recordVo.getTroubleshootContent());
                vo.setRiskMeasureDesc(recordVo.getRiskMeasureDesc());
                vo.setCheckTime(recordVo.getCheckTime());
                vo.setCheckPersonName(recordVo.getCheckPersonName());
            }

            if (vo.getDangerManageDeadline() != null && vo.getDangerState() != null) {
                if (vo.getDangerManageDeadline().before(new Date()) && vo.getDangerState() != 9L) {
                    vo.setIsOverdue(true);
                } else {
                    vo.setIsOverdue(false);
                }
            } else {
                vo.setIsOverdue(false);
            }
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevDangerInvestigationVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevDangerInvestigation> buildQueryWrapper(PrevDangerInvestigationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevDangerInvestigation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevDangerInvestigation::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getHazardCode()), PrevDangerInvestigation::getHazardCode, bo.getHazardCode());
        lqw.eq(bo.getDangerId() != null, PrevDangerInvestigation::getDangerId, bo.getDangerId());
        lqw.eq(bo.getRiskMeasureId() != null, PrevDangerInvestigation::getRiskMeasureId, bo.getRiskMeasureId());
        lqw.eq(bo.getCheckRecordId() != null, PrevDangerInvestigation::getCheckRecordId, bo.getCheckRecordId());
        lqw.like(StringUtils.isNotBlank(bo.getDangerName()), PrevDangerInvestigation::getDangerName, bo.getDangerName());
        lqw.eq(bo.getDangerLevel() != null, PrevDangerInvestigation::getDangerLevel, bo.getDangerLevel());
        lqw.eq(bo.getDangerSrc() != null, PrevDangerInvestigation::getDangerSrc, bo.getDangerSrc());
        lqw.eq(bo.getDangerManageType() != null, PrevDangerInvestigation::getDangerManageType, bo.getDangerManageType());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerDesc()), PrevDangerInvestigation::getDangerDesc, bo.getDangerDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerReason()), PrevDangerInvestigation::getDangerReason, bo.getDangerReason());
        lqw.eq(StringUtils.isNotBlank(bo.getControlMeasures()), PrevDangerInvestigation::getControlMeasures, bo.getControlMeasures());
        lqw.eq(bo.getCost() != null, PrevDangerInvestigation::getCost, bo.getCost());
        lqw.eq(bo.getDangerManageDeadline() != null, PrevDangerInvestigation::getDangerManageDeadline, bo.getDangerManageDeadline());
        lqw.eq(bo.getDangerState() != null, PrevDangerInvestigation::getDangerState, bo.getDangerState());
        lqw.eq(bo.getHazardDangerType() != null, PrevDangerInvestigation::getHazardDangerType, bo.getHazardDangerType());
        lqw.eq(bo.getHazardCategory() != null, PrevDangerInvestigation::getHazardCategory, bo.getHazardCategory());
        lqw.eq(bo.getRegistrantId() != null, PrevDangerInvestigation::getRegistrantId, bo.getRegistrantId());
        lqw.eq(StringUtils.isNotBlank(bo.getRegistrant()), PrevDangerInvestigation::getRegistrant, bo.getRegistrant());
        lqw.eq(bo.getRegistTime() != null, PrevDangerInvestigation::getRegistTime, bo.getRegistTime());
        lqw.eq(bo.getLiablePersonId() != null, PrevDangerInvestigation::getLiablePersonId, bo.getLiablePersonId());
        lqw.eq(StringUtils.isNotBlank(bo.getLiablePerson()), PrevDangerInvestigation::getLiablePerson, bo.getLiablePerson());
        lqw.eq(bo.getCheckAcceptPersonId() != null, PrevDangerInvestigation::getCheckAcceptPersonId, bo.getCheckAcceptPersonId());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckAcceptPerson()), PrevDangerInvestigation::getCheckAcceptPerson, bo.getCheckAcceptPerson());
        lqw.eq(bo.getCheckAcceptTime() != null, PrevDangerInvestigation::getCheckAcceptTime, bo.getCheckAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckAcceptComment()), PrevDangerInvestigation::getCheckAcceptComment, bo.getCheckAcceptComment());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerPic()), PrevDangerInvestigation::getDangerPic, bo.getDangerPic());
        lqw.eq(StringUtils.isNotBlank(bo.getDangerRectPic()), PrevDangerInvestigation::getDangerRectPic, bo.getDangerRectPic());
        lqw.eq(bo.getDeptId() != null, PrevDangerInvestigation::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevDangerInvestigation::getTenantId, bo.getTenantId());
        if (bo.getIsOverdue() != null) {
            if (bo.getIsOverdue()) {
                lqw.lt(PrevDangerInvestigation::getDangerManageDeadline, new Date());
                lqw.ne(PrevDangerInvestigation::getDangerState, 9L);
            } else {
                lqw.and(wrapper -> wrapper.ge(PrevDangerInvestigation::getDangerManageDeadline, new Date())
                        .or().eq(PrevDangerInvestigation::getDangerState, 9L));
            }
        }

        return lqw;
    }

    /**
     * 新增隐患信息数据
     *
     * @param bo 隐患信息数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevDangerInvestigationBo bo) {
        PrevDangerInvestigation add = MapstructUtils.convert(bo, PrevDangerInvestigation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改隐患信息数据
     *
     * @param bo 隐患信息数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevDangerInvestigationBo bo) {
        PrevDangerInvestigation update = MapstructUtils.convert(bo, PrevDangerInvestigation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevDangerInvestigation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除隐患信息数据信息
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
