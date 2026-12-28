package org.dromara.domain.bo;

import org.dromara.domain.UtilitiesInstrument;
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
 * 公用工程仪信息业务对象 utilities_instrument
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UtilitiesInstrument.class, reverseConvertGenerate = false)
public class UtilitiesInstrumentBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 设备编号
     */
    @NotBlank(message = "设备编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentCode;

    /**
     * 仪表名称
     */
    @NotBlank(message = "仪表名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentName;

    /**
     * 仪表编号
     */
    @NotBlank(message = "仪表编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentCode;

    /**
     * 仪表位置
     */
    @NotBlank(message = "仪表位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentLocation;

    /**
     * 安装时间
     */
    @NotNull(message = "安装时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date instrumentDate;

    /**
     * 仪表状态1=启用0=停用
     */
    @NotNull(message = "仪表状态1=启用0=停用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long instrumentStatus;

    /**
     * 仪表品牌
     */
    @NotBlank(message = "仪表品牌不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentBrand;

    /**
     * 仪表型号
     */
    @NotBlank(message = "仪表型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentModel;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
