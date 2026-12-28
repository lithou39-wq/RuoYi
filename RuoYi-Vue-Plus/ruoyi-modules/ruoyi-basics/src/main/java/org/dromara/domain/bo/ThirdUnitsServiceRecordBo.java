package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsServiceRecord;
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
 * 第三方单位服务记录登记业务对象 third_units_service_record
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsServiceRecord.class, reverseConvertGenerate = false)
public class ThirdUnitsServiceRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方项目
     */
    @NotNull(message = "第三方项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitProjectId;

    /**
     * 第三方单位
     */
    @NotNull(message = "第三方单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 服务名称
     */
    @NotBlank(message = "服务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String serviceName;

    /**
     * 服务内容
     */
    @NotBlank(message = "服务内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String serviceContent;

    /**
     * 服务开始时间
     */
    @NotNull(message = "服务开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date serviceStartDate;

    /**
     * 服务结束时间
     */
    private Date serviceEndDate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 服务附件
     */
    private String attachment;



    /**
     * 租户编号
     */
    private String tenantId;
}
