package org.dromara.domain.vo;

import org.dromara.domain.BaseDutyRecord;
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
 * 值班记录视图对象 base_duty_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDutyRecord.class)
public class BaseDutyRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 值班记录ID
     */
    @ExcelProperty(value = "值班记录ID")
    private Long dutyId;

    /**
     * 在岗状态1=计划值班2=已下班3=请假
     */
    @ExcelProperty(value = "在岗状态1=计划值班2=已下班3=请假", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_duty_park_worker_status")
    private Long workerStatus;

    /**
     * 值班记录
     */
    @ExcelProperty(value = "值班记录")
    private String workRecord;

    /**
     * 交接内容
     */
    @ExcelProperty(value = "交接内容")
    private String handoverContent;

    /**
     * 注意事项
     */
    @ExcelProperty(value = "注意事项")
    private String precautions;

    /**
     * 领导指示
     */
    @ExcelProperty(value = "领导指示")
    private String leaderInstructions;

    /**
     * 重要事项
     */
    @ExcelProperty(value = "重要事项")
    private String importantItems;

    /**
     * 工作内容
     */
    @ExcelProperty(value = "工作内容")
    private String workContent;

    /**
     * 值班附件
     */
    @ExcelProperty(value = "值班附件")
    private String dutyAttachment;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    private Long deptId;

    /**
     * 值班基础信息
     */
    private BaseDutyManageVo baseDutyManageVo;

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
