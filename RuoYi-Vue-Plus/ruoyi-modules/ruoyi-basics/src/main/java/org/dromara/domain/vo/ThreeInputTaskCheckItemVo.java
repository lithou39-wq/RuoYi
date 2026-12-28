package org.dromara.domain.vo;

import org.dromara.domain.ThreeInputTaskCheckItem;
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
 * 三录入-检查项信息视图对象 three_input_task_check_item
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThreeInputTaskCheckItem.class)
public class ThreeInputTaskCheckItemVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 省厅下发专项检测项ID
     */
    @ExcelProperty(value = "省厅下发专项检测项ID")
    private String govCheckId;

    /**
     * 任务ID
     */
    @ExcelProperty(value = "任务ID ")
    private Long taskId;

    /**
     * 检查序号,与专项检查细则一致
     */
    @ExcelProperty(value = "检查序号,与专项检查细则一致")
    private String checkName;

    /**
     * 检查内容
     */
    @ExcelProperty(value = "检查内容")
    private String checkContent;

    /**
     * 检查方式
     */
    @ExcelProperty(value = "检查方式")
    private String checkWay;

    /**
     * 检查依据
     */
    @ExcelProperty(value = "检查依据")
    private String checkBasis;

    /**
     * 适用场所
     */
    @ExcelProperty(value = "适用场所")
    private String applicablePlace;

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
