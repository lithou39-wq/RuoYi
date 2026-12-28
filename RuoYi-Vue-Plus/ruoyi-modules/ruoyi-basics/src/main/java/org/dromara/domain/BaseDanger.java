package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serial;

/**
 * 重大危险源信息对象 base_danger
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_danger")
public class BaseDanger extends TenantEntity {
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
     * 重大危险源名称
     */
    private String hazardName;

    /**
     * 重大危险源简称
     */
    private String hazardShortName;

    /**
     * 重大危险源编码
     */
    private String hazardCode;

    /**
     * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危险源（一般危险源）
     */
    private Long levelCode;

    /**
     * R值
     */
    @JsonProperty("rValue")
    private BigDecimal rValue;

    /**
     * 行政区域编码
     */
    private String areaCode;

    /**
     * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
     */
    private Long hazardFacility;

    /**
     * 所在位置
     */
    private String location;

    /**
     * 投产日期
     */
    private Date productionDate;

    /**
     * 危险源备案有效期始
     */
    private Date validityPeriodStart;

    /**
     * 危险源备案有效期止
     */
    private Date validityPeriodEnd;

    /**
     * 附件
     */
    private String attachmentPath;

    /**
     * 周边防护目标最近距离（米）
     */
    private BigDecimal nearestDistance;

    /**
     * 外边界500米范围人数估算
     */
    private BigDecimal externalBoundaryPersonNum;

    /**
     * 是否在化工园区内1=是0=否
     */
    private Long inIndustrialPark;

    /**
     * 所属化工园区名称
     */
    private String parkName;

    /**
     * 生产能力
     */
    private String produceAbility;

    /**
     * 是否涉及重点监管工艺1=是0=否
     */
    private Long isHazardCrafts;

    /**
     * 装置区危险源关联的重点监管工艺
     */
    private String hazardCrafts;

    /**
     * 是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是
     */
    private Long toxicStatus;

    /**
     * 是否装备自动化控制系统 0：否，1：是
     */
    private Long autoStatus;

    /**
     * 是否装备紧急停车系统 0：否，1：是
     */
    private Long parkStatus;

    /**
     * 是否在人口密集区 0：否，1：是
     */
    private Long populationStatus;

    /**
     * 运行状态0:停用1:启用
     */
    private Long runningStatus;

    /**
     * 评级方式 0自动 1手动
     */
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
    private Long lightningCheckFlag;

    /**
     * 防雷防静电设施检测到期时间
     */
    private Date lightningCheckOverdue;

    /**
     * 电设施最近一次检测时间
     */
    private Date lightningCheckTime;

    /**
     * 3 年内安全事故情况
     */
    private String accident;

    /**
     * 主要负责人
     */
    private String responsible;

    /**
     * 主要负责人联系方式
     */
    private String responsibleTel;

    /**
     * 主要负责人职责
     */
    private String responsiblePost;

    /**
     * 技术负责人
     */
    private String technical;

    /**
     * 技术负责人联系方式
     */
    private String technicalTel;

    /**
     * 技术负责人职责
     */
    private String technicalPost;

    /**
     * 操作负责人
     */
    private String operation;

    /**
     * 操作负责人联系方式
     */
    private String operationTel;

    /**
     * 操作负责人职责
     */
    private String operationPost;

    /**
     * 坐标面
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
