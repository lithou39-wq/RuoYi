package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 危化品基础信息对象 eme_eme_sds_base_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_sds_base_info_rel")
public class EmeEmeSdsBaseInfoRel extends TenantEntity {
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
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
