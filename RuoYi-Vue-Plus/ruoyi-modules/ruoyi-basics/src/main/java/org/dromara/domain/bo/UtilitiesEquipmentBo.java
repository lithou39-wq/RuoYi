package org.dromara.domain.bo;

import org.dromara.domain.UtilitiesEquipment;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 公用工程设备信息业务对象 utilities_equipment
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UtilitiesEquipment.class, reverseConvertGenerate = false)
public class UtilitiesEquipmentBo extends BaseEntity {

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
     * 设备名称
     */
    @NotBlank(message = "设备名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentName;

    /**
     * 设备类型1=锅炉设备2=制冷冷水设备3=冷却循环设备4=空压及气体设备5=给排水水泵设备6=纯水 / 水处理设备7=变配电电气设备8=通风除尘设备9=环保废气污水设备10=消防公用设备11=采暖换热设备12=其他设备
     */
    @NotNull(message = "设备类型1=锅炉设备2=制冷冷水设备3= 冷却循环设备4=空压及气体设备5= 给排水水泵设备6=纯水 / 水处理设备7= 变配电电气设备8= 通风除尘设备9= 环保废气污水设备10= 消防公用设备11=采暖换热设备12=其他设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentType;

    /**
     * 设备位置
     */
    @NotBlank(message = "设备位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentLocation;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
    @NotNull(message = "设备状态 1-运行、2-停用、3-备用、4-维修、5-待修不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long equipmentStatus;

    /**
     * 设备厂家
     */
    @NotBlank(message = "设备厂家不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentFactory;

    /**
     * 设备型号
     */
    @NotBlank(message = "设备型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String equipmentModel;

    /**
     * 责任人
     */
    @NotBlank(message = "责任人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderPerson;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderTel;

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
