package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急预案管理对象 eme_eme_plan_info
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_plan_info")
public class EmeEmePlanInfo extends TenantEntity {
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
     * 预案编码
     */
    private String planCode;

    /**
     * 预案名称
     */
    private String planName;

    /**
     * 行政区划
     */
    private String areaCode;

    /**
     * 编制单位
     */
    private String preparationOrg;

    /**
     * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
     */
    private Long planType;

    /**
     * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
     */
    private Long planLevel;

    /**
     * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    private Long responseLevel;

    /**
     * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
     */
    private String accidentType;

    /**
     * 风险是否告知周边单位：1=是;0=否
     */
    private Long riskHasToldYesOrNo;

    /**
     * 风险告知周边的其他单位资料附件
     */
    private String riskHasToldMaterial;

    /**
     * 备注
     */
    private String remark;

    /**
     * 预案评审人签字
     */
    private String planReviewerSign;

    /**
     * 预案评审日期
     */
    private Date planReviewDate;

    /**
     * 预案评审意见
     */
    private String planReviewComments;

    /**
     * 初次发布日期
     */
    private Date publishedFirstTimeDate;

    /**
     * 初次备案日期
     */
    private Date recordFirstTimeDate;

    /**
     * 备案部门
     */
    private String recordDepart;

    /**
     * 备案部门性质1=应急;2=交通运输;99=其他
     */
    private Long recordDepartNature;

    /**
     * 预案备案登记资料附件
     */
    private String planToRecordMaterial;

    /**
     * 最近发布日期
     */
    private Date publishedRecentlyDate;

    /**
     * 最近定期评估日期
     */
    private Date reviewedRecentlyDate;

    /**
     * 最近备案日期
     */
    private Date recordedRecentlyDate;

    /**
     * 定期评估周期【月】
     */
    private Long reviewedRecentlyCycle;

    /**
     * 预案评估状态1=有效期;2=超期
     */
    private Long planReviewedState;

    /**
     * 评估意见1=需要修订;2=不需要修订
     */
    private Long planReviewedComments;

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
