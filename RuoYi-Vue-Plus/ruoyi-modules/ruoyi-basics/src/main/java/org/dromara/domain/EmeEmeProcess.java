package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应急工艺库对象 eme_eme_process
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_process")
public class EmeEmeProcess extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键 ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 重点监管工艺名称
     */
    private String processName;

    /**
     * 反应类型编码
     */
    private String reactionTypeCode;

    /**
     * 重点监控单元
     */
    private String keyMonitoringUnit;

    /**
     * 工艺简介
     */
    private String processIntroduction;

    /**
     * 工艺危险特点
     */
    private String processHazardInformation;

    /**
     * 典型工艺
     */
    private String typicalProcess;

    /**
     * 重点监管工艺参数
     */
    private String keyMonitoringProcessParameters;

    /**
     * 安全控制基本要求
     */
    private String basicRequiermentsForSafetyControl;

    /**
     * 宜采用的控制方式
     */
    private String acceptableControlMethod;

    /**
     * 是否为落后工艺 0：否1：是
     */
    private Long processStatus;

    /**
     * 是否预置数据 0：否1：是
     */
    private Long presetDataStatus;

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
