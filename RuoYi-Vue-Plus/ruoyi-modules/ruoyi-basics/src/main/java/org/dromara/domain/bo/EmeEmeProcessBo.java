package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeProcess;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应急工艺库业务对象 eme_eme_process
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeProcess.class, reverseConvertGenerate = false)
public class EmeEmeProcessBo extends BaseEntity {

    /**
     * 主键 ID
     */
    @NotNull(message = "主键 ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 重点监管工艺名称
     */
    @NotBlank(message = "重点监管工艺名称不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "是否预置数据 0：否1：是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long presetDataStatus;



    /**
     * 租户编号
     */
    private String tenantId;
}
