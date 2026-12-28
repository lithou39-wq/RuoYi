package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.domain.BaseDanger;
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
 * 重大危险源信息视图对象 base_danger
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDanger.class)
public class BaseDangerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 重大危险源名称
     */
    @ExcelProperty(value = "重大危险源名称")
    private String hazardName;

    /**
     * 重大危险源简称
     */
    @ExcelProperty(value = "重大危险源简称")
    private String hazardShortName;

    /**
     * 重大危险源编码
     */
    @ExcelProperty(value = "重大危险源编码")
    private String hazardCode;

    /**
     * 级别编码1=一级;2=二级;3=三级;4=四级;9=非重大危险源（一般危险源）
     */
    @ExcelProperty(value = "级别编码", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_danger_level_code")
    private Long levelCode;

    /**
     * 级别名称
     */
    private String levelName;

    /**
     * R值
     */
    @ExcelProperty(value = "R值")
    @JsonProperty("rValue")
    private BigDecimal rValue;

    /**
     * 行政区域编码
     */
    @ExcelProperty(value = "行政区域编码")
    private String areaCode;

    /**
     * 重大危险源分类0=罐区1=装置2=库区8=装卸区9=:其他场所
     */
    @ExcelProperty(value = "重大危险源分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_danger_hazard_facility")
    private Long hazardFacility;

    /**
     * 所在位置
     */
    @ExcelProperty(value = "所在位置")
    private String location;

    /**
     * 投产日期
     */
    @ExcelProperty(value = "投产日期")
    private Date productionDate;

    /**
     * 危险源备案有效期始
     */
    @ExcelProperty(value = "危险源备案有效期始")
    private Date validityPeriodStart;

    /**
     * 危险源备案有效期止
     */
    @ExcelProperty(value = "危险源备案有效期止")
    private Date validityPeriodEnd;

    /**
     * 附件
     */
    private String attachmentPath;

    /**
     * 周边防护目标最近距离（米）
     */
    @ExcelProperty(value = "周边防护目标最近距离（米）")
    private BigDecimal nearestDistance;

    /**
     * 外边界500米范围人数估算
     */
    @ExcelProperty(value = "外边界500米范围人数估算")
    private BigDecimal externalBoundaryPersonNum;

    /**
     * 是否在化工园区内1=是0=否
     */
    @ExcelProperty(value = "是否在化工园区内", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long inIndustrialPark;

    /**
     * 所属化工园区名称
     */
    @ExcelProperty(value = "所属化工园区名称")
    private String parkName;

    /**
     * 生产能力
     */
    @ExcelProperty(value = "生产能力")
    private String produceAbility;

    /**
     * 是否涉及重点监管工艺1=是0=否
     */
    @ExcelProperty(value = "是否涉及重点监管工艺", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isHazardCrafts;

    /**
     * 装置区危险源关联的重点监管工艺
     */
    @ExcelProperty(value = "装置区危险源关联的重点监管工艺")
    private String hazardCrafts;

    /**
     * 是否涉及毒性气体、液化气体、剧毒液体 0：否，1：是
     */
    @ExcelProperty(value = "是否涉及毒性气体、液化气体、剧毒液体", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long toxicStatus;

    /**
     * 是否装备自动化控制系统 0：否，1：是
     */
    @ExcelProperty(value = "是否装备自动化控制系统", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long autoStatus;

    /**
     * 是否装备紧急停车系统 0：否，1：是
     */
    @ExcelProperty(value = "是否装备紧急停车系统", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long parkStatus;

    /**
     * 是否在人口密集区 0：否，1：是
     */
    @ExcelProperty(value = "是否在人口密集区", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long populationStatus;

    /**
     * 运行状态0:停用1:启用
     */
    @ExcelProperty(value = "运行状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_equip_status")
    private Long runningStatus;

    /**
     * 评级方式 0自动 1手动
     */
    @ExcelProperty(value = "评级方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_danger_grade_method")
    private Long gradeMethod;

    /**
     * R值α校正系数
     */
    @ExcelProperty(value = "R值α校正系数")
    private Double rvalueAlpha;

    /**
     * 重大危险源职工人数
     */
    @ExcelProperty(value = "重大危险源职工人数")
    private Long staffNum;

    /**
     * 是否配备SIS系统 0：否，1：是
     */
    @ExcelProperty(value = "是否配备SIS系统", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long sisStatus;

    /**
     * 防雷防静电设施是否定期接受检测1=是0=否
     */
    @ExcelProperty(value = "防雷防静电设施是否定期接受检测", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long lightningCheckFlag;

    /**
     * 防雷防静电设施检测到期时间
     */
    @ExcelProperty(value = "防雷防静电设施检测到期时间")
    private Date lightningCheckOverdue;

    /**
     * 电设施最近一次检测时间
     */
    @ExcelProperty(value = "电设施最近一次检测时间")
    private Date lightningCheckTime;

    /**
     * 3 年内安全事故情况
     */
    @ExcelProperty(value = "3 年内安全事故情况")
    private String accident;

    /**
     * 主要负责人
     */
    @ExcelProperty(value = "主要负责人")
    private String responsible;

    /**
     * 主要负责人联系方式
     */
    @ExcelProperty(value = "主要负责人联系方式")
    private String responsibleTel;

    /**
     * 主要负责人职责
     */
    @ExcelProperty(value = "主要负责人职责")
    private String responsiblePost;

    /**
     * 技术负责人
     */
    @ExcelProperty(value = "技术负责人")
    private String technical;

    /**
     * 技术负责人联系方式
     */
    @ExcelProperty(value = "技术负责人联系方式")
    private String technicalTel;

    /**
     * 技术负责人职责
     */
    @ExcelProperty(value = "技术负责人职责")
    private String technicalPost;

    /**
     * 操作负责人
     */
    @ExcelProperty(value = "操作负责人")
    private String operation;

    /**
     * 操作负责人联系方式
     */
    @ExcelProperty(value = "操作负责人联系方式")
    private String operationTel;

    /**
     * 操作负责人职责
     */
    @ExcelProperty(value = "操作负责人职责")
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
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
