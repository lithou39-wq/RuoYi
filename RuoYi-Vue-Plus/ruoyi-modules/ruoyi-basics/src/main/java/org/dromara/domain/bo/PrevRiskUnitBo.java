package org.dromara.domain.bo;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 风险分析单元业务对象 prev_risk_unit
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PrevRiskUnit.class, reverseConvertGenerate = false)
public class PrevRiskUnitBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 风险分析对象ID
     */
    @NotNull(message = "风险分析对象ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskObjectId;

    /**
     * 风险分析单元名称
     */
    @NotBlank(message = "风险分析单元名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskUnitName;

    /**
     * 风险点类型编码1=作业活动2=设备设施
     */
    @NotNull(message = "风险点类型编码1=作业活动2=设备设施不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pointType;

    /**
     * 判定方式1=ls;2=lec
     */
    @NotNull(message = "判定方式1=ls;2=lec不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long judgmentMethod;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编码
     */
    private String deviceCode;

    /**
     * 作业类型1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业【多选逗号隔开】
     */
    private String specialWorkType;

    /**
     * 作业内容
     */
    private String specialWorkContent;

    /**
     * 计划复评时间
     */
    private Date reviewDate;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 单元状态1=正常0=停用
     */
    private Long status;
}
