package org.dromara.domain.bo;

import org.dromara.domain.UtilitiesInstrumentData;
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
 * 公用工程数据在线检测业务对象 utilities_instrument_data
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UtilitiesInstrumentData.class, reverseConvertGenerate = false)
public class UtilitiesInstrumentDataBo extends BaseEntity {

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
     * 仪表编号
     */
    @NotBlank(message = "仪表编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String instrumentCode;

    /**
     * 抄表时间
     */
    @NotNull(message = "抄表时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date instrumentDate;

    /**
     * 表值
     */
    @NotBlank(message = "表值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clock;



    /**
     * 租户编号
     */
    private String tenantId;
}
