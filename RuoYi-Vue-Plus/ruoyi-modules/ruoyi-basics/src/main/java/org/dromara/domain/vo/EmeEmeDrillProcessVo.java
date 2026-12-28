package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeDrillProcess;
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
 * 应急演练实施过程记录信息视图对象 eme_eme_drill_process
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeDrillProcess.class)
public class EmeEmeDrillProcessVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 记录编码
     */
    @ExcelProperty(value = "记录编码")
    private String recordCode;

    /**
     * 演练计划ID
     */
    private Long drillId;
    private String drillName;
    /**
     * 演练开始时间
     */
    @ExcelProperty(value = "演练开始时间")
    private Date drillStart;

    /**
     * 演练结束时间
     */
    @ExcelProperty(value = "演练结束时间")
    private Date drillEnd;

    /**
     * 参与人数
     */
    @ExcelProperty(value = "参与人数")
    private Long particNum;

    /**
     * 演练过程
     */
    @ExcelProperty(value = "演练过程")
    private String drillProcess;

    /**
     * 演练效果评估
     */
    @ExcelProperty(value = "演练效果评估")
    private String drillEstimate;

    /**
     * 存在问题
     */
    @ExcelProperty(value = "存在问题")
    private String problem;

    /**
     * 改进措施
     */
    @ExcelProperty(value = "改进措施")
    private String improveMeansure;

    /**
     * 演练方案附件
     */
    private String drillPlan;

    /**
     * 演练评估报告附件
     */
    private String drillAssementReport;

    /**
     * 演练脚本附件
     */
    private String drillScript;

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
