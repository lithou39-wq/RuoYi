package org.dromara.domain.vo;

import org.dromara.domain.PlsGatherAlarmPerson;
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
 * 聚集报警人员视图对象 pls_gather_alarm_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsGatherAlarmPerson.class)
public class PlsGatherAlarmPersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 人员ID
     */
    private Long personId;

    /**
     * 聚集报警ID
     */
    private Long gatherAlarmId;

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
     * 坐标点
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
