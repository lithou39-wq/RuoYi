package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseCompanyProjectRecord;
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
 * 三同时视图对象 base_company_project_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseCompanyProjectRecord.class)
public class BaseCompanyProjectRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 项目类型:0=新建1=改建2= 扩建
     */
    @ExcelProperty(value = "项目类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_project_type")
    private Long projectType;

    /**
     * 装置编码
     */
    @ExcelProperty(value = "装置编码")
    private String deviceCode;

    /**
     * 装置名称
     */
    @ExcelProperty(value = "装置名称")
    private String deviceName;

    /**
     * 项目总投资(万元)
     */
    @ExcelProperty(value = "项目总投资(万元)")
    private BigDecimal projectTotalInvestment;

    /**
     * 项目建设地点
     */
    @ExcelProperty(value = "项目建设地点")
    private String projectBuildAddress;

    /**
     * 项目施工单位
     */
    @ExcelProperty(value = "项目施工单位")
    private String projectBuildUnit;

    /**
     * 项目开始日期
     */
    @ExcelProperty(value = "项目开始日期")
    private Date projectBeginDate;

    /**
     * 项目结束日期
     */
    @ExcelProperty(value = "项目结束日期")
    private Date projectEndDate;

    /**
     * 项目描述
     */
    @ExcelProperty(value = "项目描述")
    private String projectDesc;

    /**
     * 项目状态:0=申请立项-1=立项不通过1=立项通过2=设计阶段3=施工阶段4=试生产阶段5=申请验收6=验收通过7=验收不通过
     */
    @ExcelProperty(value = "项目状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_project_status")
    private Long projectStatus;

    /**
     * 立项申请日期
     */
    @ExcelProperty(value = "立项申请日期")
    private Date approvalApplyDate;

    /**
     * 立项通过日期
     */
    @ExcelProperty(value = "立项通过日期")
    private Date approvalPassDate;

    /**
     * 立项批复附件
     */
    @ExcelProperty(value = "立项批复附件")
    private String approvlFile;

    /**
     * 设计开始日期
     */
    @ExcelProperty(value = "设计开始日期")
    private Date designBeginDate;

    /**
     * 设计结束日期
     */
    @ExcelProperty(value = "设计结束日期")
    private Date designEndDate;

    /**
     * 设计方案附件
     */
    @ExcelProperty(value = "设计方案附件")
    private String designFile;

    /**
     * 建设施工开始日期
     */
    @ExcelProperty(value = "建设施工开始日期")
    private Date buildBeginDate;

    /**
     * 建设施工结束日期
     */
    @ExcelProperty(value = "建设施工结束日期")
    private Date buildEndDate;

    /**
     * 建设施工过程报告附件
     */
    @ExcelProperty(value = "建设施工过程报告附件")
    private String buildFile;

    /**
     * 试生产开始日期
     */
    @ExcelProperty(value = "试生产开始日期")
    private Date testProductionBeginDate;

    /**
     * 试生产结束日期
     */
    @ExcelProperty(value = "试生产结束日期")
    private Date testProductionEndDate;

    /**
     *
试生产阶段报告
     */
    @ExcelProperty(value = "试生产阶段报告")
    private String testProductionFile;

    /**
     * 验收开始日期
     */
    @ExcelProperty(value = "验收开始日期")
    private Date acceptanceBeginDate;

    /**
     * 验收结束日期
     */
    @ExcelProperty(value = "验收结束日期")
    private Date acceptanceEndDate;

    /**
     * 验收评价报告附件
     */
    @ExcelProperty(value = "验收评价报告附件")
    private String acceptanceFile;

    /**
     * 立项审批状态:0=待审批1=已审批
     */
    @ExcelProperty(value = "立项审批状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_approval_status")
    private Long approvalStatus;

    /**
     * 设计审批状态:0=待审批1=已审批
     */
    @ExcelProperty(value = "设计审批状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_approval_status")
    private Long designStatus;

    /**
     * 建设施工审批状态:0=待审批1=已审批
     */
    @ExcelProperty(value = "建设施工审批状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_approval_status")
    private Long buildStatus;

    /**
     * 试生产审核状态:0=待审批1=已审批
     */
    @ExcelProperty(value = "试生产审核状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_approval_status")
    private Long testProductionStatus;

    /**
     * 验收审核状态:0=待审批1=已审批
     */
    @ExcelProperty(value = "验收审核状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_project_record_approval_status")
    private Long acceptanceStatus;

    /**
     * 部门id
     */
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
