package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 装置开停车管理对象 base_device_start_stop_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_device_start_stop_info")
public class BaseDeviceStartStopInfo extends TenantEntity {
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
     * 开停车类型：0=停车1=开车
     */
    private Long startStopType;

    /**
     * 当前状态1=进行中,2=已完成
     */
    private Long operationStatus;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 计划完成时间
     */
    private Date expireTime;

    /**
     * 实际完成时间
     */
    private Date endTime;

    /**
     * 是否摘除联锁：0=否1=是
     */
    private Long whetherRemove;

    /**
     * 责任人
     */
    private String responsiblePerson;

    /**
     * 联系方式
     */
    private String contactInformation;

    /**
     * 绑定应急预案[附件]
     */
    private String emergencyFile;

    /**
     * 备案资料[附件]
     */
    private String recordName;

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
