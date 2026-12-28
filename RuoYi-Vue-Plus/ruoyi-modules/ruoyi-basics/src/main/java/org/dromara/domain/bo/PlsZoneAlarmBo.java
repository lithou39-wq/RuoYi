package org.dromara.domain.bo;

import org.dromara.domain.PlsZoneAlarm;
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
 * 区域报警数据业务对象 pls_zone_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsZoneAlarm.class, reverseConvertGenerate = false)
public class PlsZoneAlarmBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 区域ID
     */
    @NotBlank(message = "区域ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zoneId;

    /**
     * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
     */
    @NotNull(message = "报警类型1=超员报警,2=缺员报警,3=缺岗报警不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmType;

    /**
     * 报警时间
     */
    @NotNull(message = "报警时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date time;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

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
     * 租户编号
     */
    private String tenantId;
}
