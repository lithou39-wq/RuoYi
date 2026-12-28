package org.dromara.domain.vo;

import org.dromara.domain.ClosedCheckpoint;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 卡口管理视图对象 closed_checkpoint
 *
 * @author Lion Li
 * @date 2026-06-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ClosedCheckpoint.class)
public class ClosedCheckpointVo implements Serializable {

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
    private String name;

    /**
     * 卡口编码【唯一】
     */
    @ExcelProperty(value = "卡口编码")
    private String code;

    /**
     * 设备类型1=普通卡口2=危化品车卡口3=综合卡口4=人脸闸机
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_poi_type")
    private Long type;

    /**
     * 进出类型1=进2=出3=进/出
     */
    @ExcelProperty(value = "进出类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "close_car_access_record_in_or_out")
    private Long inOut;

    /**
     * 区域负责人
     */
    @ExcelProperty(value = "区域负责人")
    private String leader;

    /**
     * 区域负责人电话
     */
    @ExcelProperty(value = "区域负责人电话")
    private String leaderTel;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 设备状态:0=停用1=启用
     */
    @ExcelProperty(value = "设备状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_equipment_record_equipment_status")
    private String status;


}
