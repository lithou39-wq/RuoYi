package org.dromara.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.domain.VTikt;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 特殊作业票视图对象 v_tikt
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@AutoMapper(target = VTikt.class)
public class VTiktVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 票证类型 (1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业)
     */
    private Integer ticketType;

    /**
     * 主键
     */
    private Long id;

    /**
     * 作业活动ID
     */
    private Long jobId;

    /**
     * 作业票编号
     */
    private String ticketNo;

    /**
     * 申请部门
     */
    private Long applicantDeptId;

    /**
     * 申请人
     */
    private Long applicantPersonId;

    /**
     * 申请日期
     */
    private Date applicantDate;

    /**
     * 作业地点
     */
    private String workLocation;

    /**
     * 作业内容
     */
    private String workContent;

    /**
     * 签发时间
     */
    private Date issueTime;

    /**
     * 作业开始时间
     */
    private Date startTime;

    /**
     * 作业结束时间
     */
    private Date endTime;

    /**
     * 风险辨识结果
     */
    private String riskResult;

    /**
     * 防护用品
     */
    private String fhyp;

    /**
     * 视频基础信息视频编码
     */
    private String videoCode;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 监护人
     */
    private Long supervisorId;

    /**
     * 监护人证书编号
     */
    private String supervisorCertificate;

    /**
     * 作业负责人
     */
    private String workCharge;

    /**
     * 作业负责人证书编号
     */
    private String workChargeCertificate;

    /**
     * 负责人联系方式
     */
    private String workChargeTel;

    /**
     * 是否承包商作业：1=是0=否
     */
    private Integer isContractorWork;

    /**
     * 施工单位ID
     */
    private Long workDepartmentId;

    /**
     * 作业单位
     */
    private String workDepartment;

    /**
     * 施工单位统一社会信用代码
     */
    private String workCreditCode;

    /**
     * 施工人员ID
     */
    private String workerIds;

    /**
     * 施工人员信息
     */
    private String workerName;

    /**
     * 其它特殊作业作业证编号
     */
    private String otherTicketNos;

    /**
     * 作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销
     */
    private Integer ticketStatus;

    /**
     * 作业是否变更过
     */
    private Integer isChanged;

    /**
     * 作业变更原因
     */
    private String changedCause;

    /**
     * 作业是否取消
     */
    private Integer isCancelled;

    /**
     * 作业作废原因
     */
    private String cancelledCause;

    /**
     * 安全交底人
     */
    private String safeDisclosure;

    /**
     * 接收交底人
     */
    private String receivePerson;

    /**
     * 安全措施编制人
     */
    private String measureEditor;

    /**
     * 验收人
     */
    private String acceptPerson;

    /**
     * 验收签字
     */
    private String acceptPersonSign;

    /**
     * 验收意见
     */
    private String acceptOpinion;

    /**
     * 验收时间
     */
    private Date acceptTime;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    private Integer delFlag;

    // --- 额外补充字段 ---

    /**
     * 作业活动名称
     */
    private String jobName;

    /**
     * 申请部门名称
     */
    private String applicantDeptName;

    /**
     * 申请人姓名
     */
    private String applicantPersonName;

    /**
     * 监护人姓名
     */
    private String supervisorName;

    /**
     * 部门名称
     */
    private String deptName;

    // --- 各型作业票独有字段 ---

    private Integer blindType;
    private String pipelineName;
    private String medium;
    private String temperature;
    private String pressure;
    private String material;
    private String format;
    private String blindNum;
    private String preparedPerson;
    private Date preparationTime;
    private String blindPic;

    private String correlationUnit;
    private String breakerReason;
    private String breakerExplanation;
    private String breakerPic;
    private String workSign;
    private Date workSignDate;

    private String powerAccessPoint;
    private String permissiblePower;
    private String operatingVoltage;
    private String deviceName;
    private String devicePower;
    private String electricUser;

    private String firePart;
    private Integer fireMode;
    private Integer fireLevel;

    private String groundScope;
    private String groundMode;
    private String groundPic;

    private BigDecimal workHigh;
    private Integer highLevel;

    private String slingName;
    private String slingContent;
    private String soren;
    private String director;
    private BigDecimal liftingWeight;
    private Integer liftLevel;

    private String spaceName;
    private String mediumName;


    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
