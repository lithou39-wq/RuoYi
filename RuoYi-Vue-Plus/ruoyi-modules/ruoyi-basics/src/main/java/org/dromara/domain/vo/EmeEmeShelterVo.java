package org.dromara.domain.vo;

import java.math.BigDecimal;
import org.dromara.domain.EmeEmeShelter;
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
 * 应急避难场所视图对象 eme_eme_shelter
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeShelter.class)
public class EmeEmeShelterVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 所属行政区划
     */
    @ExcelProperty(value = "所属行政区划")
    private String areaCode;

    /**
     * 避难场所编码
     */
    @ExcelProperty(value = "避难场所编码")
    private String shelterCode;

    /**
     * 避难场所名称
     */
    @ExcelProperty(value = "避难场所名称")
    private String shelterName;

    /**
     * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
     */
    @ExcelProperty(value = "避难场所级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_shelter_shelter_level")
    private Long shelterLevel;

    /**
     * 避难场所类型1=公园2=绿地3=绿地4=学校操场5=地下空间6=体育场馆8=停车场9=其它空地
     */
    @ExcelProperty(value = "避难场所类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_shelter_shelter_type")
    private Long shelterType;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

    /**
     * 容纳人数
     */
    @ExcelProperty(value = "容纳人数")
    private Long capacity;

    /**
     * 有效避难面积(㎡)
     */
    @ExcelProperty(value = "有效避难面积(㎡)")
    private BigDecimal area;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String leader;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String leaderTel;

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
