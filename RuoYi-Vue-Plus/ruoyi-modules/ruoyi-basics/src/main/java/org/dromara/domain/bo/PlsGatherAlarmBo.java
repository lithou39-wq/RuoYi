package org.dromara.domain.bo;

import org.dromara.domain.PlsGatherAlarm;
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
 * 人员聚集数据业务对象 pls_gather_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsGatherAlarm.class, reverseConvertGenerate = false)
public class PlsGatherAlarmBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 聚集区域名称
     */
    @NotBlank(message = "聚集区域名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String gatherAreaName;

    /**
     * 聚集报警等级1=黄色2=橙色3=红色
     */
    @NotNull(message = "聚集报警等级1=黄色2=橙色3=红色不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gatherLevel;

    /**
     * 聚集报警时间
     */
    private Date time;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
