package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeAccidenttResubmit;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 事故续报记录业务对象 eme_eme_accidentt_resubmit
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeAccidenttResubmit.class, reverseConvertGenerate = false)
public class EmeEmeAccidenttResubmitBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 事故id
     */
    private Long accidentId;

    /**
     * 事故现场图片
     */
    @NotBlank(message = "事故现场图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accidentPic;

    /**
     * 事故最新情况
     */
    @NotBlank(message = "事故最新情况不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 租户编号
     */
    private String tenantId;
}
