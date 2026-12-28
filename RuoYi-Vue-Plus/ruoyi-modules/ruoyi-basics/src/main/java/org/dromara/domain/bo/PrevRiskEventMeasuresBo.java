package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskEventMeasures;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 风险管控措施数据业务对象 prev_risk_event_measures
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskEventMeasures.class, reverseConvertGenerate = false)
public class PrevRiskEventMeasuresBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险事件 ID
     */
    @NotNull(message = "风险事件", groups = { AddGroup.class, EditGroup.class })
    private Long riskEventId;

    /**
     * 管控方式：1 = 自动化监控；2 = 隐患排查;
     */
    @NotNull(message = "管控方式", groups = { AddGroup.class, EditGroup.class })
    private Long dataSrc;

    /**
     * 管控措施描述
     */
    @NotBlank(message = "管控措施描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskMeasureDesc;

    /**
     * 隐患排查内容
     */
    @NotBlank(message = "隐患排查内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String troubleshootContent;

    /**
     * 管控措施分类1：1 = 工程技术；2 = 维护保养；3 = 操作行为；4 = 应急设施
     */
    @NotNull(message = "管控措施分类", groups = { AddGroup.class, EditGroup.class })
    private Long classify1;

    /**
     * 管控措施分类 2：1-1 = 工艺控制；1-2 = 关键设备 / 部件；1-3 = 安全附件；1-4 = 安全仪表；1-5 = 其它；2-1 = 动设备；2-2 = 静设备；2-3 = 其它；3-1 = 人员资质；3-2 = 操作记录；3-3 = 交接班；3-4 = 其它；4-1 = 应急设施；4-2 = 个体防护；4-3 = 消防设施；4-4 = 应急预案；4-5 = 其它
     */
    @NotBlank(message = "管控措施分类", groups = { AddGroup.class, EditGroup.class })
    private String classify2;

    /**
     * 管控措施分类 3
     */
    private String classify3;



    /**
     * 租户编号
     */
    private String tenantId;
}
