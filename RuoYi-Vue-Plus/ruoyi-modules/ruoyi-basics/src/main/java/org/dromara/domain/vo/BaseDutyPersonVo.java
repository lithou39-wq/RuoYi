package org.dromara.domain.vo;

import org.dromara.domain.BaseDutyPerson;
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
 * 值班人员视图对象 base_duty_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDutyPerson.class)
public class BaseDutyPersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 20
     */
    private Long id;

    /**
     * 值班记录ID
     */
    @ExcelProperty(value = "值班记录ID")
    private Long dutyId;

    /**
     * 人员类型:1=带班领导2=值班领导3=值班员
     */
    @ExcelProperty(value = "人员类型:1=带班领导2=值班领导3=值班员", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_duty_worker_type")
    private Long personType;

    /**
     * 值班人员
     */
    @ExcelProperty(value = "值班人员")
    private Long personId;

    /**
     * 人员姓名
     */
    @ExcelProperty(value = "人员姓名")
    private String personName;

    /**
     * 人员电话
     */
    @ExcelProperty(value = "人员电话")
    private String personTel;

    /**
     * 人员部门
     */
    @ExcelProperty(value = "人员部门")
    private String personDept;

    /**
     * 人员岗位
     */
    @ExcelProperty(value = "人员岗位")
    private String personPost;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    private Long deptId;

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
