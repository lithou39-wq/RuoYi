package org.dromara.domain.vo;

import org.dromara.domain.ThreeInputTaskCheckScore;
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
 * 三录入-检查项评分细则信息视图对象 three_input_task_check_score
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThreeInputTaskCheckScore.class)
public class ThreeInputTaskCheckScoreVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 省厅下发专项检查项细分ID
     */
    @ExcelProperty(value = "省厅下发专项检查项细分ID")
    private String scoreId;

    /**
     * 任务ID
     */
    @ExcelProperty(value = "任务ID ")
    private Long taskId;

    /**
     * 排查项ID
     */
    private Long checkItemId;
    @ExcelProperty(value = "排查项序号")
    private String checkName;
    /**
     * 是否为否决项1=是0=否
     */
    @ExcelProperty(value = "是否为否决项", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isReject;

    /**
     * 扣分分值
     */
    @ExcelProperty(value = "扣分分值")
    private Long deductPoint;

    /**
     * 扣分说明
     */
    @ExcelProperty(value = "扣分说明")
    private String deductiIlustrate;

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
