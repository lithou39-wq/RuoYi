package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 危化品其他信息对象 eme_eme_sds_other_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_sds_other_info_rel")
public class EmeEmeSdsOtherInfoRel extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * sds_id
     */
    private Long sdsId;

    /**
     * 废弃化学品处置
     */
    private String disposalWasteChemicals;

    /**
     * 污染包装物处置
     */
    private String disposalContaminatedPackaging;

    /**
     * 废弃注意事项
     */
    private String abandonmentPrecautions;

    /**
     * 联合国危险货物编号
     */
    private String unDangerGoodsNumber;

    /**
     * 联合国运输名称
     */
    private String unShippingName;

    /**
     * 联合国危险性分类
     */
    private String unHazardClassification;

    /**
     * 包装类别
     */
    private String packingCategory;

    /**
     * 包装方法
     */
    private String packagingMethod;

    /**
     * 海洋污染物 0：否，1：是
     */
    private Long marinePollutantStatus;

    /**
     * 运输注意事项
     */
    private String precautionsTransportation;

    /**
     * 法规信息
     */
    private String regulatoryInformation;

    /**
     * 缩略语注释
     */
    private String abbreviationNotes;

    /**
     * 其他信息
     */
    private String otherInformation;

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
