package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 值班人员对象 base_duty_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_duty_person")
public class BaseDutyPerson extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
    private Long id;

    /**
     * 值班记录ID
     */
    private Long dutyId;

    /**
     * 人员类型:1=带班领导2=值班领导3=值班员
     */
    private Long personType;

    /**
     * 值班人员
     */
    private Long personId;

    /**
     * 人员姓名
     */
    private String personName;

    /**
     * 人员电话
     */
    private String personTel;

    /**
     * 人员部门
     */
    private String personDept;

    /**
     * 人员岗位
     */
    private String personPost;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    private Long delFlag;


}
