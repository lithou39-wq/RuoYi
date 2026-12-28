package org.dromara.domain.bo;

import org.dromara.domain.PlsPersonLocation;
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
 * 人员实时定位数据业务对象 pls_person_location
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PlsPersonLocation.class, reverseConvertGenerate = false)
public class PlsPersonLocationBo extends BaseEntity {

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
     * 采集时间
     */
    @NotNull(message = "采集时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date time;

    /**
     * 楼层
     */
    private Long floorNo;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 海拔(米)
     */
    private Long altitude;

    /**
     * 速度(m/s)
     */
    private Long speed;

    /**
     * 方向,正北 0,正东 90,正南180,正西270,范围
     */
    private String direction;



    /**
     * 租户编号
     */
    private String tenantId;
}
