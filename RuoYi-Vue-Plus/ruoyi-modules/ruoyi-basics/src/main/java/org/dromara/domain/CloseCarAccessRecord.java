package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 车辆通行记录对象 close_car_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("close_car_access_record")
public class CloseCarAccessRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 卡口名称
     */
    private String barriergateName;

    /**
     * 车辆名称
     */
    private String carNo;

    /**
     * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
     */
    private Long carType;

    /**
     * 车辆颜色
     */
    private String carColor;

    /**
     * 进出类型1=进2出
     */
    private Long inOrOut;

    /**
     * 进出时间
     */
    private Date time;

    /**
     * 进出图片
     */
    private String pic;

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
