package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.BasePersonRecord;
import org.dromara.domain.ThirdUnits;
import org.dromara.domain.TiktTiktJob;
import org.dromara.domain.VTikt;
import org.dromara.domain.vo.VTiktVo;
import org.dromara.mapper.BasePersonRecordMapper;
import org.dromara.mapper.ThirdUnitsMapper;
import org.dromara.mapper.TiktTiktJobMapper;
import org.dromara.mapper.VTiktMapper;
import org.dromara.service.IVTiktService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 特殊作业票视图Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class VTiktServiceImpl implements IVTiktService {

    private final VTiktMapper baseMapper;
    private final DeptService deptService;
    private final TiktTiktJobMapper tiktTiktJobMapper;
    private final BasePersonRecordMapper basePersonRecordMapper;
    private final ThirdUnitsMapper thirdUnitsMapper;

    @Override
    public VTiktVo queryById(Long id) {
        VTiktVo vo = baseMapper.selectVoById(id);
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
        return vo;
    }

    @Override
    public List<VTiktVo> queryList(VTiktVo vo) {
        LambdaQueryWrapper<VTikt> lqw = buildQueryWrapper(vo);
        List<VTiktVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    @Override
    public TableDataInfo<VTiktVo> queryPageList(VTiktVo vo, PageQuery pageQuery) {
        LambdaQueryWrapper<VTikt> lqw = buildQueryWrapper(vo);
        Page<VTiktVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    @Override
    public void fillExtraFields(Collection<VTiktVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }

        // 1. 搜集所有需要查询的 ID
        Set<Long> jobIds = new HashSet<>();
        Set<Long> deptIds = new HashSet<>();
        Set<Long> personIds = new HashSet<>();
        Set<Long> thirdUnitIds = new HashSet<>();

        for (VTiktVo vo : vos) {
            if (vo.getJobId() != null) jobIds.add(vo.getJobId());
            if (vo.getApplicantDeptId() != null) deptIds.add(vo.getApplicantDeptId());
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getApplicantPersonId() != null) personIds.add(vo.getApplicantPersonId());
            if (vo.getSupervisorId() != null) personIds.add(vo.getSupervisorId());

            if (vo.getWorkDepartmentId() != null) {
                if (vo.getIsContractorWork() != null && vo.getIsContractorWork() == 1) {
                    thirdUnitIds.add(vo.getWorkDepartmentId());
                } else {
                    deptIds.add(vo.getWorkDepartmentId());
                }
            }
        }

        // 2. 批量查询关联信息并转为 Map
        Map<Long, String> jobMap = CollUtil.isEmpty(jobIds) ? Collections.emptyMap() :
            tiktTiktJobMapper.selectList(Wrappers.lambdaQuery(TiktTiktJob.class).in(TiktTiktJob::getId, jobIds))
                .stream().collect(Collectors.toMap(TiktTiktJob::getId, TiktTiktJob::getTicketContent, (k1, k2) -> k1));

        Map<Long, String> deptMap = CollUtil.isEmpty(deptIds) ? Collections.emptyMap() :
            deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));

        Map<Long, String> personMap = CollUtil.isEmpty(personIds) ? Collections.emptyMap() :
            basePersonRecordMapper.selectList(Wrappers.lambdaQuery(BasePersonRecord.class).in(BasePersonRecord::getId, personIds))
                .stream().collect(Collectors.toMap(BasePersonRecord::getId, BasePersonRecord::getName, (k1, k2) -> k1));

        Map<Long, String> thirdUnitMap = CollUtil.isEmpty(thirdUnitIds) ? Collections.emptyMap() :
            thirdUnitsMapper.selectList(Wrappers.lambdaQuery(ThirdUnits.class).in(ThirdUnits::getId, thirdUnitIds))
                .stream().collect(Collectors.toMap(ThirdUnits::getId, ThirdUnits::getUnitName, (k1, k2) -> k1));

        // 3. 填充数据
        for (VTiktVo vo : vos) {
            vo.setJobName(jobMap.get(vo.getJobId()));
            vo.setApplicantDeptName(deptMap.get(vo.getApplicantDeptId()));
            vo.setApplicantPersonName(personMap.get(vo.getApplicantPersonId()));
            vo.setSupervisorName(personMap.get(vo.getSupervisorId()));
            vo.setDeptName(deptMap.get(vo.getDeptId()));

            if (vo.getWorkDepartmentId() != null) {
                if (vo.getIsContractorWork() != null && vo.getIsContractorWork() == 1) {
                    vo.setWorkDepartment(thirdUnitMap.get(vo.getWorkDepartmentId()));
                } else {
                    vo.setWorkDepartment(deptMap.get(vo.getWorkDepartmentId()));
                }
            }
        }
    }

    @Override
    public void fillExtraFields(VTiktVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<VTikt> buildQueryWrapper(VTiktVo vo) {
        LambdaQueryWrapper<VTikt> lqw = Wrappers.lambdaQuery();
        lqw.eq(vo.getTicketType() != null, VTikt::getTicketType, vo.getTicketType());
        lqw.eq(StringUtils.isNotBlank(vo.getTicketNo()), VTikt::getTicketNo, vo.getTicketNo());
        lqw.eq(vo.getTicketStatus() != null, VTikt::getTicketStatus, vo.getTicketStatus());
        lqw.eq(vo.getJobId() != null, VTikt::getJobId, vo.getJobId());
        lqw.between(vo.getStartTime() != null && vo.getEndTime() != null,
                   VTikt::getStartTime, vo.getStartTime(), vo.getEndTime());
        lqw.orderByDesc(VTikt::getStartTime);
        lqw.eq(StringUtils.isNotBlank(vo.getTenantId()), VTikt::getTenantId, vo.getTenantId());
        return lqw;
    }
}
