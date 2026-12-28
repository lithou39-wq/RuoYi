package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.service.IBasePersonRecordService;
import org.dromara.service.IThirdUnitsService;
import org.dromara.service.ITiktTiktJobService;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.vo.TiktTiktJobVo;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.TiktTitkElectricBo;
import org.dromara.domain.vo.TiktTitkElectricVo;
import org.dromara.domain.TiktTitkElectric;
import org.dromara.mapper.TiktTitkElectricMapper;
import org.dromara.service.*;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.service.DictService;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.utils.TiktExportUtils;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import java.util.*;

/**
 * 临时用电安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkElectricServiceImpl implements ITiktTitkElectricService {

    private final TiktTitkElectricMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final ITiktTiktGasAnalysisService gasAnalysisService;
    private final DictService dictService;

    /**
     * 查询临时用电安全作业票
     *
     * @param id 主键
     * @return 临时用电安全作业票
     */
    @Override
    public TiktTitkElectricVo queryById(Long id){
        TiktTitkElectricVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询临时用电安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 临时用电安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkElectricVo> queryPageList(TiktTitkElectricBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkElectric> lqw = buildQueryWrapper(bo);
        Page<TiktTitkElectricVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的临时用电安全作业票列表
     *
     * @param bo 查询条件
     * @return 临时用电安全作业票列表
     */
    @Override
    public List<TiktTitkElectricVo> queryList(TiktTitkElectricBo bo) {
        LambdaQueryWrapper<TiktTitkElectric> lqw = buildQueryWrapper(bo);
        List<TiktTitkElectricVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkElectricVo vo) {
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

    private LambdaQueryWrapper<TiktTitkElectric> buildQueryWrapper(TiktTitkElectricBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkElectric> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkElectric::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkElectric::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkElectric::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkElectric::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkElectric::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkElectric::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkElectric::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkElectric::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkElectric::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkElectric::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkElectric::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkElectric::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkElectric::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkElectric::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkElectric::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkElectric::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkElectric::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkElectric::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkElectric::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkElectric::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkElectric::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkElectric::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkElectric::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkElectric::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkElectric::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkElectric::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkElectric::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkElectric::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkElectric::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkElectric::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkElectric::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkElectric::getCancelledCause, bo.getCancelledCause());
        lqw.eq(StringUtils.isNotBlank(bo.getPowerAccessPoint()), TiktTitkElectric::getPowerAccessPoint, bo.getPowerAccessPoint());
        lqw.eq(StringUtils.isNotBlank(bo.getPermissiblePower()), TiktTitkElectric::getPermissiblePower, bo.getPermissiblePower());
        lqw.eq(StringUtils.isNotBlank(bo.getOperatingVoltage()), TiktTitkElectric::getOperatingVoltage, bo.getOperatingVoltage());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), TiktTitkElectric::getDeviceName, bo.getDeviceName());
        lqw.eq(StringUtils.isNotBlank(bo.getDevicePower()), TiktTitkElectric::getDevicePower, bo.getDevicePower());
        lqw.eq(StringUtils.isNotBlank(bo.getElectricUser()), TiktTitkElectric::getElectricUser, bo.getElectricUser());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkElectric::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkElectric::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkElectric::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkElectric::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkElectric::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkElectric::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkElectric::getAcceptTime, bo.getAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkElectric::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增临时用电安全作业票
     *
     * @param bo 临时用电安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkElectricBo bo) {
        TiktTitkElectric add = MapstructUtils.convert(bo, TiktTitkElectric.class);
        // 基于数据库查询生成作业票编号: YDZY + yyyyMMdd + 2位流水号
        String dateStr = cn.hutool.core.date.DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "YDZY" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkElectric lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkElectric>()
            .likeRight(TiktTitkElectric::getTicketNo, prefix)
            .orderByDesc(TiktTitkElectric::getTicketNo)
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
     * 修改临时用电安全作业票
     *
     * @param bo 临时用电安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkElectricBo bo) {
        TiktTitkElectric update = MapstructUtils.convert(bo, TiktTitkElectric.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkElectric entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除临时用电安全作业票信息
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
     * 导出临时用电安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询作业票数据（已填充关联字段）
            TiktTitkElectricVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("临时用电安全作业票不存在，id=" + id);
            }

            // 2. 查询安全措施数据
            TiktTiktSafeMeasureBo measureBo = new TiktTiktSafeMeasureBo();
            measureBo.setTicketId(id);
            List<TiktTiktSafeMeasureVo> measureList = safeMeasureService.queryList(measureBo);

            // 3. 查询审批记录
            TiktTiktApprovalRecordBo approvalBo = new TiktTiktApprovalRecordBo();
            approvalBo.setTicketId(id);
            List<TiktTiktApprovalRecordVo> approvalList = approvalRecordService.queryList(approvalBo);

            // 4. 查询气体分析记录
            TiktTiktGasAnalysisBo gasBo = new TiktTiktGasAnalysisBo();
            gasBo.setTicketId(id);
            List<TiktTiktGasAnalysisVo> gasList = gasAnalysisService.queryList(gasBo);

            // 5. 构建模板数据Map
            Map<String, Object> data = buildTemplateData(vo, measureList, approvalList, gasList);

            // 6. 加载模板并生成文档
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/临时用电.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("approval", policy)
                .bind("analysis", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);

            // 7. 设置响应头并输出
            String fileName = URLEncoder.encode("临时用电安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出临时用电安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkElectricVo vo,
                                                   List<TiktTiktSafeMeasureVo> measureList,
                                                   List<TiktTiktApprovalRecordVo> approvalList,
                                                   List<TiktTiktGasAnalysisVo> gasList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));
        data.put("workLocation", StringUtils.defaultString(vo.getWorkLocation()));
        data.put("workContent", StringUtils.defaultString(vo.getWorkContent()));

        data.put("powerAccessPoint", StringUtils.defaultString(vo.getPowerAccessPoint()));
        data.put("permissiblePower", StringUtils.defaultString(vo.getPermissiblePower()));
        data.put("operatingVoltage", StringUtils.defaultString(vo.getOperatingVoltage()));
        data.put("deviceName", StringUtils.defaultString(vo.getDeviceName()));
        data.put("devicePower", StringUtils.defaultString(vo.getDevicePower()));

        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("electricUser", StringUtils.defaultString(vo.getElectricUser()));
        data.put("workerName", StringUtils.defaultString(vo.getWorkerName()));
        data.put("workCharge", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("workChargeCertificate", StringUtils.defaultString(vo.getWorkChargeCertificate()));

        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));
        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));

        data.put("measureEditor", StringUtils.defaultString(vo.getMeasureEditor()));
        data.put("safeDisclosure", StringUtils.defaultString(vo.getSafeDisclosure()));
        data.put("receivePerson", StringUtils.defaultString(vo.getReceivePerson()));

        // 2. 气体分析列表
        data.put("analysis", TiktExportUtils.buildAnalysisRows(gasList, dictService));

        // 3. 安全措施列表
        data.put("measure", TiktExportUtils.buildMeasureRows(measureList));

        // 4. 审批记录
        data.put("approval", TiktExportUtils.buildApprovalRows(approvalList));

        return data;
    }
}
