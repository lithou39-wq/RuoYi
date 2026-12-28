package org.dromara.domain.bo;

import org.dromara.domain.CloseCarAccessRecord;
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
 * 车辆通行记录业务对象 close_car_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CloseCarAccessRecord.class, reverseConvertGenerate = false)
public class CloseCarAccessRecordBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 卡口名称
     */
    @NotBlank(message = "卡口名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String barriergateName;

    /**
     * 车辆名称
     */
    @NotBlank(message = "车辆名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String carNo;

    /**
     * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
     */
    @NotNull(message = "车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long carType;

    /**
     * 车辆颜色
     */
    @NotBlank(message = "车辆颜色不能为空", groups = { AddGroup.class, EditGroup.class })
    private String carColor;

    /**
     * 进出类型1=进2出
     */
    @NotNull(message = "进出类型1=进2出不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inOrOut;

    /**
     * 进出时间
     */
    @NotNull(message = "进出时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date time;

    /**
     * 进出图片
     */
    @NotBlank(message = "进出图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pic;



    /**
     * 租户编号
     */
    private String tenantId;
}
