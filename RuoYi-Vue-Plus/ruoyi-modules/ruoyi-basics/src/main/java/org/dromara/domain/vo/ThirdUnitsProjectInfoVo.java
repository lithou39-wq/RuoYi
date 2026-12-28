package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsProjectInfo;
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
 * 第三方单位项目基本信息视图对象 third_units_project_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsProjectInfo.class)
public class ThirdUnitsProjectInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 项目编号
     */
    @ExcelProperty(value = "项目编号")
    private String projectCode;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 第三方单位id
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 项目负责人
     */
    @ExcelProperty(value = "项目负责人")
    private String owner;

    /**
     * 负责人联系方式
     */
    @ExcelProperty(value = "负责人联系方式")
    private String ownerTel;

    /**
     * 项目状态：1=立项2=施工3=结束
     */
    @ExcelProperty(value = "项目状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_project_info_project_status")
    private Long projectStatus;

    /**
     * 备案机关
     */
    @ExcelProperty(value = "备案机关")
    private String filingAuthority;

    /**
     * 项目开始时间
     */
    @ExcelProperty(value = "项目开始时间")
    private Date startTime;

    /**
     * 项目结束时间
     */
    @ExcelProperty(value = "项目结束时间")
    private Date endTime;

    /**
     * 项目投资总额（万元）
     */
    @ExcelProperty(value = "项目投资总额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "万=元")
    private String projectMoney;

    /**
     * 项目地址
     */
    @ExcelProperty(value = "项目地址")
    private String projectAddress;

    /**
     * 项目规模及内容
     */
    @ExcelProperty(value = "项目规模及内容")
    private String projectContent;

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
