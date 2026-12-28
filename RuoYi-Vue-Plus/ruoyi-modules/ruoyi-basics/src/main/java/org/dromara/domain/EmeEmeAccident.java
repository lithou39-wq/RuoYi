package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 事故事件信息对象 eme_eme_accident
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_accident")
public class EmeEmeAccident extends TenantEntity {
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
     * 事故名称
     */
    private String accidentName;

    /**
     * 事故发生时间
     */
    private Date accidentTime;

    /**
     * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    private Long accidentLevel;

    /**
     * 匹配相同事故类型的预案[单选]
     */
    private Long planId;

    /**
     * 涉及危险化学品[知识库多选]
     */
    private String sdsId;

    /**
     * 事故装置
     */
    private String accidentDevice;

    /**
     * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
     */
    private String accidentType;

    /**
     * 事故地点
     */
    private String accidentLocation;

    /**
     * 事故描述
     */
    private String accidentContent;

    /**
     * 接警人
     */
    private String dispatcher;

    /**
     * 报警人
     */
    private String caller;

    /**
     * 报警电话
     */
    private String policeCall;

    /**
     * 接警时间
     */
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
    private String accidentOverview;

    /**
     * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
     */
    private Long dispositionStatus;

    /**
     * 事故现场图片
     */
    private String accidentPic;

    /**
     * 事故状态1=未处置2=救援中3=已处置
     */
    private Long accidentStatus;

    /**
     * 坐标点
     */
    private String geo;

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
