package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeSdsOtherInfoRel;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 危化品其他信息业务对象 eme_eme_sds_other_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeSdsOtherInfoRel.class, reverseConvertGenerate = false)
public class EmeEmeSdsOtherInfoRelBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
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
     * 租户编号
     */
    private String tenantId;
}
