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
import org.dromara.domain.bo.TiktTitkBlindBo;
import org.dromara.domain.vo.TiktTitkBlindVo;
import org.dromara.domain.TiktTitkBlind;
import org.dromara.mapper.TiktTitkBlindMapper;
import org.dromara.service.*;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.service.OssService;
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
 * 盲板抽堵安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkBlindServiceImpl implements ITiktTitkBlindService {

    private final TiktTitkBlindMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final DictService dictService;
    private final OssService ossService;

    /**
     * 查询盲板抽堵安全作业票
     *
     * @param id 主键
     * @return 盲板抽堵安全作业票
     */
    @Override
    public TiktTitkBlindVo queryById(Long id){
        TiktTitkBlindVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询盲板抽堵安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 盲板抽堵安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkBlindVo> queryPageList(TiktTitkBlindBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkBlind> lqw = buildQueryWrapper(bo);
        Page<TiktTitkBlindVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的盲板抽堵安全作业票列表
     *
     * @param bo 查询条件
     * @return 盲板抽堵安全作业票列表
     */
    @Override
    public List<TiktTitkBlindVo> queryList(TiktTitkBlindBo bo) {
        LambdaQueryWrapper<TiktTitkBlind> lqw = buildQueryWrapper(bo);
        List<TiktTitkBlindVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkBlindVo vo) {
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

    private LambdaQueryWrapper<TiktTitkBlind> buildQueryWrapper(TiktTitkBlindBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkBlind> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkBlind::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkBlind::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkBlind::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkBlind::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkBlind::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkBlind::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkBlind::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkBlind::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkBlind::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkBlind::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkBlind::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkBlind::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkBlind::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkBlind::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkBlind::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkBlind::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkBlind::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkBlind::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkBlind::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkBlind::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkBlind::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkBlind::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkBlind::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkBlind::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkBlind::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkBlind::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkBlind::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkBlind::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkBlind::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkBlind::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkBlind::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkBlind::getCancelledCause, bo.getCancelledCause());
        lqw.eq(bo.getBlindType() != null, TiktTitkBlind::getBlindType, bo.getBlindType());
        lqw.like(StringUtils.isNotBlank(bo.getPipelineName()), TiktTitkBlind::getPipelineName, bo.getPipelineName());
        lqw.eq(StringUtils.isNotBlank(bo.getMedium()), TiktTitkBlind::getMedium, bo.getMedium());
        lqw.eq(StringUtils.isNotBlank(bo.getTemperature()), TiktTitkBlind::getTemperature, bo.getTemperature());
        lqw.eq(StringUtils.isNotBlank(bo.getPressure()), TiktTitkBlind::getPressure, bo.getPressure());
        lqw.eq(StringUtils.isNotBlank(bo.getMaterial()), TiktTitkBlind::getMaterial, bo.getMaterial());
        lqw.eq(StringUtils.isNotBlank(bo.getFormat()), TiktTitkBlind::getFormat, bo.getFormat());
        lqw.eq(StringUtils.isNotBlank(bo.getBlindNum()), TiktTitkBlind::getBlindNum, bo.getBlindNum());
        lqw.eq(StringUtils.isNotBlank(bo.getPreparedPerson()), TiktTitkBlind::getPreparedPerson, bo.getPreparedPerson());
        lqw.eq(bo.getPreparationTime() != null, TiktTitkBlind::getPreparationTime, bo.getPreparationTime());
        lqw.eq(StringUtils.isNotBlank(bo.getBlindPic()), TiktTitkBlind::getBlindPic, bo.getBlindPic());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkBlind::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkBlind::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkBlind::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkBlind::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkBlind::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkBlind::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkBlind::getAcceptTime, bo.getAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkBlind::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增盲板抽堵安全作业票
     *
     * @param bo 盲板抽堵安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkBlindBo bo) {
        TiktTitkBlind add = MapstructUtils.convert(bo, TiktTitkBlind.class);
        // 基于数据库查询生成作业票编号: MBZY + yyyyMMdd + 2位流水号
        String dateStr = cn.hutool.core.date.DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "MBZY" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkBlind lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkBlind>()
            .likeRight(TiktTitkBlind::getTicketNo, prefix)
            .orderByDesc(TiktTitkBlind::getTicketNo)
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
     * 修改盲板抽堵安全作业票
     *
     * @param bo 盲板抽堵安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkBlindBo bo) {
        TiktTitkBlind update = MapstructUtils.convert(bo, TiktTitkBlind.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkBlind entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除盲板抽堵安全作业票信息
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
     * 导出盲板抽堵安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询作业票数据（已填充关联字段）
            TiktTitkBlindVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("盲板抽堵安全作业票不存在，id=" + id);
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
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/盲板抽堵.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("approval", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);

            // 6. 设置响应头并输出
            String fileName = URLEncoder.encode("盲板抽堵安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出盲板抽堵安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkBlindVo vo,
                                                   List<TiktTiktSafeMeasureVo> measureList,
                                                   List<TiktTiktApprovalRecordVo> approvalList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("workDepartment", StringUtils.defaultString(vo.getWorkDepartment()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));

        data.put("pipelineName", StringUtils.defaultString(vo.getPipelineName()));
        data.put("medium", StringUtils.defaultString(vo.getMedium()));
        data.put("temperature", StringUtils.defaultString(vo.getTemperature()));
        data.put("pressure", StringUtils.defaultString(vo.getPressure()));
        data.put("material", StringUtils.defaultString(vo.getMaterial()));
        data.put("format", StringUtils.defaultString(vo.getFormat()));
        data.put("blindNum", StringUtils.defaultString(vo.getBlindNum()));
        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));

        // 盲板位置图 (OSS ID 转 URL)
        String blindPicUrl = ossService.selectUrlByIds(vo.getBlindPic());
        data.put("blindPic", TiktExportUtils.buildPictureFromUrl(blindPicUrl, 100, 100));

        data.put("preparedPerson", StringUtils.defaultString(vo.getPreparedPerson()));
        data.put("preparationTime", TiktExportUtils.formatDateTime(vo.getPreparationTime()));
        data.put("workCharge", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("workerName", StringUtils.defaultString(vo.getWorkerName()));
        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));
        data.put("workerNames", StringUtils.defaultString(vo.getWorkerName()));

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
