package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeProcess;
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
 * 应急工艺库视图对象 eme_eme_process
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeProcess.class)
public class EmeEmeProcessVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 重点监管工艺名称
     */
    @ExcelProperty(value = "重点监管工艺名称")
    private String processName;

    /**
     * 反应类型编码
     */
    @ExcelProperty(value = "反应类型编码")
    private String reactionTypeCode;

    /**
     * 重点监控单元
     */
    @ExcelProperty(value = "重点监控单元")
    private String keyMonitoringUnit;

    /**
     * 工艺简介
     */
    @ExcelProperty(value = "工艺简介")
    private String processIntroduction;

    /**
     * 工艺危险特点
     */
    @ExcelProperty(value = "工艺危险特点")
    private String processHazardInformation;

    /**
     * 典型工艺
     */
    @ExcelProperty(value = "典型工艺")
    private String typicalProcess;

    /**
     * 重点监管工艺参数
     */
    @ExcelProperty(value = "重点监管工艺参数")
    private String keyMonitoringProcessParameters;

    /**
     * 安全控制基本要求
     */
    @ExcelProperty(value = "安全控制基本要求")
    private String basicRequiermentsForSafetyControl;

    /**
     * 宜采用的控制方式
     */
    @ExcelProperty(value = "宜采用的控制方式")
    private String acceptableControlMethod;

    /**
     * 是否为落后工艺 0：否1：是
     */
    @ExcelProperty(value = "是否为落后工艺", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long processStatus;

    /**
     * 是否预置数据 0：否1：是
     */
    @ExcelProperty(value = "是否预置数据", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long presetDataStatus;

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
