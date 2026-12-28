package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方单位对象 third_units
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units")
public class ThirdUnits extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 第三方单位编码
     */
    private String unitCode;

    /**
     * 第三方单位名称
     */
    private String unitName;

    /**
     * 统一社会信用代码
     */
    private String reportUnitCreditIdentifier;

    /**
     * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
     */
    private Long unitType;

    /**
     * 第三方单位负责人
     */
    private String thirdPartyUnitLeader;

    /**
     * 单位负责人联系方式
     */
    private String thirdPartyUnitLeaderTel;

    /**
     * 第三方单位地址
     */
    private String unitAddress;

    /**
     * 状态：0=正常3=已拉黑
     */
    private Long unitStatus;

    /**
     * 行政区划编码
     */
    private String administrativeDivisionCode;

    /**
     * 黑名单原因
     */
    private String blacklistReason;

    /**
     * 服务期限起
     */
    private Date startingServicePeriod;

    /**
     * 服务期限止
     */
    private Date servicePeriodLimit;

    /**
     * 法人
     */
    private String legalPerson;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
