package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsQualification;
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
 * 第三方单位资质视图对象 third_units_qualification
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsQualification.class)
public class ThirdUnitsQualificationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方单位ID
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 资质名称
     */
    @ExcelProperty(value = "资质名称")
    private String certificateName;

    /**
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    private String certificateNo;

    /**
     * 资质等级
     */
    @ExcelProperty(value = "资质等级")
    private String qualificationGrade;

    /**
     * 有效期起
     */
    @ExcelProperty(value = "有效期起")
    private Date startingFromValidity;

    /**
     * 有效期止
     */
    @ExcelProperty(value = "有效期止")
    private Date expiryDate;

    /**
     * 证书附件
     */
    @ExcelProperty(value = "证书附件")
    private String certificateFile;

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
