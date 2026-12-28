package org.dromara.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.domain.BaseProductionFacility;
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
 * 生产装置业务对象 base_production_facility
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseProductionFacility.class, reverseConvertGenerate = false)
public class BaseProductionFacilityBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 生产装置名称
     */
    @NotBlank(message = "生产装置名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productionFacilityName;

    /**
     * 生产装置编码
     */
    @NotBlank(message = "生产装置编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productionFacilityCode;

    /**
     * 涉及重大危险源
     */
    private Long dangerId;

    /**
     * 投用时间
     */
    @NotNull(message = "投用时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date useDate;

    /**
     * 运行状态:0=停用1=在用
     */
    @NotNull(message = "运行状态:0=停用1=在用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long runningStatus;

    /**
     * 是否关键装置:0=否1=是
     */
    @NotNull(message = "是否关键装置:0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isKeyImport;

    /**
     * 生产能力
     */
    @NotBlank(message = "生产能力不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productionCapacity;

    /**
     * 位置信息
     */
    @NotBlank(message = "位置信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String location;

    /**
     * 涉及危化品
     */
    private Long sdsId;

    /**
     * 涉及重点工艺
     */
    private Long processId;

    /**
     * 自动化控制方式
     */
    private String autoControlMethod;

    /**
     * 安全仪表系统投用状态的指标编码
     */
    private String mainSwitchStatusTargetCode;

    /**
     * 安全仪表联锁回路旁路数的指标编码
     */
    private String bypassSwitchTotalTargetCode;

    /**
     * 装置功能
     */
    @NotBlank(message = "装置功能不能为空", groups = { AddGroup.class, EditGroup.class })
    @TableField("`function`")
    private String function;

    /**
     * 安全仪表联锁回路总数
     */
    private Long interlockingCount;

    /**
     * 关联设备
     */
    private Long equipmentId;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
