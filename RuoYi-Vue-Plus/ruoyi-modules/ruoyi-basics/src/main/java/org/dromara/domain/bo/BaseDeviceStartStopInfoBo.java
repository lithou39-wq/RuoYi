package org.dromara.domain.bo;

import org.dromara.domain.BaseDeviceStartStopInfo;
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
 * 装置开停车管理业务对象 base_device_start_stop_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDeviceStartStopInfo.class, reverseConvertGenerate = false)
public class BaseDeviceStartStopInfoBo extends BaseEntity {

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
     * 开停车类型：0=停车1=开车
     */
    @NotNull(message = "开停车类型：0=停车1=开车不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long startStopType;

    /**
     * 当前状态1=进行中,2=已完成
     */
    @NotNull(message = "当前状态1=进行中,2=已完成不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long operationStatus;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 计划完成时间
     */
    @NotNull(message = "计划完成时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date expireTime;

    /**
     * 实际完成时间
     */
    private Date endTime;

    /**
     * 是否摘除联锁：0=否1=是
     */
    @NotNull(message = "是否摘除联锁：0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long whetherRemove;

    /**
     * 责任人
     */
    @NotBlank(message = "责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String responsiblePerson;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactInformation;

    /**
     * 绑定应急预案[附件]
     */
    private String emergencyFile;

    /**
     * 备案资料[附件]
     */
    @NotBlank(message = "备案资料[附件]不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordName;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
