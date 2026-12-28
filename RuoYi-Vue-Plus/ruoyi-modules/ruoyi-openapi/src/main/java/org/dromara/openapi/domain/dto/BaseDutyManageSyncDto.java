package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseDutyManage 同步DTO
 */
@Data
public class BaseDutyManageSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 值班时间
     */
    @NotNull(message = "值班时间不能为空")
    private Date dutyDate;

    /**
     * 值班班次1=班次一;2=班次二；3=班次三
     */
    @NotNull(message = "值班班次1=班次一;2=班次二；3=班次三不能为空")
    private Long dutyNum;

    /**
     * 上岗时间
     */
    @NotNull(message = "上岗时间不能为空")
    private Date startTime;

    /**
     * 离岗时间
     */
    @NotNull(message = "离岗时间不能为空")
    private Date endTime;

    /**
     * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
     */
    @NotNull(message = "星期不能为空")
    private Long week;

    /**
     * 部门id
     */
    private Long deptId;

}
