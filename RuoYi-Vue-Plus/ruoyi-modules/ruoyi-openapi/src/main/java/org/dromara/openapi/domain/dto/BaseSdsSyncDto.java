package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseSds 同步DTO
 */
@Data
public class BaseSdsSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 化学品名称【唯一】
     */
    @NotBlank(message = "化学品名称【唯一】不能为空")
    private String sdsName;

    /**
     * CAS号【唯一】
     */
    private String casNo;

    /**
     * 别名
     */
    private String alias;

    /**
     * 英文名
     */
    private String englishName;

    /**
     * 是否重点监管 0：否1：是
     */
    private Long keySupervisionStatus;

    /**
     * 是否易制毒 0：否1：是
     */
    private Long makePoisonStatus;

    /**
     * 是否剧毒 0：否1：是
     */
    private Long hypertoxicStatus;

    /**
     * 是否易制爆 0：否1：是
     */
    private Long explosiveStatus;

    /**
     * 化学品类型1:产品、2:中间产品、3:进口化学品、4:原料;
     */
    @NotNull(message = "化学品类型1:产品、2:中间产品、3:进口化学品、4:原料;不能为空")
    private Long chemicalType;

    /**
     * 化学品状态1：固态、2：液态、3：气态
     */
    private Long chemicalStatus;

    /**
     * 作用1:原料、2:中间产品、3:产品、4:副产品;
     */
    @NotNull(message = "作用1:原料、2:中间产品、3:产品、4:副产品;不能为空")
    private Long chemicalFunction;

    /**
     * 最大储存量(顿/方)
     */
    @NotNull(message = "最大储存量(顿/方)不能为空")
    private BigDecimal reserve;

    /**
     * 产品生产能力(顿/方)
     */
    @NotNull(message = "产品生产能力(顿/方)不能为空")
    private BigDecimal capacity;

    /**
     * 产品最大储量(顿/方)
     */
    @NotNull(message = "产品最大储量(顿/方)不能为空")
    private BigDecimal annualMaxCapacity;

    /**
     * 实际存储量(顿/方)
     */
    @NotNull(message = "实际存储量(顿/方)不能为空")
    private BigDecimal actualCapacity;

}
