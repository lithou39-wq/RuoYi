package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsProjectContract;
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
 * 第三方单位项目合同业务对象 third_units_project_contract
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsProjectContract.class, reverseConvertGenerate = false)
public class ThirdUnitsProjectContractBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方单位项目
     */
    @NotNull(message = "第三方单位项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitProjectId;

    /**
     * 合同名称
     */
    @NotBlank(message = "合同名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contractName;

    /**
     * 合同时间
     */
    @NotNull(message = "合同时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sginDate;

    /**
     * 合同附件
     */
    @NotBlank(message = "合同附件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contractFile;



    /**
     * 租户编号
     */
    private String tenantId;
}
