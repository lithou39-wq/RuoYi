package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 事故续报记录对象 eme_eme_accidentt_resubmit
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_accidentt_resubmit")
public class EmeEmeAccidenttResubmit extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 事故id
     */
    private Long accidentId;

    /**
     * 事故现场图片
     */
    private String accidentPic;

    /**
     * 事故最新情况
     */
    private String accidentLastSituation;

    /**
     * 死亡人数
     */
    private Long deathToll;

    /**
     * 重伤人数
     */
    private Long seriouslyInjuredNumber;

    /**
     * 轻伤人数
     */
    private Long minorInjuriesNumber;

    /**
     * 失踪人数
     */
    private Long missingNumber;

    /**
     * 受困人数
     */
    private Long trappedNumber;

    /**
     * 影响半径(米)
     */
    private Long radiusInfluence;

    /**
     * 经济损失(万元)
     */
    private Long lossEconomic;

    /**
     * 损失程度描述
     */
    private String lossDegreeDesc;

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
