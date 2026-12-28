package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 风险事件信息 同步DTO
 */
@Data
public class PrevRiskEventSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 风险分析单元ID
     */
    @NotNull(message = "风险分析单元ID不能为空")
    private Long riskUnitId;

    /**
     * 风险事件名称
     */
    @NotBlank(message = "风险事件名称不能为空")
    private String riskEventName;

    /**
     * 事件类型
     */
    @NotBlank(message = "事件类型不能为空")
    private String eventType;

    /**
     * 事故后果
     */
    @NotBlank(message = "事故后果不能为空")
    private String accidentConsequence;

    /**
     * LS评级的L值:1-5
     */
    private Long lsL;

    /**
     * LS评级的S值:1-5
     */
    private Long lsS;

    /**
     * LEC评级的L值:1=0.1;2=0.2;3=0.5;4=1;5=3;6=6;7=10
     */
    private Long lecL;

    /**
     * LEC评级的E值:1=0.5;2=1;3=2;4=3;5=6;6=10
     */
    private Long lecE;

    /**
     * LEC评级的C值:1=1;2=2;3=7;4=15;5=40;6=100
     */
    private Long lecC;

    /**
     * 风险级别:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @NotNull(message = "风险级别不能为空")
    private Long level;

    /**
     * 管控层级:1=公司级2=车间级3=班组级4=岗位级
     */
    @NotNull(message = "管控层级不能为空")
    private Long controlLevel;

    /**
     * 管控负责人
     */
    @NotBlank(message = "管控负责人不能为空")
    private String controlPerson;

    /**
     * 部门id
     */
    private Long deptId;

}
