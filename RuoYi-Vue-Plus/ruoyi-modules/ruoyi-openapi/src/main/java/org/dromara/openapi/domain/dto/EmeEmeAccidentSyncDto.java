package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 事故事件信息 同步DTO
 */
@Data
public class EmeEmeAccidentSyncDto {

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
     * 事故名称
     */
    @NotBlank(message = "事故名称不能为空")
    private String accidentName;

    /**
     * 事故发生时间
     */
    @NotNull(message = "事故发生时间不能为空")
    private Date accidentTime;

    /**
     * 事故等级1=Ⅰ级2=Ⅱ级3=Ⅲ级4=Ⅳ级
     */
    @NotNull(message = "事故等级不能为空")
    private Long accidentLevel;

    /**
     * 匹配相同事故类型的预案[单选]
     */
    @NotNull(message = "匹配相同事故类型的预案[单选]不能为空")
    private Long planId;

    /**
     * 涉及危险化学品[知识库多选]
     */
    @NotBlank(message = "涉及危险化学品不能为空")
    private String sdsId;

    /**
     * 事故装置
     */
    @NotBlank(message = "事故装置不能为空")
    private String accidentDevice;

    /**
     * 事故类型[多选]
     */
    @NotBlank(message = "事故类型不能为空")
    private String accidentType;

    /**
     * 事故地点
     */
    @NotBlank(message = "事故地点不能为空")
    private String accidentLocation;

    /**
     * 事故描述
     */
    @NotBlank(message = "事故描述不能为空")
    private String accidentContent;

    /**
     * 接警人
     */
    @NotBlank(message = "接警人不能为空")
    private String dispatcher;

    /**
     * 报警人
     */
    @NotBlank(message = "报警人不能为空")
    private String caller;

    /**
     * 报警电话
     */
    @NotBlank(message = "报警电话不能为空")
    private String policeCall;

    /**
     * 接警时间
     */
    @NotNull(message = "接警时间不能为空")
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
    @NotBlank(message = "已采取措施不能为空")
    private String accidentOverview;

    /**
     * 处置状态1=有升级风险;2=有次生衍生事故风险;3=已基本控制
     */
    @NotNull(message = "处置状态不能为空")
    private Long dispositionStatus;

    /**
     * 事故现场图片
     */
    @NotBlank(message = "事故现场图片不能为空")
    private String accidentPic;

    /**
     * 事故状态1=未处置2=救援中3=已处置
     */
    @NotNull(message = "事故状态不能为空")
    private Long accidentStatus;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
