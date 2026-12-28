package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EduTrainPerson;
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
 * 安全培训人员考试记录视图对象 edu_train_person
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EduTrainPerson.class)
public class EduTrainPersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 培训计划id
     */
    private Long trainId;
    @ExcelProperty(value = "培训计划")
    private String trainName;
    /**
     * 培训人员
     */
    @ExcelProperty(value = "培训人员")
    private String personName;

    /**
     * 培训考试时间
     */
    @ExcelProperty(value = "培训考试时间")
    private Date examDate;

    /**
     * 考核结果1=优秀2=良好3=合格4=不合格
     */
    @ExcelProperty(value = "考核结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_exame_result")
    private Long exameResult;

    /**
     * 考试总分
     */
    @ExcelProperty(value = "考试总分")
    private Long totalScore;

    /**
     * 及格分数
     */
    @ExcelProperty(value = "及格分数")
    private Long passScore;

    /**
     * 考试得分
     */
    @ExcelProperty(value = "考试得分")
    private Long exameScore;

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
