package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktSafeMeasure;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 安全措施清单业务对象 tikt_tikt_safe_measure
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktSafeMeasure.class, reverseConvertGenerate = false)
public class TiktTiktSafeMeasureBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    @NotNull(message = "关联的特殊作业基础信息id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketId;

    /**
     * 安全措施编码
     */
    private Long safeMeasureCode;

    /**
     * 安全措施内容
     */
    @NotBlank(message = "安全措施内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String safeMeasureContent;

    /**
     * 是否涉及：1=是0=否
     */
    @NotNull(message = "是否涉及：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isInvolve;

    /**
     * 确认人
     */
    @NotBlank(message = "确认人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String confirmer;

    /**
     * 确认人签字
     */
    @NotBlank(message = "确认人签字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String confirmerSign;



    /**
     * 租户编号
     */
    private String tenantId;
}
