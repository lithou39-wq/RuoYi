package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 重大危险源同步 数据传输对象
 */
@Data
public class BaseDangerSyncDto {

    /**
     * 企业侧唯一ID（防重锚点）
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 逻辑删除标识：0-正常，1-删除
     */
    private String delFlag = "0";

    /**
     * 重大危险源名称
     */
    @NotBlank(message = "重大危险源名称不能为空")
    private String hazardName;

    /**
     * 重大危险源简称
     */
    private String hazardShortName;

    /**
     * 重大危险源编码
     */
    @NotBlank(message = "重大危险源编码不能为空")
    private String hazardCode;

    /**
     * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危险源（一般危险源）
     */
    @NotNull(message = "级别编码不能为空")
    private Long levelCode;

    /**
     * R值
     */
    private java.math.BigDecimal rValue;

    /**
     * 行政区域编码
     */
    @NotBlank(message = "行政区域编码不能为空")
    private String areaCode;

    /**
     * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
     */
    @NotNull(message = "重大危险源分类不能为空")
    private Long hazardFacility;

    /**
     * 所在位置
     */
    private String location;

    /**
     * 投产日期
     */
    @NotNull(message = "投产日期不能为空")
    private java.util.Date productionDate;

    /**
     * 危险源备案有效期始
     */
    @NotNull(message = "危险源备案有效期始不能为空")
    private java.util.Date validityPeriodStart;

    /**
     * 危险源备案有效期止
     */
    @NotNull(message = "危险源备案有效期止不能为空")
    private java.util.Date validityPeriodEnd;

    /**
     * 附件
     */
    @NotBlank(message = "附件不能为空")
    private String attachmentPath;

    /**
     * 周边防护目标最近距离（米）
     */
    private java.math.BigDecimal nearestDistance;

    /**
     * 外边界500米范围人数估算
     */
    private java.math.BigDecimal externalBoundaryPersonNum;

    /**
     * 是否在化工园区内1=是0=否
     */
    @NotNull(message = "是否在化工园区内不能为空")
    private Long inIndustrialPark;

    /**
     * 所属化工园区名称
     */
    private String parkName;

    /**
     * 生产能力
     */
    @NotBlank(message = "生产能力不能为空")
    private String produceAbility;

    /**
     * 是否涉及重点监管工艺1=是0=否
     */
    @NotNull(message = "是否涉及重点监管工艺不能为空")
    private Long isHazardCrafts;

    /**
     * 装置区危险源关联的重点监管工艺
     */
    private String hazardCrafts;

    /**
     * 是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是
     */
    @NotNull(message = "是否涉及毒性气体等不能为空")
    private Long toxicStatus;

    /**
     * 是否装备自动化控制系统 0：否，1：是
     */
    @NotNull(message = "是否装备自动化控制系统不能为空")
    private Long autoStatus;

    /**
     * 是否装备紧急停车系统 0：否，1：是
     */
    @NotNull(message = "是否装备紧急停车系统不能为空")
    private Long parkStatus;

    /**
     * 是否在人口密集区 0：否，1：是
     */
    @NotNull(message = "是否在人口密集区不能为空")
    private Long populationStatus;

    /**
     * 运行状态0:停用1:启用
     */
    private Long runningStatus;

    /**
     * 评级方式 0自动 1手动
     */
    @NotNull(message = "评级方式 0自动 1手动不能为空")
    private Long gradeMethod;

    /**
     * R值α校正系数
     */
    private Double rvalueAlpha;

    /**
     * 重大危险源职工人数
     */
    private Long staffNum;

    /**
     * 是否配备SIS系统 0：否，1：是
     */
    private Long sisStatus;

    /**
     * 防雷防静电设施是否定期接受检测1=是0=否
     */
    @NotNull(message = "防雷防静电设施是否定期接受检测不能为空")
    private Long lightningCheckFlag;

    /**
     * 防雷防静电设施检测到期时间
     */
    private java.util.Date lightningCheckOverdue;

    /**
     * 电设施最近一次检测时间
     */
    private java.util.Date lightningCheckTime;

    /**
     * 3 年内安全事故情况
     */
    private String accident;

    /**
     * 主要负责人
     */
    @NotBlank(message = "主要负责人不能为空")
    private String responsible;

    /**
     * 主要负责人联系方式
     */
    @NotBlank(message = "主要负责人联系方式不能为空")
    private String responsibleTel;

    /**
     * 主要负责人职责
     */
    @NotBlank(message = "主要负责人职责不能为空")
    private String responsiblePost;

    /**
     * 技术负责人
     */
    @NotBlank(message = "技术负责人不能为空")
    private String technical;

    /**
     * 技术负责人联系方式
     */
    @NotBlank(message = "技术负责人联系方式不能为空")
    private String technicalTel;

    /**
     * 技术负责人职责
     */
    @NotBlank(message = "技术负责人职责不能为空")
    private String technicalPost;

    /**
     * 操作负责人
     */
    @NotBlank(message = "操作负责人不能为空")
    private String operation;

    /**
     * 操作负责人联系方式
     */
    @NotBlank(message = "操作负责人联系方式不能为空")
    private String operationTel;

    /**
     * 操作负责人职责
     */
    @NotBlank(message = "操作负责人职责不能为空")
    private String operationPost;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
