package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.EnforcementRecordBo;
import org.dromara.domain.vo.EnforcementPersonnelVo;
import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.vo.EnforcementRecordVo;
import org.dromara.domain.EnforcementRecord;
import org.dromara.mapper.EnforcementRecordMapper;
import org.dromara.service.IEnforcementPersonnelService;
import org.dromara.service.IEnforcementPlanService;
import org.dromara.service.IEnforcementRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 执法检查记录内容Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EnforcementRecordServiceImpl implements IEnforcementRecordService {

    private final EnforcementRecordMapper baseMapper;
    @Lazy
    private final IEnforcementPlanService enforcementPlanService;
    private final IEnforcementPersonnelService enforcementPersonnelService;

    /**
     * 查询执法检查记录内容
     *
     * @param id 主键
     * @return 执法检查记录内容
     */
    @Override
    public EnforcementRecordVo queryById(Long id){
        EnforcementRecordVo vo = baseMapper.selectVoById(id);
        fillRelated(vo);
        return vo;
    }

    /**
     * 分页查询执法检查记录内容列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查记录内容分页列表
     */
    @Override
    public TableDataInfo<EnforcementRecordVo> queryPageList(EnforcementRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EnforcementRecord> lqw = buildQueryWrapper(bo);
        Page<EnforcementRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillRelated(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的执法检查记录内容列表
     *
     * @param bo 查询条件
     * @return 执法检查记录内容列表
     */
    @Override
    public List<EnforcementRecordVo> queryList(EnforcementRecordBo bo) {
        LambdaQueryWrapper<EnforcementRecord> lqw = buildQueryWrapper(bo);
        List<EnforcementRecordVo> list = baseMapper.selectVoList(lqw);
        fillRelated(list);
        return list;
    }

    private void fillRelated(EnforcementRecordVo vo) {
        if (vo == null) {
            return;
        }
        // 填充执法检查计划编号
        if (vo.getEnforcementId() != null) {
            EnforcementPlanVo plan = enforcementPlanService.queryById(vo.getEnforcementId());
            if (plan != null) {
                vo.setEnforcementCode(plan.getEnforcementCode());
            }
        }
        // 填充执法检查人员姓名
        if (vo.getLawEnforcementOfficalsId() != null) {
            EnforcementPersonnelVo personnel = enforcementPersonnelService.queryById(vo.getLawEnforcementOfficalsId());
            if (personnel != null) {
                vo.setLawEnforcementOfficalsName(personnel.getPersonnelName());
            }
        }
    }

    private void fillRelated(List<EnforcementRecordVo> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (EnforcementRecordVo vo : list) {
            fillRelated(vo);
        }
    }

    private LambdaQueryWrapper<EnforcementRecord> buildQueryWrapper(EnforcementRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EnforcementRecord> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EnforcementRecord::getId);
        lqw.eq(bo.getEnforcementId() != null, EnforcementRecord::getEnforcementId, bo.getEnforcementId());
        lqw.eq(bo.getLawEnforcementOfficalsId() != null, EnforcementRecord::getLawEnforcementOfficalsId, bo.getLawEnforcementOfficalsId());
        lqw.eq(bo.getLawEnforcementDate() != null, EnforcementRecord::getLawEnforcementDate, bo.getLawEnforcementDate());
        lqw.eq(StringUtils.isNotBlank(bo.getLawEnforcementContent()), EnforcementRecord::getLawEnforcementContent, bo.getLawEnforcementContent());
        lqw.eq(bo.getIsLawEnforcement() != null, EnforcementRecord::getIsLawEnforcement, bo.getIsLawEnforcement());
        lqw.eq(bo.getIsSuspendReorganization() != null, EnforcementRecord::getIsSuspendReorganization, bo.getIsSuspendReorganization());
        lqw.eq(bo.getIsRequestClose() != null, EnforcementRecord::getIsRequestClose, bo.getIsRequestClose());
        lqw.eq(bo.getIsEconomicPenalty() != null, EnforcementRecord::getIsEconomicPenalty, bo.getIsEconomicPenalty());
        lqw.eq(StringUtils.isNotBlank(bo.getRegister()), EnforcementRecord::getRegister, bo.getRegister());
        lqw.eq(bo.getFineAmount() != null, EnforcementRecord::getFineAmount, bo.getFineAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getSealConfiscationDecision()), EnforcementRecord::getSealConfiscationDecision, bo.getSealConfiscationDecision());
        lqw.eq(StringUtils.isNotBlank(bo.getInquiryRecord()), EnforcementRecord::getInquiryRecord, bo.getInquiryRecord());
        lqw.eq(StringUtils.isNotBlank(bo.getAdministrativeOnsitePenaltyDecision()), EnforcementRecord::getAdministrativeOnsitePenaltyDecision, bo.getAdministrativeOnsitePenaltyDecision());
        lqw.eq(StringUtils.isNotBlank(bo.getEnforcePic()), EnforcementRecord::getEnforcePic, bo.getEnforcePic());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EnforcementRecord::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增执法检查记录内容
     *
     * @param bo 执法检查记录内容
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EnforcementRecordBo bo) {
        EnforcementRecord add = MapstructUtils.convert(bo, EnforcementRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改执法检查记录内容
     *
     * @param bo 执法检查记录内容
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EnforcementRecordBo bo) {
        EnforcementRecord update = MapstructUtils.convert(bo, EnforcementRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EnforcementRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除执法检查记录内容信息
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
