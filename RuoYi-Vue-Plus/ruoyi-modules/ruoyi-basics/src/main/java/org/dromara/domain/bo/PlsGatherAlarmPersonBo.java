package org.dromara.domain.bo;

import org.dromara.domain.PlsGatherAlarmPerson;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 聚集报警人员业务对象 pls_gather_alarm_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsGatherAlarmPerson.class, reverseConvertGenerate = false)
public class PlsGatherAlarmPersonBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 人员ID
     */
    @NotNull(message = "人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personId;

    /**
     * 聚集报警ID
     */
    @NotNull(message = "聚集报警ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gatherAlarmId;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @NotNull(message = "人员类型1=企业人员2=承包商3=访客不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long personType;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
