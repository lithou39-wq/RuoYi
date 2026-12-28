package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 受限空间器具记录对象 tikt_tikt_space_equipment_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tikt_tikt_space_equipment_record")
public class TiktTiktSpaceEquipmentRecord extends TenantEntity {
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
     * 关联的特殊作业基础信息id
     */
    private Long ticketid;

    /**
     * 工器具进入时间
     */
    private Date enterTime;

    /**
     * 工器具出来时间
     */
    private Date outTime;

    /**
     * 工器具名称
     */
    private String toolsName;

    /**
     * 工器具数量
     */
    private Long number;

    /**
     * 确认人签字
     */
    private String confirmerSign;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
//    @TableLogic
    private Long delFlag;


}
