package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 禁限控目录 同步DTO
 */
@Data
public class ParkBanSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 产品名称
     */
    @NotBlank(message = "产品名称不能为空")
    private String productName;

    /**
     * 产品别名
     */
    @NotBlank(message = "产品别名不能为空")
    private String productAlias;

    /**
     * 产品类型：1=化学品；2=工艺；3=装置；4=其他
     */
    @NotNull(message = "产品类型：1=化学品；2=工艺；3=装置；4=其他不能为空")
    private Long productType;

    /**
     * 目录类型：1=禁止；2=限控
     */
    @NotBlank(message = "目录类型：1=禁止；2=限控不能为空")
    private String catalogType;

    /**
     * 描述
     */
    @NotBlank(message = "描述不能为空")
    private String description;

    /**
     * 备注
     */
    private String remark;

    /**
     * 附件【5个】
     */
    private String attachment;

    /**
     * 部门ID
     */
    private Long deptId;

}
