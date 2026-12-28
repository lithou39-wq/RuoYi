package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktCheckRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 作业票抽查记录业务对象 tikt_tikt_check_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktCheckRecord.class, reverseConvertGenerate = false)
public class TiktTiktCheckRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 作业类型:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @NotNull(message = "作业类型:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业", groups = { AddGroup.class, EditGroup.class })
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    @NotNull(message = "关联的特殊作业基础信息id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketId;

    /**
     * 抽查人员
     */
    @NotBlank(message = "抽查人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checker;

    /**
     * 检查位置
     */
    @NotBlank(message = "检查位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkPosition;

    /**
     * 是否必须现场监督作业：1=是0=否
     */
    @NotNull(message = "是否必须现场监督作业：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long xcjd;

    /**
     * 风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确
     */
    @NotNull(message = "风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskResult;

    /**
     * 安全措施落实4=全面落实3=基本落实2=部分落实1=未落实
     */
    @NotNull(message = "安全措施落实4=全面落实3=基本落实2=部分落实1=未落实不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long measureResult;

    /**
     * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
     */
    @NotNull(message = "特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tiktResult;

    /**
     * 有无违章:0=无1=有
     */
    @NotNull(message = "有无违章:0=无1=有不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isViolation;

    /**
     * 违章人员
     */
    private String violationPerson;

    /**
     * 违章类型[多选]:1=票证过期2=未经审批擅自作业3=监护人离岗4=作业人员无证上岗5=交底不到位6=不正确佩戴防护用品7=未做风险辨识8=违章指挥、强令冒险作业9=擅自改变作业方案
     */
    private String violationType;

    /**
     * 有无隐患:0=无1=有
     */
    @NotNull(message = "有无隐患:0=无1=有不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isDanger;

    /**
     * 隐患名称
     */
    private String dangerName;

    /**
     * 隐患描述
     */
    private String dangerContent;



    /**
     * 租户编号
     */
    private String tenantId;
}
