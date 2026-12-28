package org.dromara.domain.bo;

import org.dromara.domain.BaseDanger;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 重大危险源信息业务对象 base_danger
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDanger.class, reverseConvertGenerate = false)
public class BaseDangerBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 重大危险源名称
     */
    @NotBlank(message = "重大危险源名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hazardName;

    /**
     * 重大危险源简称
     */
    private String hazardShortName;

    /**
     * 重大危险源编码
     */
    @NotBlank(message = "重大危险源编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hazardCode;

    /**
     * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危险源（一般危险源）
     */
    @NotNull(message = "级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危 险源（一般危险源）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long levelCode;

    /**
     * R值
     */
    @JsonProperty("rValue")
    private BigDecimal rValue;

    /**
     * 行政区域编码
     */
    @NotBlank(message = "行政区域编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
     */
    @NotNull(message = "重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardFacility;

    /**
     * 所在位置
     */
    private String location;

    /**
     * 投产日期
     */
    @NotNull(message = "投产日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date productionDate;

    /**
     * 危险源备案有效期始
     */
    @NotNull(message = "危险源备案有效期始不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validityPeriodStart;

    /**
     * 危险源备案有效期止
     */
    @NotNull(message = "危险源备案有效期止不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validityPeriodEnd;

    /**
     * 附件
     */
    @NotBlank(message = "附件不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "是否在化工园区内1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inIndustrialPark;

    /**
     * 所属化工园区名称
     */
    private String parkName;

    /**
     * 生产能力
     */
    @NotBlank(message = "生产能力不能为空", groups = { AddGroup.class, EditGroup.class })
    private String produceAbility;

    /**
     * 是否涉及重点监管工艺1=是0=否
     */
    @NotNull(message = "是否涉及重点监管工艺1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isHazardCrafts;

    /**
     * 装置区危险源关联的重点监管工艺
     */
    private String hazardCrafts;

    /**
     * 是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是
     */
    @NotNull(message = "是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long toxicStatus;

    /**
     * 是否装备自动化控制系统 0：否，1：是
     */
    @NotNull(message = "是否装备自动化控制系统 0：否，1：是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long autoStatus;

    /**
     * 是否装备紧急停车系统 0：否，1：是
     */
    @NotNull(message = "是否装备紧急停车系统 0：否，1：是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long parkStatus;

    /**
     * 是否在人口密集区 0：否，1：是
     */
    @NotNull(message = "是否在人口密集区 0：否，1：是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long populationStatus;

    /**
     * 运行状态0:停用1:启用
     */
    private Long runningStatus;

    /**
     * 评级方式 0自动 1手动
     */
    @NotNull(message = "评级方式 0自动 1手动不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "防雷防静电设施是否定期接受检测1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "主要负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String responsible;

    /**
     * 主要负责人联系方式
     */
    @NotBlank(message = "主要负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String responsibleTel;

    /**
     * 主要负责人职责
     */
    @NotBlank(message = "主要负责人职责不能为空", groups = { AddGroup.class, EditGroup.class })
    private String responsiblePost;

    /**
     * 技术负责人
     */
    @NotBlank(message = "技术负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String technical;

    /**
     * 技术负责人联系方式
     */
    @NotBlank(message = "技术负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String technicalTel;

    /**
     * 技术负责人职责
     */
    @NotBlank(message = "技术负责人职责不能为空", groups = { AddGroup.class, EditGroup.class })
    private String technicalPost;

    /**
     * 操作负责人
     */
    @NotBlank(message = "操作负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String operation;

    /**
     * 操作负责人联系方式
     */
    @NotBlank(message = "操作负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String operationTel;

    /**
     * 操作负责人职责
     */
    @NotBlank(message = "操作负责人职责不能为空", groups = { AddGroup.class, EditGroup.class })
    private String operationPost;

    /**
     * 坐标面
     */
    @NotBlank(message = "坐标面不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
