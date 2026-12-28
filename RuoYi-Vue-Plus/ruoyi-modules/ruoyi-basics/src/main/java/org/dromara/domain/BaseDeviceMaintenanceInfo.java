package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 装置大检修备案信息对象 base_device_maintenance_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_device_maintenance_info")
public class BaseDeviceMaintenanceInfo extends TenantEntity {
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
     * 装置id
     */
    private Long productionFacilityId;

    /**
     * 装置编号
     */
    private String productionFacilityCode;

    /**
     * 装置名称
     */
    private String productionFacilityName;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 装置责任人
     */
    private String deviceOwner;

    /**
     * 联系方式
     */
    private String deviceOwnerTelephone;

    /**
     * 检修名称
     */
    private String maintenanceName;

    /**
     * 检修内容
     */
    private String maintenanceContent;

    /**
     * 大检修开始时间
     */
    private Date maintenanceStartTime;

    /**
     * 大检修计划结束时间
     */
    private Date maintenanceExpireTime;

    /**
     * 大检修实际结束时间
     */
    private Date maintenanceEndTime;

    /**
     * 大检修责任人
     */
    private String maintenanceResponsiblePerson;

    /**
     * 联系方式
     */
    private String contactInformation;

    /**
     * 是否摘除联锁：0=否1=是
     */
    private Long whetherRemove;

    /**
     * 当前状态1=进行中,2=已完成
     */
    private Long operationStatus;

    /**
     * 应急预案文件
     */
    private String emergencyFile;

    /**
     * 大检修方案
     */
    private String planFile;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
