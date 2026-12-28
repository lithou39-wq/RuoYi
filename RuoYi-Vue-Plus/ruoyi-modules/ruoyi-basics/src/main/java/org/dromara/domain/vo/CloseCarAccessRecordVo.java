package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.CloseCarAccessRecord;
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
 * 车辆通行记录视图对象 close_car_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CloseCarAccessRecord.class)
public class CloseCarAccessRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 卡口名称
     */
    @ExcelProperty(value = "卡口名称")
    private String barriergateName;

    /**
     * 车辆名称
     */
    @ExcelProperty(value = "车辆名称")
    private String carNo;

    /**
     * 车辆类型1=危化品车2=普通轿车3=普通货车4其他车辆
     */
    @ExcelProperty(value = "车辆类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "close_car_access_record_car_type")
    private Long carType;

    /**
     * 车辆颜色
     */
    @ExcelProperty(value = "车辆颜色")
    private String carColor;

    /**
     * 进出类型1=进2出
     */
    @ExcelProperty(value = "进出类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "close_car_access_record_in_or_out")
    private Long inOrOut;

    /**
     * 进出时间
     */
    @ExcelProperty(value = "进出时间")
    private Date time;

    /**
     * 进出图片
     */
    private String pic;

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
