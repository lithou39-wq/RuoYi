package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 装卸台信息对象 base_loading_platform
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_loading_platform")
public class BaseLoadingPlatform extends TenantEntity {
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
     * 装卸台名称
     */
    private String loadingPlatformName;

    /**
     * 装卸台编码
     */
    private String loadingPlatformCode;

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
     */
    private Long storeType;

    /**
     * 投产日期
     */
    private Date startDate;

    /**
     * 建设日期
     */
    private Date buildDate;

    /**
     * 装卸物质名称
     */
    private String casName;

    /**
     * CAS 号
     */
    private String casNo;

    /**
     * 所在位置
     */
    private String address;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 使用状态0=停用1=在用
     */
    private Long runningStatus;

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
