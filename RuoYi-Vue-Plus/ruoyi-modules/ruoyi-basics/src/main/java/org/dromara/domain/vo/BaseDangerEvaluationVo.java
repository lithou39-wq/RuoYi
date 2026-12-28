package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseDangerEvaluation;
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
 * 重大危险源评价/评估报告视图对象 base_danger_evaluation
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDangerEvaluation.class)
public class BaseDangerEvaluationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 报告名称
     */
    @ExcelProperty(value = "报告名称")
    private String reportName;

    /**
     * 重大危险源id
     */
    private Long dangerId;
    @ExcelProperty(value = "重大危险源名称")
    private String hazardName;
    /**
     * 资质证书分类:1=安全评价报告2=SIL 等级评估报告
     */
    @ExcelProperty(value = "资质证书分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_danger_evaluation_certificate_type")
    private Long certificateType;

    /**
     * 报告生效日期
     */
    @ExcelProperty(value = "报告生效日期")
    private Date regtime;

    /**
     * 有效时间
     */
    @ExcelProperty(value = "有效时间")
    private Date endtime;

    /**
     * 评价/评估机构名称
     */
    @ExcelProperty(value = "评价/评估机构名称")
    private String organizationName;

    /**
     * 经办人
     */
    @ExcelProperty(value = "经办人")
    private String agentName;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String contactPhone;

    /**
     * 报告附件
     */
    private String attachment;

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
