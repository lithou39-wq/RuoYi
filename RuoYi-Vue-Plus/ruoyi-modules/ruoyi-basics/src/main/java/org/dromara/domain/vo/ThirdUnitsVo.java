package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnits;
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
 * 第三方单位视图对象 third_units
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnits.class)
public class ThirdUnitsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方单位编码
     */
    @ExcelProperty(value = "第三方单位编码")
    private String unitCode;

    /**
     * 第三方单位名称
     */
    @ExcelProperty(value = "第三方单位名称")
    private String unitName;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    private String reportUnitCreditIdentifier;

    /**
     * 第三方单位类型:1=建筑工程2=设备安装3=检维修4=检测5=设计6=监理7=技术服务
     */
    @ExcelProperty(value = "第三方单位类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_unit_type")
    private Long unitType;

    /**
     * 第三方单位负责人
     */
    @ExcelProperty(value = "第三方单位负责人")
    private String thirdPartyUnitLeader;

    /**
     * 单位负责人联系方式
     */
    @ExcelProperty(value = "单位负责人联系方式")
    private String thirdPartyUnitLeaderTel;

    /**
     * 第三方单位地址
     */
    @ExcelProperty(value = "第三方单位地址")
    private String unitAddress;

    /**
     * 状态：0=正常3=已拉黑
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_unit_status")
    private Long unitStatus;

    /**
     * 行政区划编码
     */
    @ExcelProperty(value = "行政区划编码")
    private String administrativeDivisionCode;

    /**
     * 黑名单原因
     */
    @ExcelProperty(value = "黑名单原因")
    private String blacklistReason;

    /**
     * 服务期限起
     */
    @ExcelProperty(value = "服务期限起")
    private Date startingServicePeriod;

    /**
     * 服务期限止
     */
    @ExcelProperty(value = "服务期限止")
    private Date servicePeriodLimit;

    /**
     * 法人
     */
    @ExcelProperty(value = "法人")
    private String legalPerson;

    /**
     * 所属部门
     */
    private Long deptId;
    @ExcelProperty(value = "所属部门")
    private String deptName;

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
