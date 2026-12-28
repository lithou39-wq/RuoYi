package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 隐患信息数据 同步DTO
 */
@Data
public class PrevDangerInvestigationSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 危险源编码
     */
    private String hazardCode;

    /**
     * 重大危险源
     */
    private Long dangerId;

    /**
     * 管控措施 ID
     */
    private Long riskMeasureId;

    /**
     * 隐患排查记录ID
     */
    private Long checkRecordId;

    /**
     * 隐患名称
     */
    @NotBlank(message = "隐患名称不能为空")
    private String dangerName;

    /**
     * 隐患等级：0=一般隐患1=重大隐患
     */
    @NotNull(message = "隐患等级不能为空")
    private Long dangerLevel;

    /**
     * 隐患来源：1 = 日常排查；2 = 综合性排查；3 = 专业性排查；4 = 季节性排查；5 = 重点时段及节假日前排查；6 = 事故类比排查；7 = 复产复工前排查；8 = 外聘专家诊断式排查；9 = 管控措施实效；10 = 其他
     */
    @NotNull(message = "隐患来源不能为空")
    private Long dangerSrc;

    /**
     * 治理类型：0=即查即改；1=限期整改
     */
    @NotNull(message = "治理类型不能为空")
    private Long dangerManageType;

    /**
     * 隐患描述
     */
    @NotBlank(message = "隐患描述不能为空")
    private String dangerDesc;

    /**
     * 隐患产生原因
     */
    private String dangerReason;

    /**
     * 控制措施
     */
    private String controlMeasures;

    /**
     * 资金单位（万元）
     */
    private Long cost;

    /**
     * 隐患治理期限
     */
    @NotNull(message = "隐患治理期限不能为空")
    private Date dangerManageDeadline;

    /**
     * 隐患状态：0 = 整改中；1 = 待验收；9 = 已验收
     */
    private Long dangerState;

    /**
     * 隐患类型：1 = 安全；2 = 工艺；3 = 电气；4 = 仪表；5 = 消防；6 = 总图；7 = 设备；8 = 其他
     */
    @NotNull(message = "隐患类型不能为空")
    private Long hazardDangerType;

    /**
     * 隐患类别：0 = 其他隐患；1 = 主要负责人登记隐患；2 = 技术负责人登记隐患；3 = 操作负责人登记隐患
     */
    @NotNull(message = "隐患类别不能为空")
    private Long hazardCategory;

    /**
     * 登记人ID
     */
    private Long registrantId;

    /**
     * 登记人
     */
    @NotBlank(message = "登记人不能为空")
    private String registrant;

    /**
     * 登记时间
     */
    @NotNull(message = "登记时间不能为空")
    private Date registTime;

    /**
     * 整改责任人ID
     */
    private Long liablePersonId;

    /**
     * 整改责任人人
     */
    @NotBlank(message = "整改责任人人不能为空")
    private String liablePerson;

    /**
     * 验收人ID
     */
    private Long checkAcceptPersonId;

    /**
     * 验收人姓名
     */
    private String checkAcceptPerson;

    /**
     * 验收时间
     */
    private Date checkAcceptTime;

    /**
     * 验收情况
     */
    private String checkAcceptComment;

    /**
     * 隐患照片
     */
    @NotBlank(message = "隐患照片不能为空")
    private String dangerPic;

    /**
     * 整改后照片
     */
    private String dangerRectPic;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空")
    private Long deptId;

}
