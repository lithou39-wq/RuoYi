package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeStandardNorms;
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
 * 标准规范视图对象 eme_eme_standard_norms
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeStandardNorms.class)
public class EmeEmeStandardNormsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 标准名称
     */
    @ExcelProperty(value = "标准名称")
    private String name;

    /**
     * 标准号
     */
    @ExcelProperty(value = "标准号")
    private String no;

    /**
     * 修制定 0:制定 1:修订
     */
    @ExcelProperty(value = "修制定", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_norms_is_revise")
    private Long isRevise;

    /**
     * 标准类别
     */
    @ExcelProperty(value = "标准类别")
    private String type;

    /**
     * 强制程度 0:强制 1:推荐
     */
    @ExcelProperty(value = "强制程度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_norms_coerce_degree")
    private Long coerceDegree;

    /**
     * 批准发布部门
     */
    @ExcelProperty(value = "批准发布部门")
    private String office;

    /**
     * 技术归口
     */
    @ExcelProperty(value = "技术归口")
    private String techDept;

    /**
     * 中国标准分类号
     */
    @ExcelProperty(value = "中国标准分类号")
    private String chinaClassifyNo;

    /**
     * 国际标准分类号
     */
    @ExcelProperty(value = "国际标准分类号")
    private String internationClassifyNo;

    /**
     * 发布日期
     */
    @ExcelProperty(value = "发布日期")
    private Date publishDate;

    /**
     * 实施日期
     */
    @ExcelProperty(value = "实施日期")
    private Date executeDate;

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
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    @ExcelProperty(value = "现行法规", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_standard_norms_current_law")
    private Long currentLaw;

    /**
     * 起草单位
     */
    @ExcelProperty(value = "起草单位")
    private String draftOrg;

    /**
     * 起草人
     */
    @ExcelProperty(value = "起草人")
    private String draftPerson;

    /**
     * 备案号
     */
    @ExcelProperty(value = "备案号")
    private String recordNo;

    /**
     * 备案日期
     */
    @ExcelProperty(value = "备案日期")
    private Date recordDate;

    /**
     * 备案公告名称
     */
    @ExcelProperty(value = "备案公告名称")
    private String noticeName;

    /**
     * 备案公告地址
     */
    @ExcelProperty(value = "备案公告地址")
    private String noticeAddr;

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
