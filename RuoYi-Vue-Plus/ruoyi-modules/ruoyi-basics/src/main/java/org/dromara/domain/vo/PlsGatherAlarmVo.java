package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PlsGatherAlarm;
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
 * 人员聚集数据视图对象 pls_gather_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsGatherAlarm.class)
public class PlsGatherAlarmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 聚集区域名称
     */
    @ExcelProperty(value = "聚集区域名称")
    private String gatherAreaName;

    /**
     * 聚集报警等级1=黄色2=橙色3=红色
     */
    @ExcelProperty(value = "聚集报警等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_gather_alarm_gather_level")
    private Long gatherLevel;

    /**
     * 聚集报警时间
     */
    @ExcelProperty(value = "聚集报警时间")
    private Date time;

    /**
     * 坐标面
     */
    private String geo;

    /**
     * 人员
     */
    @ExcelProperty(value = "人员")
    private String personNames;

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
