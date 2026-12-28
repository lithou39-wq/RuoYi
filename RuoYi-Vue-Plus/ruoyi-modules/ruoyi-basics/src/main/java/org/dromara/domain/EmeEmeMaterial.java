package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应急物资信息对象 eme_eme_material
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_material")
public class EmeEmeMaterial extends TenantEntity {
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
     * 物资名称
     */
    private String materialName;

    /**
     * 物资编码
     */
    private String materialCode;

    /**
     * 所属行政区划
     */
    private String areaCode;

    /**
     * 物资大类。参考物资在GB/T 38565 中的分类信息。
     */
    private String materialOneType;

    /**
     * 物资小类。参考物资在GB/T 38565 中的分类信息。
     */
    private String materialTwoType;

    /**
     * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
     */
    private Long materialUse;

    /**
     * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
     */
    private Long materialStatus;

    /**
     * 数量
     */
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
    private String storageTransportRequirement;

    /**
     * 存放位置。物资存放位置信息描述。
     */
    private String address;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系方式
     */
    private String leaderTel;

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
