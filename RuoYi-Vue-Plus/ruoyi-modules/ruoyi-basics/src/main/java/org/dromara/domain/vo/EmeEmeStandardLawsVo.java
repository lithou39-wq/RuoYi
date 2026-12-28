package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeStandardLaws;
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
 * 法律法规视图对象 eme_eme_standard_laws
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeStandardLaws.class)
public class EmeEmeStandardLawsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 标题
     */
    @ExcelProperty(value = "标题")
    private String title;

    /**
     * 编号
     */
    @ExcelProperty(value = "编号")
    private String code;

    /**
     * 类别地方法规1=国家法律法规2=地方法规3=其他
     */
    @ExcelProperty(value = "类别地方法规", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_laws_type")
    private String type;

    /**
     * 摘要
     */
    @ExcelProperty(value = "摘要")
    private String summary;

    /**
     * 发布机关
     */
    @ExcelProperty(value = "发布机关")
    private String office;

    /**
     * 发布文号
     */
    @ExcelProperty(value = "发布文号")
    private String publishNo;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date publishDate;

    /**
     * 施行日期
     */
    @ExcelProperty(value = "施行日期")
    private Date executeDate;

    /**
     * 强制程度 0:强制性 1:推荐性
     */
    @ExcelProperty(value = "强制程度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_laws_coerce_degree")
    private Long coerceDegree;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    @ExcelProperty(value = "现行法规", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_laws_current_law")
    private Long currentLaw;

    /**
     * 废止日期
     */
    @ExcelProperty(value = "废止日期")
    private Date abolishDate;

    /**
     * 辨识日期
     */
    @ExcelProperty(value = "辨识日期")
    private Date identifyDate;

    /**
     * 复查日期
     */
    @ExcelProperty(value = "复查日期")
    private Date reviewDate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String note;

    /**
     * 正文
     */
    @ExcelProperty(value = "正文")
    private String content;

    /**
     * 法律文件
     */
    private String file;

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
