package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 公共管廊基础信息对象 base_public_pipe
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_public_pipe")
public class BasePublicPipe extends TenantEntity {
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
     * 管理单位
     */
    private String manageOrgName;

    /**
     * 管廊编号
     */
    private String pipeCode;

    /**
     * 管廊名称
     */
    private String pipeName;

    /**
     * 管廊负责人
     */
    private String leader;

    /**
     * 负责人电话
     */
    private String leaderTel;

    /**
     * 管廊分类：0=综合管廊;1=蒸汽管廊;2=燃气管廊;3=导热油管廊;4=污水管廊;5=其他
     */
    private Long pipeType;

    /**
     * 空间位置：0=地上;1=地下;2=半地下
     */
    private Long pipeSpaceaddress;

    /**
     * 管廊层数
     */
    private Long pipePcs;

    /**
     * 管廊宽度（m）
     */
    private BigDecimal pipeWidth;

    /**
     * 管廊长度（m）
     */
    private BigDecimal pipeLength;

    /**
     * 管控距离（m）
     */
    private BigDecimal pipeDistance;

    /**
     * 建设单位
     */
    private String pipeJunit;

    /**
     * 投用日期
     */
    private Date pipeUdate;

    /**
     * 状态1=启用;0=停用
     */
    private Long pipeState;

    /**
     * 备注
     */
    private String pipeRemarks;

    /**
     * 资料附件
     */
    private String pipeInfomation;

    /**
     * 坐标线
     */
    private String geo;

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
