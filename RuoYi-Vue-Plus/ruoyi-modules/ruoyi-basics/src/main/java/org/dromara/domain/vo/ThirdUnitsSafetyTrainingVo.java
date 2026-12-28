package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsSafetyTraining;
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
 * 第三方单位安全教育培训记录视图对象 third_units_safety_training
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsSafetyTraining.class)
public class ThirdUnitsSafetyTrainingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方单位
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 第三方人员
     */
    @ExcelProperty(value = "第三方人员")
    private Long thirdPersonId;
    private String thirdPersonName;
    /**
     * 培训类型：1=入场培训2=车间培训3=班组培训
     */
    @ExcelProperty(value = "培训类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_safety_training_train_type")
    private Long trainType;

    /**
     * 培训名称
     */
    @ExcelProperty(value = "培训名称")
    private String trainName;

    /**
     * 培训内容
     */
    @ExcelProperty(value = "培训内容")
    private String trainContent;

    /**
     * 培训时间
     */
    @ExcelProperty(value = "培训时间")
    private Date trainTimed;

    /**
     * 培训成绩
     */
    @ExcelProperty(value = "培训成绩")
    private Long trainScore;

    /**
     * 是否合格：1=是0=否
     */
    @ExcelProperty(value = "是否合格", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long whetherValid;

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
