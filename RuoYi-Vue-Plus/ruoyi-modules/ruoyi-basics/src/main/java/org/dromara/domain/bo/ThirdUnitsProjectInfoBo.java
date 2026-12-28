package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsProjectInfo;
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
 * 第三方单位项目基本信息业务对象 third_units_project_info
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsProjectInfo.class, reverseConvertGenerate = false)
public class ThirdUnitsProjectInfoBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目编号
     */
    @NotBlank(message = "项目编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectCode;

    /**
     * 项目名称
     */
    @NotBlank(message = "项目名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectName;

    /**
     * 第三方单位id
     */
    @NotNull(message = "第三方单位id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitId;

    /**
     * 项目负责人
     */
    @NotBlank(message = "项目负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String owner;

    /**
     * 负责人联系方式
     */
    @NotBlank(message = "负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownerTel;

    /**
     * 项目状态：1=立项2=施工3=结束
     */
    @NotNull(message = "项目状态：1=立项2=施工3=结束不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long projectStatus;

    /**
     * 备案机关
     */
    private String filingAuthority;

    /**
     * 项目开始时间
     */
    @NotNull(message = "项目开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 项目结束时间
     */
    @NotNull(message = "项目结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endTime;

    /**
     * 项目投资总额（万元）
     */
    private String projectMoney;

    /**
     * 项目地址
     */
    private String projectAddress;

    /**
     * 项目规模及内容
     */
    private String projectContent;



    /**
     * 租户编号
     */
    private String tenantId;
}
