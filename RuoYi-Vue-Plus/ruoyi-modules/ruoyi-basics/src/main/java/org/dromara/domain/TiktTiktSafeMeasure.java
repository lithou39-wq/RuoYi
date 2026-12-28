package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 安全措施清单对象 tikt_tikt_safe_measure
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tikt_tikt_safe_measure")
public class TiktTiktSafeMeasure extends TenantEntity {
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
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 安全措施编码
     */
    private Long safeMeasureCode;

    /**
     * 安全措施内容
     */
    private String safeMeasureContent;

    /**
     * 是否涉及：1=是0=否
     */
    private Long isInvolve;

    /**
     * 确认人
     */
    private String confirmer;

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
    @TableLogic
    private Long delFlag;


}
