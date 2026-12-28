package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeMaterial;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应急物资信息业务对象 eme_eme_material
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeMaterial.class, reverseConvertGenerate = false)
public class EmeEmeMaterialBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 物资名称
     */
    @NotBlank(message = "物资名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String materialName;

    /**
     * 物资编码
     */
    @NotBlank(message = "物资编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String materialCode;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 物资大类。参考物资在GB/T 38565 中的分类信息。
     */
    @NotBlank(message = "物资大类。参考物资在GB/T 38565 中的分类信息。不能为空", groups = { AddGroup.class, EditGroup.class })
    private String materialOneType;

    /**
     * 物资小类。参考物资在GB/T 38565 中的分类信息。
     */
    @NotBlank(message = "物资小类。参考物资在GB/T 38565 中的分类信息。不能为空", groups = { AddGroup.class, EditGroup.class })
    private String materialTwoType;

    /**
     * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
     */
    @NotNull(message = "用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long materialUse;

    /**
     * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
     */
    @NotNull(message = "物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long materialStatus;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long number;

    /**
     * 物资仓库ID
     */
    private Long emeWarehouseId;

    /**
     * 应急队伍ID
     */
    private Long emeTeamId;

    /**
     * 存储和运输要求
     */
    @NotBlank(message = "存储和运输要求不能为空", groups = { AddGroup.class, EditGroup.class })
    private String storageTransportRequirement;

    /**
     * 存放位置。物资存放位置信息描述。
     */
    @NotBlank(message = "存放位置。物资存放位置信息描述。不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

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
     * 租户编号
     */
    private String tenantId;
}
