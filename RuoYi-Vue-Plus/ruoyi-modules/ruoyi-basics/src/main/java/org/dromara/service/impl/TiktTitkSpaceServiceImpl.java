package org.dromara.service.impl;

import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.service.*;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.vo.TiktTiktJobVo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.utils.TiktExportUtils;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.TiktTitkSpaceBo;
import org.dromara.domain.vo.TiktTitkSpaceVo;
import org.dromara.domain.TiktTitkSpace;
import org.dromara.mapper.TiktTitkSpaceMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * 受限空间安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkSpaceServiceImpl implements ITiktTitkSpaceService {

    private final TiktTitkSpaceMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final ITiktTiktGasAnalysisService gasAnalysisService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final DictService dictService;

    /**
     * 查询受限空间安全作业票
     *
     * @param id 主键
     * @return 受限空间安全作业票
     */
    @Override
    public TiktTitkSpaceVo queryById(Long id){
        TiktTitkSpaceVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询受限空间安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 受限空间安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkSpaceVo> queryPageList(TiktTitkSpaceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkSpace> lqw = buildQueryWrapper(bo);
        Page<TiktTitkSpaceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的受限空间安全作业票列表
     *
     * @param bo 查询条件
     * @return 受限空间安全作业票列表
     */
    @Override
    public List<TiktTitkSpaceVo> queryList(TiktTitkSpaceBo bo) {
        LambdaQueryWrapper<TiktTitkSpace> lqw = buildQueryWrapper(bo);
        List<TiktTitkSpaceVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkSpaceVo vo) {
        if (vo == null) {
            return;
        }
        // 1. 填充作业活动名称
        if (vo.getJobId() != null) {
            TiktTiktJobVo jobVo = tiktTiktJobService.queryById(vo.getJobId());
            if (jobVo != null) {
                vo.setJobName(jobVo.getTicketContent());
            }
        }
        // 2. 填充申请部门名称
        if (vo.getApplicantDeptId() != null) {
            vo.setApplicantDeptName(deptService.selectDeptNameByIds(vo.getApplicantDeptId().toString()));
        }
        // 3. 填充申请人姓名
        if (vo.getApplicantPersonId() != null) {
            BasePersonRecordVo person = basePersonRecordService.queryById(vo.getApplicantPersonId());
            if (person != null) {
                vo.setApplicantPersonName(person.getName());
            }
        }
        // 4. 填充监护人姓名
        if (vo.getSupervisorId() != null) {
            BasePersonRecordVo person = basePersonRecordService.queryById(vo.getSupervisorId());
            if (person != null) {
                vo.setSupervisorName(person.getName());
            }
        }
        // 5. 填充作业单位（施工单位）名称
        if (vo.getWorkDepartmentId() != null) {
            if (vo.getIsContractorWork() != null && vo.getIsContractorWork() == 1) {
                // 承包商单位
                ThirdUnitsVo thirdUnitsVo = thirdUnitsService.queryById(vo.getWorkDepartmentId());
                if (thirdUnitsVo != null) {
                    vo.setWorkDepartment(thirdUnitsVo.getUnitName());
                }
            } else {
                // 企业部门
                vo.setWorkDepartment(deptService.selectDeptNameByIds(vo.getWorkDepartmentId().toString()));
            }
        }
    }

    private LambdaQueryWrapper<TiktTitkSpace> buildQueryWrapper(TiktTitkSpaceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkSpace> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkSpace::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkSpace::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkSpace::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkSpace::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkSpace::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkSpace::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkSpace::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkSpace::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkSpace::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkSpace::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkSpace::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkSpace::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkSpace::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkSpace::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkSpace::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkSpace::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkSpace::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkSpace::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkSpace::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkSpace::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkSpace::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkSpace::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkSpace::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkSpace::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkSpace::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkSpace::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkSpace::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkSpace::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkSpace::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkSpace::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkSpace::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkSpace::getCancelledCause, bo.getCancelledCause());
        lqw.like(StringUtils.isNotBlank(bo.getSpaceName()), TiktTitkSpace::getSpaceName, bo.getSpaceName());
        lqw.like(StringUtils.isNotBlank(bo.getMediumName()), TiktTitkSpace::getMediumName, bo.getMediumName());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkSpace::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkSpace::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkSpace::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkSpace::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkSpace::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkSpace::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkSpace::getAcceptTime, bo.getAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkSpace::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增受限空间安全作业票
     *
     * @param bo 受限空间安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkSpaceBo bo) {
        TiktTitkSpace add = MapstructUtils.convert(bo, TiktTitkSpace.class);
        // 基于数据库查询生成作业票编号: SXKJ + yyyyMMdd + 2位流水号
        String dateStr = cn.hutool.core.date.DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "SXKJ" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkSpace lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkSpace>()
            .likeRight(TiktTitkSpace::getTicketNo, prefix)
            .orderByDesc(TiktTitkSpace::getTicketNo)
            .last("limit 1"));

        int seq = 1;
        if (lastTicket != null && StringUtils.isNotBlank(lastTicket.getTicketNo())) {
            String lastNo = lastTicket.getTicketNo();
            // 提取最后两位流水号并递增
            String seqStr = lastNo.substring(lastNo.length() - 2);
            seq = Integer.parseInt(seqStr) + 1;
        }

        add.setTicketNo(prefix + String.format("%02d", seq));

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改受限空间安全作业票
     *
     * @param bo 受限空间安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkSpaceBo bo) {
        TiktTitkSpace update = MapstructUtils.convert(bo, TiktTitkSpace.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkSpace entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除受限空间安全作业票信息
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

    /**
     * 导出受限空间安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询作业票数据（已填充关联字段）
            TiktTitkSpaceVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("受限空间安全作业票不存在，id=" + id);
            }

            // 2. 查询其它数据
            TiktTiktGasAnalysisBo gasBo = new TiktTiktGasAnalysisBo();
            gasBo.setTicketId(id);
            List<TiktTiktGasAnalysisVo> gasList = gasAnalysisService.queryList(gasBo);

            TiktTiktSafeMeasureBo measureBo = new TiktTiktSafeMeasureBo();
            measureBo.setTicketId(id);
            List<TiktTiktSafeMeasureVo> measureList = safeMeasureService.queryList(measureBo);

            TiktTiktApprovalRecordBo approvalBo = new TiktTiktApprovalRecordBo();
            approvalBo.setTicketId(id);
            List<TiktTiktApprovalRecordVo> approvalList = approvalRecordService.queryList(approvalBo);

            // 3. 构建模板数据Map
            Map<String, Object> data = buildTemplateData(vo, gasList, measureList, approvalList);

            // 4. 加载模板并生成文档
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/受限空间.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("analysis", policy)
                .bind("approval", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);

            // 5. 设置响应头并输出
            String fileName = URLEncoder.encode("受限空间安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出受限空间安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkSpaceVo vo,
                                                   List<TiktTiktGasAnalysisVo> gasList,
                                                   List<TiktTiktSafeMeasureVo> measureList,
                                                   List<TiktTiktApprovalRecordVo> approvalList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));
        data.put("spaceName", StringUtils.defaultString(vo.getSpaceName()));
        data.put("mediumName", StringUtils.defaultString(vo.getMediumName()));
        data.put("workContent", StringUtils.defaultString(vo.getWorkContent()));
        data.put("workDepartment", StringUtils.defaultString(vo.getWorkDepartment()));
        data.put("workCharge", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("workerName", StringUtils.defaultString(vo.getWorkerName()));
        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));
        data.put("workerNames", StringUtils.defaultString(vo.getWorkerName()));

        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));
        data.put("measureEditor", StringUtils.defaultString(vo.getMeasureEditor()));
        data.put("safeDisclosure", StringUtils.defaultString(vo.getSafeDisclosure()));
        data.put("receivePerson", StringUtils.defaultString(vo.getReceivePerson()));

        // 2. 气体分析列表
        data.put("analysis", TiktExportUtils.buildAnalysisRows(gasList, dictService));

        // 3. 安全措施列表 (受限空间可能有多条措施，这里保持和动火一致的 16 条逻辑，或者根据实际调整)
        data.put("measure", TiktExportUtils.buildMeasureRows(measureList));

        // 4. 审批记录
        data.put("approval", TiktExportUtils.buildApprovalRows(approvalList));

        return data;
    }
}
