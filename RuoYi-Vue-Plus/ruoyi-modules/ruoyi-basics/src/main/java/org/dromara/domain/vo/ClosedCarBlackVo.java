package org.dromara.domain.vo;

import java.util.Date;

import org.dromara.domain.ClosedCarBlack;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 车辆黑名单信息视图对象 closed_car_black
 *
 * @author Lion Li
 * @date 2026-06-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ClosedCarBlack.class)
public class ClosedCarBlackVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 所属车辆
     */
    @ExcelProperty(value = "所属车辆")
    private Long carId;

    /**
     * 生效时间
     */
    @ExcelProperty(value = "生效时间")
    private Date startDate;

    /**
     * 结束时间
     */
    @ExcelProperty(value = "结束时间")
    private Date endDate;

    /**
     * 加入黑名单原因
     */
    @ExcelProperty(value = "加入黑名单原因")
    private String reason;

    /**
     * 部门id
     */
    private Long deptId;


}
