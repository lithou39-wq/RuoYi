package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeAccident;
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
 * 事故事件信息视图对象 eme_eme_accident
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeAccident.class)
public class EmeEmeAccidentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 事故名称
     */
    @ExcelProperty(value = "事故名称")
    private String accidentName;

    /**
     * 事故发生时间
     */
    @ExcelProperty(value = "事故发生时间")
    private Date accidentTime;

    /**
     * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    @ExcelProperty(value = "事故等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_accident_accident_level")
    private Long accidentLevel;

    /**
     * 匹配相同事故类型的预案[单选]
     */
    private Long planId;
    @ExcelProperty(value = "预案")
    private String planName;
    /**
     * 涉及危险化学品[知识库多选]
     */
    private String sdsId;
    @ExcelProperty(value = "涉及危险化学品")
    private String sdsName;
    /**
     * 事故装置
     */
    @ExcelProperty(value = "事故装置")
    private String accidentDevice;

    /**
     * 事故类型[多选]1=冒顶片帮事故2=透水事故3=放炮事故4=火药爆炸事故5=瓦斯爆炸事故6=锅炉爆炸事故7=容器爆炸事故8= 容器爆炸事故9=物体打击事故10=车辆伤害事故11=机械伤害事故12=起重伤害事故13触电事故14=火灾事故15=灼烫事故16=淹溺事故17=高处坠落事故18=自然灾害19=地震灾害20=洪涝灾害21=森林火灾22=水库溃坝23=滑坡事件24=泥石流事件25=地质灾害26=城市内涝28=台风事件29=草原火灾30=暴雨事件31=事故灾难32=煤矿事故33=交通事故34=燃气泄漏事故35=危化品事故36=工贸事故37=非煤矿山事故38=公共卫生事件 39=公共安全事件40涉外突发事件41=其他事故
     */
    @ExcelProperty(value = "事故类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_plan_info_accident_type")
    private String accidentType;

    /**
     * 事故地点
     */
    @ExcelProperty(value = "事故地点")
    private String accidentLocation;

    /**
     * 事故描述
     */
    @ExcelProperty(value = "事故描述")
    private String accidentContent;

    /**
     * 接警人
     */
    @ExcelProperty(value = "接警人")
    private String dispatcher;

    /**
     * 报警人
     */
    @ExcelProperty(value = "报警人")
    private String caller;

    /**
     * 报警电话
     */
    @ExcelProperty(value = "报警电话")
    private String policeCall;

    /**
     * 接警时间
     */
    @ExcelProperty(value = "接警时间")
    private Date policeTime;

    /**
     * 死亡人数
     */
    @ExcelProperty(value = "死亡人数")
    private Long deathToll;

    /**
     * 重伤人数
     */
    @ExcelProperty(value = "重伤人数")
    private Long seriouslyInjuredNumber;

    /**
     * 轻伤人数
     */
    @ExcelProperty(value = "轻伤人数")
    private Long minorInjuriesNumber;

    /**
     * 失踪人数
     */
    @ExcelProperty(value = "失踪人数")
    private Long missingNumber;

    /**
     * 受困人数
     */
    @ExcelProperty(value = "受困人数")
    private Long trappedNumber;

    /**
     * 已采取措施
     */
    @ExcelProperty(value = "已采取措施")
    private String accidentOverview;

    /**
     * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
     */
    @ExcelProperty(value = "处置状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_accident_disposition_status")
    private Long dispositionStatus;

    /**
     * 事故现场图片
     */
    private String accidentPic;

    /**
     * 事故状态1=未处置2=救援中3=已处置
     */
    @ExcelProperty(value = "事故状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_accident_accident_status")
    private Long accidentStatus;

    /**
     * 坐标点
     */
    private String geo;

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
