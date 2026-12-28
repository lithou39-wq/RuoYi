package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeSdsOtherInfoRel;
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
 * 危化品其他信息视图对象 eme_eme_sds_other_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeSdsOtherInfoRel.class)
public class EmeEmeSdsOtherInfoRelVo implements Serializable {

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
     * 废弃化学品处置
     */
    @ExcelProperty(value = "废弃化学品处置")
    private String disposalWasteChemicals;

    /**
     * 污染包装物处置
     */
    @ExcelProperty(value = "污染包装物处置")
    private String disposalContaminatedPackaging;

    /**
     * 废弃注意事项
     */
    @ExcelProperty(value = "废弃注意事项")
    private String abandonmentPrecautions;

    /**
     * 联合国危险货物编号
     */
    @ExcelProperty(value = "联合国危险货物编号")
    private String unDangerGoodsNumber;

    /**
     * 联合国运输名称
     */
    @ExcelProperty(value = "联合国运输名称")
    private String unShippingName;

    /**
     * 联合国危险性分类
     */
    @ExcelProperty(value = "联合国危险性分类")
    private String unHazardClassification;

    /**
     * 包装类别
     */
    @ExcelProperty(value = "包装类别")
    private String packingCategory;

    /**
     * 包装方法
     */
    @ExcelProperty(value = "包装方法")
    private String packagingMethod;

    /**
     * 海洋污染物 0：否，1：是
     */
    @ExcelProperty(value = "海洋污染物", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long marinePollutantStatus;

    /**
     * 运输注意事项
     */
    @ExcelProperty(value = "运输注意事项")
    private String precautionsTransportation;

    /**
     * 法规信息
     */
    @ExcelProperty(value = "法规信息")
    private String regulatoryInformation;

    /**
     * 缩略语注释
     */
    @ExcelProperty(value = "缩略语注释")
    private String abbreviationNotes;

    /**
     * 其他信息
     */
    @ExcelProperty(value = "其他信息")
    private String otherInformation;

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
