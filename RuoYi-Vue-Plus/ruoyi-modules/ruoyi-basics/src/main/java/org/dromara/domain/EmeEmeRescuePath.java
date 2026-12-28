package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应急救援路径对象 eme_eme_rescue_path
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_rescue_path")
public class EmeEmeRescuePath extends TenantEntity {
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
     * 标绘名称
     */
    private String name;

    /**
     * 标绘编码
     */
    private String plotNo;

    /**
     * 标绘类型1=救援路径2=疏散路径
     */
    private Long plotType;

    /**
     * 通行类型1=人员通行2=车辆通行
     */
    private Long passType;

    /**
     * 救援路径附件
     */
    private String rescueFile;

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
