package org.dromara.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BasePublicPipe;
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
 * 公共管廊基础信息视图对象 base_public_pipe
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BasePublicPipe.class)
public class BasePublicPipeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 管理单位
     */
    @ExcelProperty(value = "管理单位")
    private String manageOrgName;

    /**
     * 管廊编号
     */
    @ExcelProperty(value = "管廊编号")
    private String pipeCode;

    /**
     * 管廊名称
     */
    @ExcelProperty(value = "管廊名称")
    private String pipeName;

    /**
     * 管廊负责人
     */
    @ExcelProperty(value = "管廊负责人")
    private String leader;

    /**
     * 负责人电话
     */
    @ExcelProperty(value = "负责人电话")
    private String leaderTel;

    /**
     * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
     */
    @ExcelProperty(value = "管廊分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipe_pipe_type")
    private Long pipeType;

    /**
     * 空间位置：0=地上;1=地下;2=半地下
     */
    @ExcelProperty(value = "空间位置", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_public_pipe_pipe_state")
    private Long pipeSpaceaddress;

    /**
     * 管廊层数
     */
    @ExcelProperty(value = "管廊层数")
    private Long pipePcs;

    /**
     * 管廊宽度（m）
     */
    @ExcelProperty(value = "管廊宽度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "m=")
    private BigDecimal pipeWidth;

    /**
     * 管廊长度（m）
     */
    @ExcelProperty(value = "管廊长度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "m=")
    private BigDecimal pipeLength;

    /**
     * 管控距离（m）
     */
    @ExcelProperty(value = "管控距离", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "m=")
    private BigDecimal pipeDistance;

    /**
     * 建设单位
     */
    @ExcelProperty(value = "建设单位")
    private String pipeJunit;

    /**
     * 投用日期
     */
    @ExcelProperty(value = "投用日期")
    private Date pipeUdate;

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
     * 坐标线
     */
    private String geo;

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
