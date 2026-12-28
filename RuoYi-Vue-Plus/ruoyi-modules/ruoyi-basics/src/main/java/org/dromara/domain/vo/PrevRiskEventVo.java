package org.dromara.domain.vo;

import org.dromara.domain.PrevRiskEvent;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 风险事件信息视图对象 prev_risk_event
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskEvent.class)
public class PrevRiskEventVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险分析单元ID
     */
    private Long riskUnitId;
    @ExcelProperty(value = "风险分析单元")
    private String riskUnitName;
    /**
     * 风险事件名称
     */
    @ExcelProperty(value = "风险事件名称")
    private String riskEventName;

    /**
     * 事件类型:1=物体打击2=车辆伤害3=机械伤害4=起重伤害5=触电6=淹溺7=灼烫8=火灾9=高处坠落10=高处坠落11=坍塌12=冒顶片帮13=透水14=放炮15=火药爆炸16=瓦斯爆炸17=容器爆炸18=其他爆炸19=其他伤害【多个使用英文逗号隔开】
     */
    @ExcelProperty(value = "事件类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_event_type")
    private String eventType;

    /**
     * 事故后果:1=人员死亡2=财产损失3=人身伤害4=疾病5=装置降负荷6=装置停工7=工作环境破坏8=自然环境破坏9=其他【多个使用英文逗号隔开】
     */
    @ExcelProperty(value = "事故后果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_accident_consequence")
    private String accidentConsequence;

    /**
     * LS评级的L值:1-5
     */
    @ExcelProperty(value = "LS评级的L值")
    private Long lsL;

    /**
     * LS评级的S值:1-5
     */
    @ExcelProperty(value = "LS评级的S值")
    private Long lsS;

    /**
     * LEC评级的L值:1=0.1;2=0.2;3=0.5;4=1;5=3;6=6;7=10
     */
    @ExcelProperty(value = "LEC评级的L值")
    private Long lecL;

    /**
     * LEC评级的E值:1=0.5;2=1;3=2;4=3;5=6;6=10
     */
    @ExcelProperty(value = "LEC评级的E值")
    private Long lecE;

    /**
     * LEC评级的C值:1=1;2=2;3=7;4=15;5=40;6=100
     */
    @ExcelProperty(value = "LEC评级的C值")
    private Long lecC;

    /**
     * 风险级别:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @ExcelProperty(value = "风险级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_area_risk_level")
    private Long level;

    /**
     * 管控层级:1=公司级2=车间级3=班组级4=岗位级
     */
    @ExcelProperty(value = "管控层级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_event_control_level")
    private Long controlLevel;

    /**
     * 管控负责人
     */
    @ExcelProperty(value = "管控负责人")
    private String controlPerson;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
    private String deptName;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
