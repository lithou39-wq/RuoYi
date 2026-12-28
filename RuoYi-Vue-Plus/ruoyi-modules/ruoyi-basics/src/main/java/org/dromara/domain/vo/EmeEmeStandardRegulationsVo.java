package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeStandardRegulations;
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
 * 规章制度视图对象 eme_eme_standard_regulations
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeStandardRegulations.class)
public class EmeEmeStandardRegulationsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 规章制度名称
     */
    @ExcelProperty(value = "规章制度名称")
    private String name;

    /**
     * 规章制度编号
     */
    @ExcelProperty(value = "规章制度编号")
    private String no;

    /**
     * 发布部门
     */
    @ExcelProperty(value = "发布部门")
    private String publishDepartment;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date publishDate;

    /**
     * 启用日期
     */
    @ExcelProperty(value = "启用日期")
    private Date executeDate;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    @ExcelProperty(value = "现行法规", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_laws_current_law")
    private Long currentLaw;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 正文
     */
    @ExcelProperty(value = "正文")
    private String content;

    /**
     * 评审人
     */
    @ExcelProperty(value = "评审人")
    private String checkPerson;

    /**
     * 评审意见
     */
    @ExcelProperty(value = "评审意见")
    private String comment;

    /**
     * 评审日期
     */
    @ExcelProperty(value = "评审日期")
    private Date checkDate;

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
