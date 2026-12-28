package org.dromara.domain.bo;

import org.dromara.domain.PlsPersonAlarm;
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
 * 人员报警数据业务对象 pls_person_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsPersonAlarm.class, reverseConvertGenerate = false)
public class PlsPersonAlarmBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 区域id
     */
    private Long zoneId;

    /**
     * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
     */
    @NotNull(message = "报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmType;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @NotNull(message = "人员类型1=企业人员2=承包商3=访客不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personType;

    /**
     * 人员ID
     */
    @NotNull(message = "人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personId;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 报警时间
     */
    @NotNull(message = "报警时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date alarmTime;

    /**
     * 销警时间
     */
    private Date dispelTime;

    /**
     * 报警描述
     */
    @NotBlank(message = "报警描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String describe;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
