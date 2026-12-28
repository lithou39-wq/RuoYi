package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeAccident;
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
 * 事故事件信息业务对象 eme_eme_accident
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeAccident.class, reverseConvertGenerate = false)
public class EmeEmeAccidentBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 事故名称
     */
    @NotBlank(message = "事故名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentName;

    /**
     * 事故发生时间
     */
    @NotNull(message = "事故发生时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date accidentTime;

    /**
     * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    @NotNull(message = "事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long accidentLevel;

    /**
     * 匹配相同事故类型的预案[单选]
     */
    @NotNull(message = "匹配相同事故类型的预案[单选]不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long planId;

    /**
     * 涉及危险化学品[知识库多选]
     */
    @NotBlank(message = "涉及危险化学品[知识库多选]不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sdsId;

    /**
     * 事故装置
     */
    @NotBlank(message = "事故装置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentDevice;

    /**
     * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
     */
    @NotBlank(message = "事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentType;

    /**
     * 事故地点
     */
    @NotBlank(message = "事故地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentLocation;

    /**
     * 事故描述
     */
    @NotBlank(message = "事故描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentContent;

    /**
     * 接警人
     */
    @NotBlank(message = "接警人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dispatcher;

    /**
     * 报警人
     */
    @NotBlank(message = "报警人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String caller;

    /**
     * 报警电话
     */
    @NotBlank(message = "报警电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String policeCall;

    /**
     * 接警时间
     */
    @NotNull(message = "接警时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date policeTime;

    /**
     * 死亡人数
     */
    private Long deathToll;

    /**
     * 重伤人数
     */
    private Long seriouslyInjuredNumber;

    /**
     * 轻伤人数
     */
    private Long minorInjuriesNumber;

    /**
     * 失踪人数
     */
    private Long missingNumber;

    /**
     * 受困人数
     */
    private Long trappedNumber;

    /**
     * 已采取措施
     */
    @NotBlank(message = "已采取措施不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentOverview;

    /**
     * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
     */
    @NotNull(message = "处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dispositionStatus;

    /**
     * 事故现场图片
     */
    @NotBlank(message = "事故现场图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentPic;

    /**
     * 事故状态1=未处置2=救援中3=已处置
     */
    @NotNull(message = "事故状态1=未处置2=救援中3=已处置不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long accidentStatus;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
