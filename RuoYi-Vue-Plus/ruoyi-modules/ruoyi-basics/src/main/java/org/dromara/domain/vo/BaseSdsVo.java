package org.dromara.domain.vo;

import java.math.BigDecimal;
import org.dromara.domain.BaseSds;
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
 * 重点监管化学品信息视图对象 base_sds
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseSds.class)
public class BaseSdsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 化学品名称【唯一】
     */
    @ExcelProperty(value = "化学品名称【唯一】")
    private String sdsName;

    /**
     * CAS号【唯一】
     */
    @ExcelProperty(value = "CAS号【唯一】")
    private String casNo;

    /**
     * 别名
     */
    @ExcelProperty(value = "别名")
    private String alias;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    private String englishName;

    /**
     * 是否重点监管 0：否1：是
     */
    @ExcelProperty(value = "是否重点监管", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long keySupervisionStatus;

    /**
     * 是否易制毒 0：否1：是
     */
    @ExcelProperty(value = "是否易制毒", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long makePoisonStatus;

    /**
     * 是否剧毒 0：否1：是
     */
    @ExcelProperty(value = "是否剧毒", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long hypertoxicStatus;

    /**
     * 是否易制爆 0：否1：是
     */
    @ExcelProperty(value = "是否易制爆", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long explosiveStatus;

    /**
     * 化学品类型1:产品、2:中间产品、3:进口化学品、4:原料;
     */
    @ExcelProperty(value = "化学品类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sds_chemical_type")
    private Long chemicalType;

    /**
     * 化学品状态1：固态、2：液态、3：气态
     */
    @ExcelProperty(value = "化学品状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sds_chemical_status")
    private Long chemicalStatus;

    /**
     * 作用1:原料、2:中间产品、3:产品、4:副产品;
     */
    @ExcelProperty(value = "作用", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sds_chemical_function")
    private Long chemicalFunction;

    /**
     * 最大储存量(顿/方)
     */
    @ExcelProperty(value = "最大储存量(顿/方)")
    private BigDecimal reserve;

    /**
     * 产品生产能力(顿/方)
     */
    @ExcelProperty(value = "产品生产能力(顿/方)")
    private BigDecimal capacity;

    /**
     * 产品最大储量(顿/方)
     */
    @ExcelProperty(value = "产品最大储量(顿/方)")
    private BigDecimal annualMaxCapacity;

    /**
     * 实际存储量(顿/方)
     */
    @ExcelProperty(value = "实际存储量(顿/方)")
    private BigDecimal actualCapacity;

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
