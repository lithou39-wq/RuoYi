package org.dromara.domain.vo;

import org.dromara.domain.BasePublicPipeline;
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
 * 公共管线基础信息视图对象 base_public_pipeline
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipeline.class)
public class BasePublicPipelineVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 所属管廊
     */
    private Long pipeId;
    @ExcelProperty(value = "所属管廊")
    private String pipeName;
    /**
     * 管线编号
     */
    @ExcelProperty(value = "管线编号")
    private String pipelineCode;

    /**
     * 管线名称
     */
    @ExcelProperty(value = "管线名称")
    private String pipelineName;

    /**
     * 所在层数
     */
    @ExcelProperty(value = "所在层数")
    private Long pipelineCs;

    /**
     * 管位
     */
    @ExcelProperty(value = "管位")
    private String pipelinePosition;

    /**
     * 涉及危化品【知识库】
     */
    @ExcelProperty(value = "涉及危化品【知识库】")
    private String sdsIds;
    private String sdsNames;
    /**
     * 介质名称
     */
    @ExcelProperty(value = "介质名称")
    private String pipelineMedianame;

    /**
     * 状态1=启用;0=停用
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_pipe_state")
    private Long pipeState;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String pipeRemarks;

    /**
     * 资料附件
     */
    private String pipeInfomation;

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
