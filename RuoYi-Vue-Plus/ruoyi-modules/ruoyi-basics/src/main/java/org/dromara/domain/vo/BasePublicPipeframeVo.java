package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BasePublicPipeframe;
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
 * 公共管架基础信息视图对象 base_public_pipeframe
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipeframe.class)
public class BasePublicPipeframeVo implements Serializable {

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
     * 管架编号
     */
    @ExcelProperty(value = "管架编号")
    private String pipeframeCode;

    /**
     * 管架名称
     */
    @ExcelProperty(value = "管架名称")
    private String pipeframeName;

    /**
     * 管架类型：0=固定支架;1=滑动支架;2=导向支架;3=滚动支;4=其他
     */
    @ExcelProperty(value = "管架类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipeframe_pipeframe_type")
    private Long pipeframeType;

    /**
     * 投用日期
     */
    @ExcelProperty(value = "投用日期")
    private Date pipeframeUdate;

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
