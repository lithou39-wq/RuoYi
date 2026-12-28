package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方单位服务记录登记对象 third_units_service_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_service_record")
public class ThirdUnitsServiceRecord extends TenantEntity {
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
     * 第三方项目
     */
    private Long thirdUnitProjectId;

    /**
     * 第三方单位
     */
    private Long thirdUnitId;

    /**
     * 服务名称
     */
    private String serviceName;

    /**
     * 服务内容
     */
    private String serviceContent;

    /**
     * 服务开始时间
     */
    private Date serviceStartDate;

    /**
     * 服务结束时间
     */
    private Date serviceEndDate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 服务附件
     */
    private String attachment;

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
