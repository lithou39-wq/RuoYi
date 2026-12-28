package org.dromara.service.impl;

import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.data.PictureRenderData;
import com.deepoove.poi.data.PictureType;
import com.deepoove.poi.data.Pictures;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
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
import org.dromara.common.core.service.DictService;
import org.dromara.utils.TiktExportUtils;
import org.springframework.stereotype.Service;
import org.springframework.core.io.ClassPathResource;
import org.dromara.common.core.service.DeptService;
import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.vo.ThirdUnitsVo;
import org.dromara.domain.vo.TiktTiktJobVo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.bo.TiktTitkFireBo;
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.domain.vo.TiktTitkFireVo;
import org.dromara.domain.TiktTitkFire;
import org.dromara.mapper.TiktTitkFireMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;
import cn.hutool.core.date.DateUtil;

/**
 * 动火安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkFireServiceImpl implements ITiktTitkFireService {

    private final TiktTitkFireMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final IThirdUnitsPersonService thirdUnitsPersonService;
    private final ITiktTiktGasAnalysisService gasAnalysisService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final DictService dictService;

    /**
     * 查询动火安全作业票
     *
     * @param id 主键
     * @return 动火安全作业票
     */
    @Override
    public TiktTitkFireVo queryById(Long id){
        TiktTitkFireVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询动火安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 动火安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkFireVo> queryPageList(TiktTitkFireBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkFire> lqw = buildQueryWrapper(bo);
        Page<TiktTitkFireVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的动火安全作业票列表
     *
     * @param bo 查询条件
     * @return 动火安全作业票列表
     */
    @Override
    public List<TiktTitkFireVo> queryList(TiktTitkFireBo bo) {
        LambdaQueryWrapper<TiktTitkFire> lqw = buildQueryWrapper(bo);
        List<TiktTitkFireVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkFireVo vo) {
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
        // 6. 填充部门名称
        if (vo.getDeptId() != null) {
            vo.setDeptName(deptService.selectDeptNameByIds(vo.getDeptId().toString()));
        }
    }

    private LambdaQueryWrapper<TiktTitkFire> buildQueryWrapper(TiktTitkFireBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkFire> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkFire::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkFire::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkFire::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkFire::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkFire::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkFire::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkFire::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkFire::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkFire::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkFire::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkFire::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkFire::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkFire::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkFire::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkFire::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkFire::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkFire::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkFire::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkFire::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkFire::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkFire::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkFire::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkFire::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkFire::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkFire::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkFire::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkFire::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkFire::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkFire::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkFire::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkFire::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkFire::getCancelledCause, bo.getCancelledCause());
        lqw.eq(StringUtils.isNotBlank(bo.getFirePart()), TiktTitkFire::getFirePart, bo.getFirePart());
        lqw.eq(bo.getFireMode() != null, TiktTitkFire::getFireMode, bo.getFireMode());
        lqw.eq(bo.getFireLevel() != null, TiktTitkFire::getFireLevel, bo.getFireLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkFire::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkFire::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkFire::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkFire::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkFire::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkFire::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkFire::getAcceptTime, bo.getAcceptTime());
        lqw.eq(bo.getDeptId() != null, TiktTitkFire::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkFire::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增动火安全作业票
     *
     * @param bo 动火安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkFireBo bo) {
        TiktTitkFire add = MapstructUtils.convert(bo, TiktTitkFire.class);
        // 基于数据库查询生成作业票编号: DHZY + yyyyMMdd + 2位流水号
        String dateStr = DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "DHZY" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkFire lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkFire>()
            .likeRight(TiktTitkFire::getTicketNo, prefix)
            .orderByDesc(TiktTitkFire::getTicketNo)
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
     * 修改动火安全作业票
     *
     * @param bo 动火安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkFireBo bo) {
        TiktTitkFire update = MapstructUtils.convert(bo, TiktTitkFire.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkFire entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除动火安全作业票信息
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
     * 导出动火安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询动火作业票数据（已填充关联字段）
            TiktTitkFireVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("动火安全作业票不存在，id=" + id);
            }

            // 2. 查询气体分析数据
            TiktTiktGasAnalysisBo gasBo = new TiktTiktGasAnalysisBo();
            gasBo.setTicketId(id);
            List<TiktTiktGasAnalysisVo> gasList = gasAnalysisService.queryList(gasBo);

            // 3. 查询安全措施数据
            TiktTiktSafeMeasureBo measureBo = new TiktTiktSafeMeasureBo();
            measureBo.setTicketId(id);
            List<TiktTiktSafeMeasureVo> measureList = safeMeasureService.queryList(measureBo);

            // 4. 查询审批记录
            TiktTiktApprovalRecordBo approvalBo = new TiktTiktApprovalRecordBo();
            approvalBo.setTicketId(id);
            List<TiktTiktApprovalRecordVo> approvalList = approvalRecordService.queryList(approvalBo);

            // 5. 构建模板数据Map
            Map<String, Object> data = buildTemplateData(vo, gasList, measureList, approvalList);

            // 6. 加载模板并生成文档
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/动火作业.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("analysis", policy)
                .bind("approval", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);
            // 7. 设置响应头并输出
            String fileName = URLEncoder.encode("动火安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出动火安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkFireVo vo,
                                                   List<TiktTiktGasAnalysisVo> gasList,
                                                   List<TiktTiktSafeMeasureVo> measureList,
                                                   List<TiktTiktApprovalRecordVo> approvalList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));
        data.put("workContent", StringUtils.defaultString(vo.getWorkContent()));
        data.put("workLocation", StringUtils.defaultString(vo.getWorkLocation()));
        data.put("firePart", StringUtils.defaultString(vo.getFirePart()));
        data.put("measureEditor", StringUtils.defaultString(vo.getMeasureEditor()));
        // 风险辨识、防护用品使用字典服务
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));
        data.put("fhyp", dictService.getDictLabel("tikt_tike_job_fhyp", vo.getFhyp()));

        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));
        data.put("safeDisclosure", StringUtils.defaultString(vo.getSafeDisclosure()));
        data.put("receivePerson", StringUtils.defaultString(vo.getReceivePerson()));
        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("workDepartment", StringUtils.defaultString(vo.getWorkDepartment()));
        data.put("workChargeSign", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("workerNames", vo.getWorkerName());

        // 2. 动火级别文本 (使用字典服务)
        data.put("fireLevelText", dictService.getDictLabel("tikt_titk_fire_fire_level", String.valueOf(vo.getFireLevel())));

        // 3. 动火方式文本 (使用字典服务)
        data.put("fireModeText", dictService.getDictLabel("tikt_titk_fire_fire_mode", String.valueOf(vo.getFireMode())));

        // 4. 气体分析列表
        data.put("analysis", TiktExportUtils.buildAnalysisRows(gasList, dictService));

        // 5. 安全措施列表
        data.put("measure", TiktExportUtils.buildMeasureRows(measureList));

        // 6. 审批记录
        data.put("approval", TiktExportUtils.buildApprovalRows(approvalList));

        return data;
    }


}
