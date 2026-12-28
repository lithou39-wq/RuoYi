package org.dromara.domain.bo;

import org.dromara.domain.PrevDangerInvestigation;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 隐患信息数据业务对象 prev_danger_investigation
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevDangerInvestigation.class, reverseConvertGenerate = false)
public class PrevDangerInvestigationBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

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
    @NotBlank(message = "隐患名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dangerName;

    /**
     * 隐患等级：0=一般隐患1=重大隐患
     */
    @NotNull(message = "隐患等级：0=一般隐患1=重大隐患不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerLevel;

    /**
     * 隐患来源：1 = 日常排查；2 = 综合性排查；3 = 专业性排查；4 = 季节性排查；5 = 重点时段及节假日前排查；6 = 事故类比排查；7 = 复产复工前排查；8 = 外聘专家诊断式排查；9 = 管控措施实效；10 = 其他
     */
    @NotNull(message = "隐患来源：1 = 日常排查；2 = 综合性排查；3 = 专业性排查；4 = 季节性排查；5 = 重点时段及节假日前排查；6 = 事故类比排查；7 = 复产复工前排查；8 = 外聘专家诊断式排查；9 = 管控措施实效；10 = 其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerSrc;

    /**
     * 治理类型：0=即查即改；1=限期整改
     */
    @NotNull(message = "治理类型：0=即查即改；1=限期整改不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerManageType;

    /**
     * 隐患描述
     */
    @NotBlank(message = "隐患描述不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "隐患治理期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date dangerManageDeadline;

    /**
     * 隐患状态：0 = 整改中；1 = 待验收；9 = 已验收
     */
    private Long dangerState;

    /**
     * 隐患类型：1 = 安全；2 = 工艺；3 = 电气；4 = 仪表；5 = 消防；6 = 总图；7 = 设备；8 = 其他
     */
    @NotNull(message = "隐患类型：1 = 安全；2 = 工艺；3 = 电气；4 = 仪表；5 = 消防；6 = 总图；7 = 设备；8 = 其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardDangerType;

    /**
     * 隐患类别：0 = 其他隐患；1 = 主要负责人登记隐患；2 = 技术负责人登记隐患；3 = 操作负责人登记隐患
     */
    @NotNull(message = "隐患类别：0 = 其他隐患；1 = 主要负责人登记隐患；2 = 技术负责人登记隐患；3 = 操作负责人登记隐患 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardCategory;

    /**
     * 登记人ID
     */
    private Long registrantId;

    /**
     * 登记人
     */
    @NotBlank(message = "登记人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String registrant;

    /**
     * 登记时间
     */
    @NotNull(message = "登记时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date registTime;

    /**
     * 整改责任人ID
     */
    private Long liablePersonId;

    /**
     * 整改责任人人
     */
    @NotBlank(message = "整改责任人人不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "隐患照片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dangerPic;

    /**
     * 整改后照片
     */
    private String dangerRectPic;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 位置信息
     */
    private String geo;

    /**
     * 是否超期
     */
    private Boolean isOverdue;

}
