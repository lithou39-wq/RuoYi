package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员实时定位数据对象 pls_person_location
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pls_person_location")
public class PlsPersonLocation extends TenantEntity {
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
     * 人员ID
     */
    private Long personId;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    private Long personType;

    /**
     * 采集时间
     */
    private Date time;

    /**
     * 楼层
     */
    private Long floorNo;

    /**
     * 坐标点
     */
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
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    private Long delFlag;


}
