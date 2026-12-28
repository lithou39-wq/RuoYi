package org.dromara.domain.vo;

import org.dromara.domain.BasePublicPipelineOrg;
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
 * 公共管线使用单位管理视图对象 base_public_pipeline_org
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipelineOrg.class)
public class BasePublicPipelineOrgVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 所属管线
     */
    private Long pipelineId;
    @ExcelProperty(value = "所属管线")
    private String pipelineName;
    /**
     * 管线使用单位编号
     */
    @ExcelProperty(value = "管线使用单位编号")
    private String useCode;

    /**
     * 所属单位编号
     */
    @ExcelProperty(value = "所属单位编号")
    private String companyCode;

    /**
     * 所属单位
     */
    @ExcelProperty(value = "所属单位")
    private String companyName;

    /**
     * 使用类型1=生产2=耗能3=其他
     */
    @ExcelProperty(value = "使用类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipeline_org_use_type")
    private String useType;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 租户公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String tenantCompanyName;

}
