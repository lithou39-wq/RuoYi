package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 重点监管化学品信息对象 base_sds
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_sds")
public class BaseSds extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 化学品名称【唯一】
     */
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
    private Long chemicalType;

    /**
     * 化学品状态1：固态、2：液态、3：气态
     */
    private Long chemicalStatus;

    /**
     * 作用1:原料、2:中间产品、3:产品、4:副产品;
     */
    private Long chemicalFunction;

    /**
     * 最大储存量(顿/方)
     */
    private BigDecimal reserve;

    /**
     * 产品生产能力(顿/方)
     */
    private BigDecimal capacity;

    /**
     * 产品最大储量(顿/方)
     */
    private BigDecimal annualMaxCapacity;

    /**
     * 实际存储量(顿/方)
     */
    private BigDecimal actualCapacity;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
