package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BasePublicPipeInspection;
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
 * 公共管廊巡检记录视图对象 base_public_pipe_inspection
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipeInspection.class)
public class BasePublicPipeInspectionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 巡检管廊ID
     */
    private Long pipeId;
    @ExcelProperty(value = "巡检管廊")
    private String pipeName;
    /**
     * 巡检开始时间
     */
    @ExcelProperty(value = "巡检开始时间")
    private Date inspectionStartTime;

    /**
     * 巡检结束时间
     */
    @ExcelProperty(value = "巡检结束时间")
    private Date inspectionEndTime;

    /**
     * 巡检人
     */
    @ExcelProperty(value = "巡检人")
    private String inspectionPerson;

    /**
     * 巡检单位
     */
    @ExcelProperty(value = "巡检单位")
    private String inspectionOrg;

    /**
     * 巡检结果
     */
    @ExcelProperty(value = "巡检结果")
    private String inspectionResult;

    /**
     * 巡检记录附件
     */
    private String inspectionRecord;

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
