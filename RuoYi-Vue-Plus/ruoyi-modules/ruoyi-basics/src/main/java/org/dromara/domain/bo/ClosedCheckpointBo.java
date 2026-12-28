package org.dromara.domain.bo;

import org.dromara.domain.ClosedCheckpoint;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 卡口管理业务对象 closed_checkpoint
 *
 * @author Lion Li
 * @date 2026-06-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ClosedCheckpoint.class, reverseConvertGenerate = false)
public class ClosedCheckpointBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 卡口名称
     */
    @NotBlank(message = "卡口名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 卡口编码【唯一】
     */
    @NotBlank(message = "卡口编码", groups = { AddGroup.class, EditGroup.class })
    private String code;

    /**
     * 设备类型1=普通卡口2=危化品车卡口3=综合卡口4=人脸闸机
     */
    @NotNull(message = "设备类型", groups = { AddGroup.class, EditGroup.class })
    private Long type;

    /**
     * 进出类型1=进2=出3=进/出
     */
    @NotNull(message = "进出类型", groups = { AddGroup.class, EditGroup.class })
    private Long inOut;

    /**
     * 区域负责人
     */
    private String leader;

    /**
     * 区域负责人电话
     */
    private String leaderTel;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 设备状态:0=停用1=启用
     */
    @NotBlank(message = "设备状态", groups = { AddGroup.class, EditGroup.class })
    private String status;

    private String TenantId;


}
