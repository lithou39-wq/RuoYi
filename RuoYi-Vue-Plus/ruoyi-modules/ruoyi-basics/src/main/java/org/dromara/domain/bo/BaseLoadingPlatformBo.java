package org.dromara.domain.bo;

import org.dromara.domain.BaseLoadingPlatform;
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
 * 装卸台信息业务对象 base_loading_platform
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseLoadingPlatform.class, reverseConvertGenerate = false)
public class BaseLoadingPlatformBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 装卸台名称
     */
    @NotBlank(message = "装卸台名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String loadingPlatformName;

    /**
     * 装卸台编码
     */
    @NotBlank(message = "装卸台编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String loadingPlatformCode;

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
     */
    @NotNull(message = "装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long storeType;

    /**
     * 投产日期
     */
    private Date startDate;

    /**
     * 建设日期
     */
    private Date buildDate;

    /**
     * 装卸物质名称
     */
    private String casName;

    /**
     * CAS 号
     */
    private String casNo;

    /**
     * 所在位置
     */
    @NotBlank(message = "所在位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 使用状态0=停用1=在用
     */
    @NotNull(message = "使用状态0=停用1=在用不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long runningStatus;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
