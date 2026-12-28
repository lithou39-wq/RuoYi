package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 应急避难场所 同步DTO
 */
@Data
public class EmeEmeShelterSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空")
    private String areaCode;

    /**
     * 避难场所编码
     */
    @NotBlank(message = "避难场所编码不能为空")
    private String shelterCode;

    /**
     * 避难场所名称
     */
    @NotBlank(message = "避难场所名称不能为空")
    private String shelterName;

    /**
     * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
     */
    @NotNull(message = "避难场所级别不能为空")
    private Long shelterLevel;

    /**
     * 避难场所类型1=公园2=绿地3=绿地4=学校操场5=地下空间6=体育场馆8=停车场9=其它空地
     */
    @NotNull(message = "避难场所类型不能为空")
    private Long shelterType;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空")
    private String address;

    /**
     * 容纳人数
     */
    @NotNull(message = "容纳人数不能为空")
    private Long capacity;

    /**
     * 有效避难面积(㎡)
     */
    @NotNull(message = "有效避难面积(㎡)不能为空")
    private BigDecimal area;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String leaderTel;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
