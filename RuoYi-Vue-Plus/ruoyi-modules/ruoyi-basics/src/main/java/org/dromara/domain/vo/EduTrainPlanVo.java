package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EduTrainPlan;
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
 * 安全教育培训视图对象 edu_train_plan
 *
 * @author Lion Li
 * @date 2026-04-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EduTrainPlan.class)
public class EduTrainPlanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 培训名称
     */
    @ExcelProperty(value = "培训名称")
    private String trainName;

    /**
     * 培训类型  1=入司培训  2=转岗培训  3=复岗培训  4=日常培训  5=新工艺培训  6=新技术培训  7=新设 备培训
     */
    @ExcelProperty(value = "培训类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_train_type")
    private Long trainType;

    /**
     * 培训方式  1=脱产  2=业余
     */
    @ExcelProperty(value = "培训方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_train_way")
    private Long trainWay;

    /**
     * 培训途径  1=线上  2=线下
     */
    @ExcelProperty(value = "培训途径", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_train_approach")
    private Long trainApproach;

    /**
     * 培训学时
     */
    @ExcelProperty(value = "培训学时")
    private Long trainStudyHour;

    /**
     * 培训开始日期
     */
    @ExcelProperty(value = "培训开始日期")
    private Date trainDateStart;

    /**
     * 培训结束日期
     */
    @ExcelProperty(value = "培训结束日期")
    private Date trainDateEnd;

    /**
     * 培训级别  1=厂级  2=车间工段  3=班组
     */
    @ExcelProperty(value = "培训级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_train_level")
    private Long trainLevel;

    /**
     * 培训组织单位
     */
    @ExcelProperty(value = "培训组织单位")
    private String trainOrgnizeDepart;

    /**
     * 培训地点
     */
    @ExcelProperty(value = "培训地点")
    private String trainLocate;

    /**
     * 参加人数
     */
    @ExcelProperty(value = "参加人数")
    private Long participantNum;

    /**
     * 培训合格人数
     */
    @ExcelProperty(value = "培训合格人数")
    private Long qualifyTrainNum;

    /**
     * 培训不合格人数
     */
    @ExcelProperty(value = "培训不合格人数")
    private Long unqualifyTrainNum;

    /**
     * 培训资料附
     */
    private String trainMaterialDocument;

    /**
     * 考核结果  1=优秀  2=良好  3=合格  4=不合格
     */
    @ExcelProperty(value = "考核结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "edu_train_plan_exame_result")
    private Long exameResult;

    /**
     * 考核人
     */
    @ExcelProperty(value = "考核人")
    private String assessor;

    /**
     * 考核日期
     */
    @ExcelProperty(value = "考核日期")
    private Date exameDate;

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
