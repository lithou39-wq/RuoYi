package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeSdsBaseInfoRel;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 危化品基础信息业务对象 eme_eme_sds_base_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeSdsBaseInfoRel.class, reverseConvertGenerate = false)
public class EmeEmeSdsBaseInfoRelBo extends BaseEntity {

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
     * 英文名
     */
    private String englishName;

    /**
     * 分子式
     */
    private String molecularFormula;

    /**
     * 相对分子质量
     */
    private String relativeMolecularMass;

    /**
     * 化学品推荐和限制
     */
    private String recommendedRestricted;

    /**
     * 是否重点监管 0：否，1：是
     */
    private Long supervisionStatus;

    /**
     * 是否特别管控 0：否，1：是
     */
    private Long controlStatus;

    /**
     * 是否易制毒 0：否，1：是
     */
    private Long poisonStatus;

    /**
     * 是否剧毒 0：否，1：是
     */
    private Long toxicStatus;

    /**
     * 是否易制爆 0：否，1：是
     */
    private Long blastingStatus;

    /**
     * 危险情况概述
     */
    private String dangerDesc;

    /**
     * ghs危险类别
     */
    private String ghsDangerType;

    /**
     * 补充危险类别
     */
    private String replenishDangerType;

    /**
     * 物理化学危险
     */
    private String physicalChemicalDanger;

    /**
     * 健康危险
     */
    private String healthDanger;

    /**
     * 环境危害
     */
    private String environmentalHazards;

    /**
     * 是否混合物 0：否，1：是
     */
    private Long mixtureStatus;

    /**
     * 组成物质
     */
    private String constituentSubstance;



    /**
     * 租户编号
     */
    private String tenantId;
}
