package org.dromara.domain.bo;

import org.dromara.domain.BaseSds;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 重点监管化学品信息业务对象 base_sds
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseSds.class, reverseConvertGenerate = false)
public class BaseSdsBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 化学品名称【唯一】
     */
    @NotBlank(message = "化学品名称【唯一】不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "化学品类型1:产品、2:中间产品、3:进口化学品、4:原料;不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long chemicalType;

    /**
     * 化学品状态1：固态、2：液态、3：气态
     */
    private Long chemicalStatus;

    /**
     * 作用1:原料、2:中间产品、3:产品、4:副产品;
     */
    @NotNull(message = "作用1:原料、2:中间产品、3:产品、4:副产品;不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long chemicalFunction;

    /**
     * 最大储存量(顿/方)
     */
    @NotNull(message = "最大储存量(顿/方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal reserve;

    /**
     * 产品生产能力(顿/方)
     */
    @NotNull(message = "产品生产能力(顿/方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal capacity;

    /**
     * 产品最大储量(顿/方)
     */
    @NotNull(message = "产品最大储量(顿/方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal annualMaxCapacity;

    /**
     * 实际存储量(顿/方)
     */
    @NotNull(message = "实际存储量(顿/方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal actualCapacity;


    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
