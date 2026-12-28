package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnits;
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
 * 第三方单位业务对象 third_units
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnits.class, reverseConvertGenerate = false)
public class ThirdUnitsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位编码
     */
    @NotBlank(message = "第三方单位编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unitCode;

    /**
     * 第三方单位名称
     */
    @NotBlank(message = "第三方单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unitName;

    /**
     * 统一社会信用代码
     */
    @NotBlank(message = "统一社会信用代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reportUnitCreditIdentifier;

    /**
     * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
     */
    @NotNull(message = "第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unitType;

    /**
     * 第三方单位负责人
     */
    @NotBlank(message = "第三方单位负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdPartyUnitLeader;

    /**
     * 单位负责人联系方式
     */
    @NotBlank(message = "单位负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdPartyUnitLeaderTel;

    /**
     * 第三方单位地址
     */
    @NotBlank(message = "第三方单位地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unitAddress;

    /**
     * 状态：0=正常3=已拉黑
     */
    @NotNull(message = "状态：0=正常3=已拉黑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unitStatus;

    /**
     * 行政区划编码
     */
    @NotBlank(message = "行政区划编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String administrativeDivisionCode;

    /**
     * 黑名单原因
     */
    private String blacklistReason;

    /**
     * 服务期限起
     */
    @NotNull(message = "服务期限起不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startingServicePeriod;

    /**
     * 服务期限止
     */
    @NotNull(message = "服务期限止不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date servicePeriodLimit;

    /**
     * 法人
     */
    @NotBlank(message = "法人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String legalPerson;

    /**
     * 所属部门
     */
    @NotNull(message = "所属部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
