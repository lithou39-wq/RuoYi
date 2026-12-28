package org.dromara.domain.vo;

import org.dromara.domain.PrevRiskObject;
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
 * 风险分析对象视图对象 prev_risk_object
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevRiskObject.class)
public class PrevRiskObjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 风险分析对象名称
     */
    @ExcelProperty(value = "风险分析对象名称")
    private String riskObjectName;

    /**
     * 是否重大危险源
     */
    @ExcelProperty(value = "是否重大危险源")
    private Long isDanger;

    /**
     * 重大危险源ID
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;
    /**
     * 重大危险源编码
     */
    @ExcelProperty(value = "重大危险源编码")
    private String hazardCode;

    /**
     * 责任人
     */
    private Long hazardLiablePerson;
    @ExcelProperty(value = "责任人")
    private String hazardLiablePersonName;
    /**
     * 危险源责任部门
     */
    private Long hazardDept;
    @ExcelProperty(value = "危险源责任部门")
    private String hazardDeptName;
    /**
     * 风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险5=非重大
     */
    @ExcelProperty(value = "风险等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_area_risk_level")
    private Long riskLevel;

    /**
     * 坐标面
     */
    private String geo;

    /**
     * 部门id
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
