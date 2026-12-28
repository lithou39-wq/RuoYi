package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PlsPersonLocation;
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
 * 人员实时定位数据视图对象 pls_person_location
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsPersonLocation.class)
public class PlsPersonLocationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 人员ID
     */
    private Long personId;

    /**
     * 人员名称
     */
    @ExcelProperty(value = "人员名称")
    private String personName;

    /**
     * 人员类型1=企业人员2=承包商3=访客
     */
    @ExcelProperty(value = "人员类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_gather_alarm_person_person_type")
    private Long personType;

    /**
     * 采集时间
     */
    @ExcelProperty(value = "采集时间")
    private Date time;

    /**
     * 楼层
     */
    @ExcelProperty(value = "楼层")
    private Long floorNo;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 海拔(米)
     */
    @ExcelProperty(value = "海拔(米)")
    private Long altitude;

    /**
     * 速度(m/s)
     */
    @ExcelProperty(value = "速度(m/s)")
    private Long speed;

    /**
     * 方向,正北 0,正东 90,正南180,正西270,范围
     */
    @ExcelProperty(value = "方向,正北 0,正东 90,正南180,正西270,范围")
    private String direction;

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
