package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevPromiseCard;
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
 * 三卡信息-承诺卡视图对象 prev_promise_card
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevPromiseCard.class)
public class PrevPromiseCardVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险分析对象ID
     */
    private Long riskObjectId;
    @ExcelProperty(value = "风险分析对象")
    private String riskObjectName;
    /**
     * 承诺卡名称
     */
    @ExcelProperty(value = "承诺卡名称")
    private String promiseName;

    /**
     * 承诺人
     */
    @ExcelProperty(value = "承诺人")
    private String promiser;

    /**
     * 主管领导
     */
    @ExcelProperty(value = "主管领导")
    private String leader;

    /**
     * 所属岗位
     */
    @ExcelProperty(value = "所属岗位")
    private String position;

    /**
     * 承诺时间
     */
    @ExcelProperty(value = "承诺时间")
    private Date promiseDate;

    /**
     * 承诺事项
     */
    @ExcelProperty(value = "承诺事项")
    private String commitments;

    /**
     * 承诺内容
     */
    @ExcelProperty(value = "承诺内容")
    private String content;

    /**
     * 承诺卡附件
     */
    @ExcelProperty(value = "承诺卡附件")
    private String file;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
    private String deptName;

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
