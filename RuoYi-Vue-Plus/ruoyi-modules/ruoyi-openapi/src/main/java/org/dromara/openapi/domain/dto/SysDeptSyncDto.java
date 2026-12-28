package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

@Data
public class SysDeptSyncDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private Long parentId;
    private String deptName;
    private String deptCategory;
    private Integer orderNum;
    private Long leader;
    private String phone;
    private String email;
    private String status;
    private String delFlag;

    /**
     * 外部系统传递的父级部门 externalId (优先使用该字段进行外键映射)
     */
    private String extParentId;
}
