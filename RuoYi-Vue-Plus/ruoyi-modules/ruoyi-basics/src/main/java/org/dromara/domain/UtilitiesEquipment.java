package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 公用工程设备信息对象 utilities_equipment
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("utilities_equipment")
public class UtilitiesEquipment extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 设备编号
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 设备类型1=锅炉设备2=制冷冷水设备3=冷却循环设备4=空压及气体设备5=给排水水泵设备6=纯水 / 水处理设备7=变配电电气设备8=通风除尘设备9=环保废气污水设备10=消防公用设备11=采暖换热设备12=其他设备
     */
    private Long equipmentType;

    /**
     * 设备位置
     */
    private String equipmentLocation;

    /**
     * 设备状态 1-运行、2-停用、3-备用、4-维修、5-待修
     */
    private Long equipmentStatus;

    /**
     * 设备厂家
     */
    private String equipmentFactory;

    /**
     * 设备型号
     */
    private String equipmentModel;

    /**
     * 责任人
     */
    private String leaderPerson;

    /**
     * 联系方式
     */
    private String leaderTel;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
