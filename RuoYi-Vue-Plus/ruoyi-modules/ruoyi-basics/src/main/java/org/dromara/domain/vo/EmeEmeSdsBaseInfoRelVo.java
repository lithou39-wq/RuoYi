package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeSdsBaseInfoRel;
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
 * 危化品基础信息视图对象 eme_eme_sds_base_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeSdsBaseInfoRel.class)
public class EmeEmeSdsBaseInfoRelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * sds_id
     */
    private Long sdsId;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    private String englishName;

    /**
     * 分子式
     */
    @ExcelProperty(value = "分子式")
    private String molecularFormula;

    /**
     * 相对分子质量
     */
    @ExcelProperty(value = "相对分子质量")
    private String relativeMolecularMass;

    /**
     * 化学品推荐和限制
     */
    @ExcelProperty(value = "化学品推荐和限制")
    private String recommendedRestricted;

    /**
     * 是否重点监管 0：否，1：是
     */
    @ExcelProperty(value = "是否重点监管", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long supervisionStatus;

    /**
     * 是否特别管控 0：否，1：是
     */
    @ExcelProperty(value = "是否特别管控", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long controlStatus;

    /**
     * 是否易制毒 0：否，1：是
     */
    @ExcelProperty(value = "是否易制毒", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long poisonStatus;

    /**
     * 是否剧毒 0：否，1：是
     */
    @ExcelProperty(value = "是否剧毒", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long toxicStatus;

    /**
     * 是否易制爆 0：否，1：是
     */
    @ExcelProperty(value = "是否易制爆", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long blastingStatus;

    /**
     * 危险情况概述
     */
    @ExcelProperty(value = "危险情况概述")
    private String dangerDesc;

    /**
     * ghs危险类别
     */
    @ExcelProperty(value = "ghs危险类别")
    private String ghsDangerType;

    /**
     * 补充危险类别
     */
    @ExcelProperty(value = "补充危险类别")
    private String replenishDangerType;

    /**
     * 物理化学危险
     */
    @ExcelProperty(value = "物理化学危险")
    private String physicalChemicalDanger;

    /**
     * 健康危险
     */
    @ExcelProperty(value = "健康危险")
    private String healthDanger;

    /**
     * 环境危害
     */
    @ExcelProperty(value = "环境危害")
    private String environmentalHazards;

    /**
     * 是否混合物 0：否，1：是
     */
    @ExcelProperty(value = "是否混合物", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long mixtureStatus;

    /**
     * 组成物质
     */
    @ExcelProperty(value = "组成物质")
    private String constituentSubstance;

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
