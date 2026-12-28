package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.UtilitiesInstrument;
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
 * 公用工程仪信息视图对象 utilities_instrument
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UtilitiesInstrument.class)
public class UtilitiesInstrumentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 设备编号
     */
    @ExcelProperty(value = "设备编号")
    private String equipmentCode;

    /**
     * 仪表名称
     */
    @ExcelProperty(value = "仪表名称")
    private String instrumentName;

    /**
     * 仪表编号
     */
    @ExcelProperty(value = "仪表编号")
    private String instrumentCode;

    /**
     * 仪表位置
     */
    @ExcelProperty(value = "仪表位置")
    private String instrumentLocation;

    /**
     * 安装时间
     */
    @ExcelProperty(value = "安装时间")
    private Date instrumentDate;

    /**
     * 仪表状态1=启用0=停用
     */
    @ExcelProperty(value = "仪表状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_pipe_state")
    private Long instrumentStatus;

    /**
     * 仪表品牌
     */
    @ExcelProperty(value = "仪表品牌")
    private String instrumentBrand;

    /**
     * 仪表型号
     */
    @ExcelProperty(value = "仪表型号")
    private String instrumentModel;

    /**
     * 坐标点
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
