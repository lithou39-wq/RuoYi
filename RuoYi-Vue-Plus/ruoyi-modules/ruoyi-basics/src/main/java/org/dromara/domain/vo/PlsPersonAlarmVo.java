package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PlsPersonAlarm;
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
 * 人员报警数据视图对象 pls_person_alarm
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsPersonAlarm.class)
public class PlsPersonAlarmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 区域id
     */
    private Long zoneId;
    @ExcelProperty(value = "区域")
    private String zoneName;

    /**
     * 报警类型 0=sos报警1=越界报警,2=滞留报警,3=静止报警,4=离场报警
     */
    @ExcelProperty(value = "报警类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_person_alarm_alarm_type")
    private Long alarmType;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @ExcelProperty(value = "人员类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_gather_alarm_person_person_type")
    private Long personType;

    /**
     * 人员ID
     */
    @ExcelProperty(value = "人员ID")
    private Long personId;

    /**
     * 人员名称
     */
    @ExcelProperty(value = "人员名称")
    private String personName;

    /**
     * 报警时间
     */
    @ExcelProperty(value = "报警时间")
    private Date alarmTime;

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
     * 坐标面
     */
    private String geo;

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
