package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公用工程仪信息对象 utilities_instrument
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("utilities_instrument")
public class UtilitiesInstrument extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 设备编号
     */
    private String equipmentCode;

    /**
     * 仪表名称
     */
    private String instrumentName;

    /**
     * 仪表编号
     */
    private String instrumentCode;

    /**
     * 仪表位置
     */
    private String instrumentLocation;

    /**
     * 安装时间
     */
    private Date instrumentDate;

    /**
     * 仪表状态1=启用0=停用
     */
    private Long instrumentStatus;

    /**
     * 仪表品牌
     */
    private String instrumentBrand;

    /**
     * 仪表型号
     */
    private String instrumentModel;

    /**
     * 坐标点
     */
    private String geo;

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
