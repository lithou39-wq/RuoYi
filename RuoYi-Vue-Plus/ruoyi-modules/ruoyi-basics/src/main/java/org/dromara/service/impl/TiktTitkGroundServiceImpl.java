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
import org.dromara.domain.bo.TiktTitkGroundBo;
import org.dromara.domain.vo.TiktTitkGroundVo;
import org.dromara.domain.TiktTitkGround;
import org.dromara.mapper.TiktTitkGroundMapper;
import org.dromara.service.ITiktTitkGroundService;
import org.dromara.common.core.service.DictService;
import org.dromara.common.core.service.OssService;
import org.dromara.utils.TiktExportUtils;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.service.ITiktTiktSafeMeasureService;
import org.dromara.service.ITiktTiktApprovalRecordService;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.policy.HackLoopTableRenderPolicy;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.ClassPathResource;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 动土安全作业票Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTitkGroundServiceImpl implements ITiktTitkGroundService {

    private final TiktTitkGroundMapper baseMapper;
    private final ITiktTiktJobService tiktTiktJobService;
    private final DeptService deptService;
    private final IBasePersonRecordService basePersonRecordService;
    private final IThirdUnitsService thirdUnitsService;
    private final ITiktTiktSafeMeasureService safeMeasureService;
    private final ITiktTiktApprovalRecordService approvalRecordService;
    private final DictService dictService;
    private final OssService ossService;

    /**
     * 查询动土安全作业票
     *
     * @param id 主键
     * @return 动土安全作业票
     */
    @Override
    public TiktTitkGroundVo queryById(Long id){
        TiktTitkGroundVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询动土安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 动土安全作业票分页列表
     */
    @Override
    public TableDataInfo<TiktTitkGroundVo> queryPageList(TiktTitkGroundBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTitkGround> lqw = buildQueryWrapper(bo);
        Page<TiktTitkGroundVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的动土安全作业票列表
     *
     * @param bo 查询条件
     * @return 动土安全作业票列表
     */
    @Override
    public List<TiktTitkGroundVo> queryList(TiktTitkGroundBo bo) {
        LambdaQueryWrapper<TiktTitkGround> lqw = buildQueryWrapper(bo);
        List<TiktTitkGroundVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    private void fillExtraFields(TiktTitkGroundVo vo) {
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

    private LambdaQueryWrapper<TiktTitkGround> buildQueryWrapper(TiktTitkGroundBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTitkGround> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTitkGround::getId);
        lqw.eq(bo.getJobId() != null, TiktTitkGround::getJobId, bo.getJobId());
        lqw.eq(StringUtils.isNotBlank(bo.getTicketNo()), TiktTitkGround::getTicketNo, bo.getTicketNo());
        lqw.eq(bo.getApplicantDeptId() != null, TiktTitkGround::getApplicantDeptId, bo.getApplicantDeptId());
        lqw.eq(bo.getApplicantPersonId() != null, TiktTitkGround::getApplicantPersonId, bo.getApplicantPersonId());
        lqw.eq(bo.getApplicantDate() != null, TiktTitkGround::getApplicantDate, bo.getApplicantDate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkLocation()), TiktTitkGround::getWorkLocation, bo.getWorkLocation());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkContent()), TiktTitkGround::getWorkContent, bo.getWorkContent());
        lqw.eq(bo.getIssueTime() != null, TiktTitkGround::getIssueTime, bo.getIssueTime());
        lqw.eq(bo.getStartTime() != null, TiktTitkGround::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, TiktTitkGround::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRiskResult()), TiktTitkGround::getRiskResult, bo.getRiskResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFhyp()), TiktTitkGround::getFhyp, bo.getFhyp());
        lqw.eq(StringUtils.isNotBlank(bo.getVideoCode()), TiktTitkGround::getVideoCode, bo.getVideoCode());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), TiktTitkGround::getGeo, bo.getGeo());
        lqw.eq(bo.getSupervisorId() != null, TiktTitkGround::getSupervisorId, bo.getSupervisorId());
        lqw.eq(StringUtils.isNotBlank(bo.getSupervisorCertificate()), TiktTitkGround::getSupervisorCertificate, bo.getSupervisorCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCharge()), TiktTitkGround::getWorkCharge, bo.getWorkCharge());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeCertificate()), TiktTitkGround::getWorkChargeCertificate, bo.getWorkChargeCertificate());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkChargeTel()), TiktTitkGround::getWorkChargeTel, bo.getWorkChargeTel());
        lqw.eq(bo.getIsContractorWork() != null, TiktTitkGround::getIsContractorWork, bo.getIsContractorWork());
        lqw.eq(bo.getWorkDepartmentId() != null, TiktTitkGround::getWorkDepartmentId, bo.getWorkDepartmentId());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkDepartment()), TiktTitkGround::getWorkDepartment, bo.getWorkDepartment());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkCreditCode()), TiktTitkGround::getWorkCreditCode, bo.getWorkCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkerIds()), TiktTitkGround::getWorkerIds, bo.getWorkerIds());
        lqw.like(StringUtils.isNotBlank(bo.getWorkerName()), TiktTitkGround::getWorkerName, bo.getWorkerName());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherTicketNos()), TiktTitkGround::getOtherTicketNos, bo.getOtherTicketNos());
        lqw.eq(bo.getTicketStatus() != null, TiktTitkGround::getTicketStatus, bo.getTicketStatus());
        lqw.eq(bo.getIsChanged() != null, TiktTitkGround::getIsChanged, bo.getIsChanged());
        lqw.eq(StringUtils.isNotBlank(bo.getChangedCause()), TiktTitkGround::getChangedCause, bo.getChangedCause());
        lqw.eq(bo.getIsCancelled() != null, TiktTitkGround::getIsCancelled, bo.getIsCancelled());
        lqw.eq(StringUtils.isNotBlank(bo.getCancelledCause()), TiktTitkGround::getCancelledCause, bo.getCancelledCause());
        lqw.eq(StringUtils.isNotBlank(bo.getGroundScope()), TiktTitkGround::getGroundScope, bo.getGroundScope());
        lqw.eq(StringUtils.isNotBlank(bo.getGroundMode()), TiktTitkGround::getGroundMode, bo.getGroundMode());
        lqw.eq(StringUtils.isNotBlank(bo.getGroundPic()), TiktTitkGround::getGroundPic, bo.getGroundPic());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeDisclosure()), TiktTitkGround::getSafeDisclosure, bo.getSafeDisclosure());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePerson()), TiktTitkGround::getReceivePerson, bo.getReceivePerson());
        lqw.eq(StringUtils.isNotBlank(bo.getMeasureEditor()), TiktTitkGround::getMeasureEditor, bo.getMeasureEditor());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPerson()), TiktTitkGround::getAcceptPerson, bo.getAcceptPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptPersonSign()), TiktTitkGround::getAcceptPersonSign, bo.getAcceptPersonSign());
        lqw.eq(StringUtils.isNotBlank(bo.getAcceptOpinion()), TiktTitkGround::getAcceptOpinion, bo.getAcceptOpinion());
        lqw.eq(bo.getAcceptTime() != null, TiktTitkGround::getAcceptTime, bo.getAcceptTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTitkGround::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增动土安全作业票
     *
     * @param bo 动土安全作业票
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTitkGroundBo bo) {
        TiktTitkGround add = MapstructUtils.convert(bo, TiktTitkGround.class);
        // 基于数据库查询生成作业票编号: DTZY + yyyyMMdd + 2位流水号
        String dateStr = cn.hutool.core.date.DateUtil.format(new Date(), "yyyyMMdd");
        String prefix = "DTZY" + dateStr;

        // 查询当天产生的最大编号
        TiktTitkGround lastTicket = baseMapper.selectOne(new LambdaQueryWrapper<TiktTitkGround>()
            .likeRight(TiktTitkGround::getTicketNo, prefix)
            .orderByDesc(TiktTitkGround::getTicketNo)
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
     * 修改动土安全作业票
     *
     * @param bo 动土安全作业票
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTitkGroundBo bo) {
        TiktTitkGround update = MapstructUtils.convert(bo, TiktTitkGround.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTitkGround entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除动土安全作业票信息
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
     * 导出动土安全作业票Word文档
     */
    @Override
    public void exportWord(Long id, HttpServletResponse response) {
        try {
            // 1. 查询动土作业票数据（已填充关联字段）
            TiktTitkGroundVo vo = queryById(id);
            if (vo == null) {
                throw new RuntimeException("动土安全作业票不存在，id=" + id);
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
            ClassPathResource templateResource = new ClassPathResource("tiktTemplate/动土作业.docx");
            InputStream templateInputStream = templateResource.getInputStream();
            HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
            Configure configure = Configure.builder()
                .bind("measure", policy)
                .bind("approval", policy)
                .build();
            XWPFTemplate template = XWPFTemplate.compile(templateInputStream, configure).render(data);

            // 6. 设置响应头并输出
            String fileName = URLEncoder.encode("动土安全作业票_" + vo.getTicketNo() + ".docx", StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
            response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            template.writeAndClose(response.getOutputStream());
        } catch (IOException e) {
            log.error("导出动土安全作业票Word失败", e);
            throw new RuntimeException("导出Word文档失败", e);
        }
    }

    /**
     * 构建模板数据
     */
    private Map<String, Object> buildTemplateData(TiktTitkGroundVo vo,
                                                  List<TiktTiktSafeMeasureVo> measureList,
                                                  List<TiktTiktApprovalRecordVo> approvalList) {
        Map<String, Object> data = new HashMap<>();

        // 1. 基本信息
        data.put("ticketNo", StringUtils.defaultString(vo.getTicketNo()));
        data.put("applicantDeptName", StringUtils.defaultString(vo.getApplicantDeptName()));
        data.put("applicantDate", TiktExportUtils.formatDateTime(vo.getApplicantDate()));
        data.put("workDepartment", StringUtils.defaultString(vo.getWorkDepartment()));
        data.put("workLocation", StringUtils.defaultString(vo.getWorkLocation()));
        data.put("workContent", StringUtils.defaultString(vo.getWorkContent()));
        data.put("supervisorName", StringUtils.defaultString(vo.getSupervisorName()));
        data.put("workCharge", StringUtils.defaultString(vo.getWorkCharge()));
        data.put("relatedTickets", StringUtils.defaultString(vo.getOtherTicketNos()));
        data.put("groundScope", StringUtils.defaultString(vo.getGroundScope()));
        data.put("groundMode", StringUtils.defaultString(vo.getGroundMode()));

        // 动土简图 (ossId)
        String picUrl = ossService.selectUrlByIds(vo.getGroundPic());
        data.put("groundPic", TiktExportUtils.buildPictureFromUrl(picUrl, 100, 100));

        // 编制人签字 (base64)
        data.put("workSign", TiktExportUtils.buildMergedSignPicture(vo.getWorkSign()));
        data.put("workSignDate", TiktExportUtils.formatDateTime(vo.getWorkSignDate()));

        // 风险辨识结果 (字典)
        data.put("riskResult", dictService.getDictLabel("tikt_tike_job_risk_result", vo.getRiskResult()));

        data.put("startTime", TiktExportUtils.formatDateTime(vo.getStartTime()));
        data.put("endTime", TiktExportUtils.formatDateTime(vo.getEndTime()));

        // 2. 安全措施列表
        data.put("measure", TiktExportUtils.buildMeasureRows(measureList));
        data.put("measureEditor", StringUtils.defaultString(vo.getMeasureEditor()));

        // 3. 安全交底
        data.put("safeDisclosure", StringUtils.defaultString(vo.getSafeDisclosure()));
        data.put("receivePerson", StringUtils.defaultString(vo.getReceivePerson()));

        // 4. 审批记录
        data.put("approval", TiktExportUtils.buildApprovalRows(approvalList));

        return data;
    }
}
