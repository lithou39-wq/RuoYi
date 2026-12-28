package org.dromara.domain.bo;

import org.dromara.domain.EmeEmePlanInfo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 应急预案管理业务对象 eme_eme_plan_info
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmePlanInfo.class, reverseConvertGenerate = false)
public class EmeEmePlanInfoBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 预案编码
     */
    @NotBlank(message = "预案编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planCode;

    /**
     * 预案名称
     */
    @NotBlank(message = "预案名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planName;

    /**
     * 行政区划
     */
    @NotBlank(message = "行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 编制单位
     */
    @NotBlank(message = "编制单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String preparationOrg;

    /**
     * 预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案
     */
    @NotNull(message = "预案类别1=综合应急预案;2=专项应急预案;3=现场处置方案;4=特殊时期/重大活动应急预案不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planType;

    /**
     * 预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案
     */
    @NotNull(message = "预案等级1=上级应急预案;2=园区级应急预案;3=企业级应急预案备案不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planLevel;

    /**
     * 响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    @NotNull(message = "响应等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long responseLevel;

    /**
     * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
     */
    @NotBlank(message = "事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentType;

    /**
     * 风险是否告知周边单位：1=是;0=否
     */
    @NotNull(message = "风险是否告知周边单位：1=是;0=否不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "预案评审人签字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planReviewerSign;

    /**
     * 预案评审日期
     */
    @NotNull(message = "预案评审日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date planReviewDate;

    /**
     * 预案评审意见
     */
    @NotBlank(message = "预案评审意见不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "备案部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordDepart;

    /**
     * 备案部门性质1=应急;2=交通运输;99=其他
     */
    @NotNull(message = "备案部门性质1=应急;2=交通运输;99=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long recordDepartNature;

    /**
     * 预案备案登记资料附件
     */
    @NotBlank(message = "预案备案登记资料附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String planToRecordMaterial;

    /**
     * 最近发布日期
     */
    @NotNull(message = "最近发布日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date publishedRecentlyDate;

    /**
     * 最近定期评估日期
     */
    @NotNull(message = "最近定期评估日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date reviewedRecentlyDate;

    /**
     * 最近备案日期
     */
    @NotNull(message = "最近备案日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date recordedRecentlyDate;

    /**
     * 定期评估周期【月】
     */
    @NotNull(message = "定期评估周期【月】不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long reviewedRecentlyCycle;

    /**
     * 预案评估状态1=有效期;2=超期
     */
    @NotNull(message = "预案评估状态1=有效期;2=超期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planReviewedState;

    /**
     * 评估意见1=需要修订;2=不需要修订
     */
    @NotNull(message = "评估意见1=需要修订;2=不需要修订不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planReviewedComments;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
