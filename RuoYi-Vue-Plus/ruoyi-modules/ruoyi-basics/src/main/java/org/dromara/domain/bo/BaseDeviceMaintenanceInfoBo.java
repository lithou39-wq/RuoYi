package org.dromara.domain.bo;

import org.dromara.domain.BaseDeviceMaintenanceInfo;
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
 * 装置大检修备案信息业务对象 base_device_maintenance_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDeviceMaintenanceInfo.class, reverseConvertGenerate = false)
public class BaseDeviceMaintenanceInfoBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 装置id
     */
    @NotNull(message = "装置id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long productionFacilityId;

    /**
     * 装置编号
     */
    @NotBlank(message = "装置编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productionFacilityCode;

    /**
     * 装置名称
     */
    @NotBlank(message = "装置名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productionFacilityName;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 装置责任人
     */
    @NotBlank(message = "装置责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deviceOwner;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deviceOwnerTelephone;

    /**
     * 检修名称
     */
    @NotBlank(message = "检修名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String maintenanceName;

    /**
     * 检修内容
     */
    @NotBlank(message = "检修内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String maintenanceContent;

    /**
     * 大检修开始时间
     */
    @NotNull(message = "大检修开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date maintenanceStartTime;

    /**
     * 大检修计划结束时间
     */
    @NotNull(message = "大检修计划结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date maintenanceExpireTime;

    /**
     * 大检修实际结束时间
     */
    @NotNull(message = "大检修实际结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date maintenanceEndTime;

    /**
     * 大检修责任人
     */
    @NotBlank(message = "大检修责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String maintenanceResponsiblePerson;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactInformation;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @NotNull(message = "是否摘除联锁：0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long whetherRemove;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @NotNull(message = "当前状态1=进行中,2=已完成不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long operationStatus;

    /**
     * 应急预案文件
     */
    private String emergencyFile;

    /**
     * 大检修方案
     */
    @NotBlank(message = "大检修方案不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planFile;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
