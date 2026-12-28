package org.dromara.domain.vo;

import org.dromara.domain.ThirdUnitsProjectPerson;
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
 * 第三方单位项目人员视图对象 third_units_project_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsProjectPerson.class)
public class ThirdUnitsProjectPersonVo implements Serializable {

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
     * 第三方单位项目
     */
    private Long thirdUnitProjectId;
    @ExcelProperty(value = "第三方单位项目")
    private String thirdUnitProjectName;

    /**
     * 第三方单位人员
     */
    private Long thirdUnitPersonId;
    @ExcelProperty(value = "第三方单位人员")
    private String thirdUnitPersonName;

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
