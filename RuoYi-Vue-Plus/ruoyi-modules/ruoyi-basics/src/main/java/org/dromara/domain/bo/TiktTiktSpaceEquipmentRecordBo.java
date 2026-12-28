package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktSpaceEquipmentRecord;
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
 * 受限空间器具记录业务对象 tikt_tikt_space_equipment_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktSpaceEquipmentRecord.class, reverseConvertGenerate = false)
public class TiktTiktSpaceEquipmentRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 关联的特殊作业基础信息id
     */
    @NotNull(message = "关联的特殊作业基础信息id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketid;

    /**
     * 工器具进入时间
     */
    @NotNull(message = "工器具进入时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date enterTime;

    /**
     * 工器具出来时间
     */
    @NotNull(message = "工器具出来时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date outTime;

    /**
     * 工器具名称
     */
    @NotBlank(message = "工器具名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String toolsName;

    /**
     * 工器具数量
     */
    @NotNull(message = "工器具数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long number;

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
