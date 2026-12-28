package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevRiskUnitStop;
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
 * 停用/检修记录视图对象 prev_risk_unit_stop
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskUnitStop.class)
public class PrevRiskUnitStopVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 重大危险源编码
     */
    @ExcelProperty(value = "重大危险源编码")
    private String hazardCode;

    /**
     * 重大危险源编码编码
     */
    @ExcelProperty(value = "重大危险源")
    private String hazardName;
    /**
     * 重大危险源ID
     */
    private Long dangerId;

    /**
     * 所属风险单元ID
     */
    private Long riskUnitId;
    @ExcelProperty(value = "所属风险单元")
    private String riskUnitName;

    /**
     * 所属风险单元状态
     */
    @ExcelProperty(value = "所属风险单元状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "task_status")
    private Long unitStatus;

    /**
     * 装置停用或者检维修开始时间
     */
    @ExcelProperty(value = "装置停用或者检维修开始时间")
    private Date stopStartTime;

    /**
     * 装置停用或者检维修结束时间
     */
    @ExcelProperty(value = "装置停用或者检维修结束时间")
    private Date stopEndTime;

    /**
     * 描述停用原因
     */
    @ExcelProperty(value = "描述停用原因")
    private String stopReason;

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
