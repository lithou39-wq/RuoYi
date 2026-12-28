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
import org.dromara.domain.bo.TiktTitkHighBo;
import org.dromara.domain.vo.TiktTitkHighVo;
import org.dromara.domain.TiktTitkHigh;
import org.dromara.mapper.TiktTitkHighMapper;
import org.dromara.service.*;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.service.DictService;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.utils.TiktExportUtils;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import java.util.*;

/**
 * 高处安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-23
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkHighServiceImpl implements ITiktTitkHighService {

    private final TiktTitkHighMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final DictService dictService;

    /**
     * 查询高处安全作业票
     *
     * @param id 主键
     * @return 高处安全作业票
     */
    @Override
    public TiktTitkHighVo queryById(Long id){
        TiktTitkHighVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询高处安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 高处安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkHighVo> queryPageList(TiktTitkHighBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkHigh> lqw = buildQueryWrapper(bo);
        Page<TiktTitkHighVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的高处安全作业票列表
     *
     * @param bo 查询条件
     * @return 高处安全作业票列表
     */
    @Override
    public List<TiktTitkHighVo> queryList(TiktTitkHighBo bo) {
        LambdaQueryWrapper<TiktTitkHigh> lqw = buildQueryWrapper(bo);
        List<TiktTitkHighVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkHighVo vo) {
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

    private LambdaQueryWrapper<TiktTitkHigh> buildQueryWrapper(TiktTitkHighBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkHigh> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkHigh::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkHigh::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkHigh::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkHigh::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkHigh::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkHigh::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkHigh::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkHigh::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkHigh::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkHigh::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkHigh::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkHigh::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkHigh::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkHigh::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkHigh::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkHigh::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkHigh::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkHigh::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkHigh::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkHigh::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkHigh::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkHigh::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkHigh::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkHigh::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkHigh::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkHigh::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkHigh::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkHigh::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkHigh::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkHigh::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkHigh::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkHigh::getCancelledCause, bo.getCancelledCause());
        lqw.eq(bo.getWorkHigh() != null, TiktTitkHigh::getWorkHigh, bo.getWorkHigh());
        lqw.eq(bo.getHighLevel() != null, TiktTitkHigh::getHighLevel, bo.getHighLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkHigh::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkHigh::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkHigh::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkHigh::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkHigh::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkHigh::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkHigh::getAcceptTime, bo.getAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkHigh::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增高处安全作业票
     *
     * @param bo 高处安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkHighBo bo) {
        TiktTitkHigh add = MapstructUtils.convert(bo, TiktTitkHigh.class);
        // 基于数据库查询生成作业票编号: GCZY + yyyyMMdd + 2位流水号
        String dateStr = cn.hutool.core.date.DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "GCZY" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkHigh lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkHigh>()
            .likeRight(TiktTitkHigh::getTicketNo, prefix)
            .orderByDesc(TiktTitkHigh::getTicketNo)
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
     * 修改高处安全作业票
     *
     * @param bo 高处安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkHighBo bo) {
        TiktTitkHigh update = MapstructUtils.convert(bo, TiktTitkHigh.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkHigh entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除高处安全作业票信息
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
     * 导出高处安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询作业票数据（已填充关联字段）
            TiktTitkHighVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("高处安全作业票不存在，id=" + id);
            }

            // 2. 查询安全措施数据
            TiktTiktSafeMeasureBo measureBo = new TiktTiktSafeMeasureBo();
            measureBo.setTicketId(id);
            List<TiktTiktSafeMeasureVo> measureList = safeMeasureService.queryList(measureBo);

            // 3. 查询审批记录
            TiktTiktApprovalRecordBo approvalBo = new TiktTiktApprovalRecordBo();
            approvalBo.setTicketId(id);
            List<TiktTiktApprovalRecordVo> approvalList = approvalRecordService.queryList(approvalBo);

            // 4. 构建模板数据Map
            Map<String, Object> data = buildTemplateData(vo, measureList, approvalList);

            // 5. 加载模板并生成文档
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/高处作业.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("approval", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);

            // 6. 设置响应头并输出
            String fileName = URLEncoder.encode("高处安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出高处安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkHighVo vo,
                                                   List<TiktTiktSafeMeasureVo> measureList,
                                                   List<TiktTiktApprovalRecordVo> approvalList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));
        data.put("workLocation", StringUtils.defaultString(vo.getWorkLocation()));
        data.put("workContent", StringUtils.defaultString(vo.getWorkContent()));
        data.put("workHigh", StringUtils.defaultString(String.valueOf(vo.getWorkHigh())));
        // 高处作业级别 (使用字典服务)
        data.put("highLevel", dictService.getDictLabel("tikt_titk_high_high_level", String.valueOf(vo.getHighLevel())));

        data.put("workDepartment", StringUtils.defaultString(vo.getWorkDepartment()));
        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("workerName", StringUtils.defaultString(vo.getWorkerName()));
        data.put("workCharge", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));
        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));

        data.put("measureEditor", StringUtils.defaultString(vo.getMeasureEditor()));
        data.put("safeDisclosure", StringUtils.defaultString(vo.getSafeDisclosure()));
        data.put("receivePerson", StringUtils.defaultString(vo.getReceivePerson()));

        // 2. 安全措施列表
        data.put("measure", TiktExportUtils.buildMeasureRows(measureList));

        // 3. 审批记录
        data.put("approval", TiktExportUtils.buildApprovalRows(approvalList));

        return data;
    }
}
