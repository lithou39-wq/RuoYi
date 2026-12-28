package org.dromara.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.domain.BaseDutyManage;
import org.dromara.domain.BaseDutyPerson;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 值班管理视图对象 base_duty_manage
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDutyManage.class)
public class BaseDutyManageExcelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 值班时间
     */
    @ExcelProperty(value = "值班时间")
    private Date dutyDate;

    /**
     * 值班班次1=班次一;2=班次二；3=班次三
     */
    @ExcelProperty(value = "值班班次", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_duty_manage_duty_num")
    private Long dutyNum;

    /**
     * 上岗时间
     */
    @ExcelProperty(value = "上岗时间")
    private Date startTime;

    /**
     * 离岗时间
     */
    @ExcelProperty(value = "离岗时间")
    private Date endTime;

    /**
     * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
     */
    @ExcelProperty(value = "星期", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_duty_manage_week")
    private Long week;

    /**
     * 部门
     */
    private String deptName;

    /**
     * 人员
     */
    private String personName;

    /**
     * 人员类型:1=带班领导2=值班领导3=值班员
     */
    @ExcelProperty(value = "人员类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_duty_worker_type")
    private Long personType;

    /**
     * 人员电话
     */
    private String personTel;

    /**
     * 人员部门
     */
    private String personDept;

    /**
     * 人员岗位
     */
    private String personPost;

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
