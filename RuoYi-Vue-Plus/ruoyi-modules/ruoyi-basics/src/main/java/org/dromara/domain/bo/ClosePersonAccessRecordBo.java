package org.dromara.domain.bo;

import org.dromara.domain.ClosePersonAccessRecord;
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
 * 人员通行记录业务对象 close_person_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ClosePersonAccessRecord.class, reverseConvertGenerate = false)
public class ClosePersonAccessRecordBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 卡口名称
     */
    @NotBlank(message = "卡口名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String barriergateName;

    /**
     * 人员名称
     */
    @NotBlank(message = "人员名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String personName;

    /**
     * 工作单位
     */
    @NotBlank(message = "工作单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workOrg;

    /**
     * 进出类型1=进2出
     */
    @NotNull(message = "进出类型1=进2出不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inOrOut;

    /**
     * 进出时间
     */
    @NotNull(message = "进出时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date time;

    /**
     * 进出图片
     */
    @NotBlank(message = "进出图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pic;



    /**
     * 租户编号
     */
    private String tenantId;
}
