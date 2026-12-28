package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PlsZoneAlarm;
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
 * 区域报警数据视图对象 pls_zone_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsZoneAlarm.class)
public class PlsZoneAlarmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 区域ID
     */
    private String zoneId;
    @ExcelProperty(value = "区域")
    private String zoneName;
    /**
     * 报警类型1=超员报警,2=缺员报警,3=缺岗报警
     */
    @ExcelProperty(value = "报警类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_zone_alarm_alarm_type")
    private Long alarmType;

    /**
     * 报警时间
     */
    @ExcelProperty(value = "报警时间")
    private Date time;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 销警时间
     */
    @ExcelProperty(value = "销警时间")
    private Date dispelTime;

    /**
     * 报警描述
     */
    @ExcelProperty(value = "报警描述")
    private String describe;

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
