package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsBlacklistPerson;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 黑名单管理-人员业务对象 third_units_blacklist_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsBlacklistPerson.class, reverseConvertGenerate = false)
public class ThirdUnitsBlacklistPersonBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 拉黑原因
     */
    @NotBlank(message = "拉黑原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String blackCause;

    /**
     * 第三方单位ID
     */
    @NotNull(message = "第三方单位ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 第三方单位编码
     */
    @NotBlank(message = "第三方单位编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdUnitCode;

    /**
     * 第三方单位人员ID
     */
    @NotNull(message = "第三方单位人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitPersonId;

    /**
     * 黑名单开始日期
     */
    @NotNull(message = "黑名单开始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date blackListStart;

    /**
     * 黑名单结束日期
     */
    @NotNull(message = "黑名单结束日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date blackListEnd;

    /**
     * 黑名单状态：1=正常2=已拉黑
     */
    private Long blackStatus;

    /**
     * 到期恢复
     */
    private String expirationRecovery;



    /**
     * 租户编号
     */
    private String tenantId;
}
