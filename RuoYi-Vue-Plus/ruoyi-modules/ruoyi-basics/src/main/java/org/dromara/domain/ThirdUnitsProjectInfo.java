package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 第三方单位项目基本信息对象 third_units_project_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("third_units_project_info")
public class ThirdUnitsProjectInfo extends TenantEntity {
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
     * 项目编号
     */
    private String projectCode;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 第三方单位id
     */
    private Long thirdUnitId;

    /**
     * 项目负责人
     */
    private String owner;

    /**
     * 负责人联系方式
     */
    private String ownerTel;

    /**
     * 项目状态：1=立项2=施工3=结束
     */
    private Long projectStatus;

    /**
     * 备案机关
     */
    private String filingAuthority;

    /**
     * 项目开始时间
     */
    private Date startTime;

    /**
     * 项目结束时间
     */
    private Date endTime;

    /**
     * 项目投资总额（万元）
     */
    private String projectMoney;

    /**
     * 项目地址
     */
    private String projectAddress;

    /**
     * 项目规模及内容
     */
    private String projectContent;

    /**
     * 所属部门
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
