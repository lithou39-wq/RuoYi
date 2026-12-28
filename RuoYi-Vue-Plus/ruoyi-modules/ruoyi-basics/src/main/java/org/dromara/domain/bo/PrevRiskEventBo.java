package org.dromara.domain.bo;

import org.dromara.domain.PrevRiskEvent;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 风险事件信息业务对象 prev_risk_event
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskEvent.class, reverseConvertGenerate = false)
public class PrevRiskEventBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险分析单元ID
     */
    @NotNull(message = "风险分析单元ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskUnitId;

    /**
     * 风险事件名称
     */
    @NotBlank(message = "风险事件名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskEventName;

    /**
     * 事件类型:1=物体打击2=车辆伤害3=机械伤害4=起重伤害5=触电6=淹溺7=灼烫8=火灾9=高处坠落10=高处坠落11=坍塌12=冒顶片帮13=透水14=放炮15=火药爆炸16=瓦斯爆炸17=容器爆炸18=其他爆炸19=其他伤害【多个使用英文逗号隔开】
     */
    @NotBlank(message = "事件类型:1=物体打击2=车辆伤害3=机械伤害4=起重伤害5=触电6=淹溺7=灼烫8=火灾9=高处坠落10=高处坠落11=坍塌12=冒顶片帮13=透水14=放炮15=火药爆炸16=瓦斯爆炸17=容器爆炸18=其他爆炸19=其他伤害【多个使用英文逗号隔开】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String eventType;

    /**
     * 事故后果:1=人员死亡2=财产损失3=人身伤害4=疾病5=装置降负荷6=装置停工7=工作环境破坏8=自然环境破坏9=其他【多个使用英文逗号隔开】
     */
    @NotBlank(message = "事故后果:1=人员死亡2=财产损失3=人身伤害4=疾病5=装置降负荷6=装置停工7=工作环境破坏8=自然环境破坏9=其他【多个使用英文逗号隔开】不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "风险级别:1=低风险,2=一般风险,3=较大风险,4=重大风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long level;

    /**
     * 管控层级:1=公司级2=车间级3=班组级4=岗位级
     */
    @NotNull(message = "管控层级:1=公司级2=车间级3=班组级4=岗位级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long controlLevel;

    /**
     * 管控负责人
     */
    @NotBlank(message = "管控负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlPerson;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
