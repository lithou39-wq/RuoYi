package org.dromara.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.service.DeptService;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.vo.ThirdUnitsPersonVo;
import org.dromara.service.IBasePersonRecordService;
import org.dromara.service.IThirdUnitsPersonService;
import org.dromara.service.IThirdUnitsService;
import org.dromara.domain.bo.TiktTiktJobBo;
import org.dromara.domain.vo.TiktTiktJobVo;
import org.dromara.domain.TiktTiktJob;
import org.dromara.mapper.TiktTiktJobMapper;
import org.dromara.service.ITiktTiktJobService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 特殊作业活动信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktJobServiceImpl implements ITiktTiktJobService {

    private final TiktTiktJobMapper baseMapper;
    private final IBasePersonRecordService basePersonRecordService;
    private final DeptService deptService;
    private final IThirdUnitsService thirdUnitsService;
    private final IThirdUnitsPersonService thirdUnitsPersonService;

    /**
     * 查询特殊作业活动信息
     *
     * @param id 主键
     * @return 特殊作业活动信息
     */
    @Override
    public TiktTiktJobVo queryById(Long id){
        TiktTiktJobVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询特殊作业活动信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 特殊作业活动信息分页列表
     */
    @Override
    public TableDataInfo<TiktTiktJobVo> queryPageList(TiktTiktJobBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktJob> lqw = buildQueryWrapper(bo);
        Page<TiktTiktJobVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的特殊作业活动信息列表
     *
     * @param bo 查询条件
     * @return 特殊作业活动信息列表
     */
    @Override
    public List<TiktTiktJobVo> queryList(TiktTiktJobBo bo) {
        LambdaQueryWrapper<TiktTiktJob> lqw = buildQueryWrapper(bo);
        List<TiktTiktJobVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTiktJobVo vo) {
        if (vo == null) {
            return;
        }
        // 1. 填充申请人姓名
        if (vo.getApplicantId() != null) {
            BasePersonRecordVo person = basePersonRecordService.queryById(vo.getApplicantId());
            if (person != null) {
                vo.setApplicantName(person.getName());
            }
        }
        // 2. 填充监护人员姓名
        if (vo.getSupervisorId() != null) {
            BasePersonRecordVo person = basePersonRecordService.queryById(vo.getSupervisorId());
            if (person != null) {
                vo.setSupervisorName(person.getName());
            }
        }
        // 3. 填充施工单位名称
        if (vo.getWorkDepartmentId() != null) {
            if (vo.getIsContractorWork() != null && vo.getIsContractorWork() == 1) {
                // 承包商单位
                ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getWorkDepartmentId());
                if (thirdUnitsVo != null) {
                    vo.setWorkDepartmentName(thirdUnitsVo.getUnitName());
                }
            } else {
                // 企业部门
                vo.setWorkDepartmentName(deptService.selectDeptNameByIds(vo.getWorkDepartmentId().toString()));
            }
        }
        // 4. 填充部门名称
        if (vo.getDeptId() != null) {
            vo.setDeptName(deptService.selectDeptNameByIds(vo.getDeptId().toString()));
        }
        // 5. 填充施工人员姓名
        if (StringUtils.isNotBlank(vo.getWorkerIds())) {
            String[] ids = vo.getWorkerIds().split(",");
            List<String> names = new java.util.ArrayList<>();
            for (String idStr : ids) {
                Long id = Long.valueOf(idStr);
                if (vo.getIsContractorWork() != null && vo.getIsContractorWork() == 1) {
                    ThirdUnitsPersonVo person = thirdUnitsPersonService.queryById(id);
                    if (person != null) {
                        names.add(person.getPersonName());
                    }
                } else {
                    BasePersonRecordVo person = basePersonRecordService.queryById(id);
                    if (person != null) {
                        names.add(person.getName());
                    }
                }
            }
            if (!names.isEmpty()) {
                vo.setWorkerName(String.join(",", names));
            }
        }
    }

    private LambdaQueryWrapper<TiktTiktJob> buildQueryWrapper(TiktTiktJobBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktJob> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktJob::getId);
        lqw.eq(bo.getApplicantId() != null, TiktTiktJob::getApplicantId, bo.getApplicantId());
        lqw.like(StringUtils.isNotBlank(bo.getTicketType()), TiktTiktJob::getTicketType, bo.getTicketType());
        lqw.eq(bo.getStartTime() != null, TiktTiktJob::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTiktJob::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketPosition()), TiktTiktJob::getTicketPosition, bo.getTicketPosition());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketContent()), TiktTiktJob::getTicketContent, bo.getTicketContent());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTiktJob::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTiktJob::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTiktJob::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTiktJob::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTiktJob::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTiktJob::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTiktJob::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTiktJob::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTiktJob::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTiktJob::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTiktJob::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getSocialCreditCode()), TiktTiktJob::getSocialCreditCode, bo.getSocialCreditCode());
        lqw.eq(bo.getDeptId() != null, TiktTiktJob::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktJob::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增特殊作业活动信息
     *
     * @param bo 特殊作业活动信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktJobBo bo) {
        TiktTiktJob add = MapstructUtils.convert(bo, TiktTiktJob.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改特殊作业活动信息
     *
     * @param bo 特殊作业活动信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktJobBo bo) {
        TiktTiktJob update = MapstructUtils.convert(bo, TiktTiktJob.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktJob entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除特殊作业活动信息信息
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
