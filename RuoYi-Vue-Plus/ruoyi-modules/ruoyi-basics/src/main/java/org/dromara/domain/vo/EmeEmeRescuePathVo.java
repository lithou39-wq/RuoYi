package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeRescuePath;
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
 * 应急救援路径视图对象 eme_eme_rescue_path
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeRescuePath.class)
public class EmeEmeRescuePathVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 标绘名称
     */
    @ExcelProperty(value = "标绘名称")
    private String name;

    /**
     * 标绘编码
     */
    @ExcelProperty(value = "标绘编码")
    private String plotNo;

    /**
     * 标绘类型1=救援路径2=疏散路径
     */
    @ExcelProperty(value = "标绘类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_rescue_path_plot_type")
    private Long plotType;

    /**
     * 通行类型1=人员通行2=车辆通行
     */
    @ExcelProperty(value = "通行类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_norms_type")
    private Long passType;

    /**
     * 救援路径附件
     */
    @ExcelProperty(value = "救援路径附件")
    private String rescueFile;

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
