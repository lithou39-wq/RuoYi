package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急演练计划信息对象 eme_eme_drill_plan
 *
 * @author Lion Li
 * @date 2026-05-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_drill_plan")
public class EmeEmeDrillPlan extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 演练计划编码
     */
    private String drillCode;

    /**
     * 演练计划名称
     */
    private String drillName;

    /**
     * 演练类型：1=桌面演练;2=实战演练
     */
    private Long drillType;

    /**
     * 预案ID
     */
    private Long planId;

    /**
     * 演练级别：1=市级;2=园区级;3=公司级;4=车间级
     */
    private Long drillLevel;

    /**
     * 演练场景
     */
    private String drillScene;

    /**
     * 演练地点
     */
    private String drillPlace;

    /**
     * 预计完成日期
     */
    private Date finishDate;

    /**
     * 参与人数
     */
    private Long particNum;

    /**
     * 附件
     */
    private String attach;

    /**
     * 计划状态：1=已发布;2=已废止
     */
    private Long planState;

    /**
     * 编制人
     */
    private String writerByName;

    /**
     * 审核人
     */
    private String checkByName;

    /**
     * 批准时间
     */
    private Date authorizeTime;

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
