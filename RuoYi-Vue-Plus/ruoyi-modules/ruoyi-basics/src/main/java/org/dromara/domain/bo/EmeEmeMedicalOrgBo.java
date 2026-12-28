package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeMedicalOrg;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 医疗机构资源业务对象 eme_eme_medical_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeMedicalOrg.class, reverseConvertGenerate = false)
public class EmeEmeMedicalOrgBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalName;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
     */
    @NotNull(message = "机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hospitalType;

    /**
     * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
     */
    @NotNull(message = "机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long institutionLevel;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderTel;

    /**
     * 固定电话
     */
    @NotBlank(message = "固定电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String landline;

    /**
     * 床位数
     */
    private Long bedsNum;

    /**
     * 救护车数量
     */
    private Long ambulancesNum;

    /**
     * 医院简介
     */
    private String introduction;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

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
