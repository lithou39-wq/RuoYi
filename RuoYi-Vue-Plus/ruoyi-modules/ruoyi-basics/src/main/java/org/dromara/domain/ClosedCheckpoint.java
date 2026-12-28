package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 卡口管理对象 closed_checkpoint
 *
 * @author Lion Li
 * @date 2026-06-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("closed_checkpoint")
public class ClosedCheckpoint extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 卡口名称
     */
    private String name;

    /**
     * 卡口编码【唯一】
     */
    private String code;

    /**
     * 设备类型1=普通卡口2=危化品车卡口3=综合卡口4=人脸闸机
     */
    private Long type;

    /**
     * 进出类型1=进2=出3=进/出
     */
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
    private String geo;

    /**
     * 设备状态:0=停用1=启用
     */
    private String status;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
