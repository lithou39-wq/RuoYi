package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeExpert;
import org.dromara.domain.EmeEmeInstitution;
import org.dromara.domain.EmeEmePlanTask;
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
 * 预案节点任务视图对象 eme_eme_plan_task
 *
 * @author Lion Li
 * @date 2026-04-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmePlanTask.class)
public class EmeEmePlanTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 预案ID
     */
    private Long planId;

    /**
     * 任务类型1=事故接警2=应急响应3=救援行动4=响应升级5=事故终止
     */
    @ExcelProperty(value = "任务类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_plan_task_task_type")
    private Long taskType;

    /**
     * 任务名称
     */
    @ExcelProperty(value = "任务名称")
    private String taskName;

    /**
     * 类型 1=危化品信息 2=应急物资 3=应急专家4救援队伍 5=应急组织 6=救援路径
     */
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_plan_task_type")
    private Long type;

    /**
     * 关联id，根据type不同，关联不同
     */
    @ExcelProperty(value = "关联id，根据type不同，关联不同")
    private Long relationId;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    private Long goodsNum;

    /**
     * 主要责任
     */
    @ExcelProperty(value = "主要责任")
    private String duty;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 任务接收人
     */
    @ExcelProperty(value = "任务接收人")
    private Long issueId;

    /**
     * 危化品信息详情
     */
    private EmeEmeSdsVo sdsVo;

    /**
     * 应急物资详情
     */
    private EmeEmeMaterialVo emeEmeMaterialVo;

    /**
     * 救援队伍详情
     */
    private EmeEmeTeamVo emeEmeTeamVo;

    /**
     * 应急专家详情
     */
    private EmeEmeExpert emeEmeExpert;

    /**
     * 应急组织详情
     */
    private EmeEmeInstitution emeEmeInstitution;

    /**
     * 救援路径详情
     */
    private EmeEmeRescuePathVo emeEmeRescuePathVo;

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
