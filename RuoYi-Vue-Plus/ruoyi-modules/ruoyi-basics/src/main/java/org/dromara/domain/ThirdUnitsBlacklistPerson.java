package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 黑名单管理-人员对象 third_units_blacklist_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_blacklist_person")
public class ThirdUnitsBlacklistPerson extends TenantEntity {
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
     * 拉黑原因
     */
    private String blackCause;

    /**
     * 第三方单位ID
     */
    private Long thirdUnitId;

    /**
     * 第三方单位编码
     */
    private String thirdUnitCode;

    /**
     * 第三方单位人员ID
     */
    private Long thirdUnitPersonId;

    /**
     * 黑名单开始日期
     */
    private Date blackListStart;

    /**
     * 黑名单结束日期
     */
    private Date blackListEnd;

    /**
     * 黑名单状态：1=正常2=已拉黑
     */
    private Long blackStatus;

    /**
     * 到期恢复
     */
    private String expirationRecovery;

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
