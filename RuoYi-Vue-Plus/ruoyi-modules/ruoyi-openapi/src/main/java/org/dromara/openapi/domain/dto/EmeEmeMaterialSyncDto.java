package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 应急物资信息 同步DTO
 */
@Data
public class EmeEmeMaterialSyncDto {

    /**
     * 企业侧唯一ID(externalId)
     */
    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    /**
     * 删除标志
     */
    private String delFlag = "0";

    /**
     * 物资名称
     */
    @NotBlank(message = "物资名称不能为空")
    private String materialName;

    /**
     * 物资编码
     */
    @NotBlank(message = "物资编码不能为空")
    private String materialCode;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空")
    private String areaCode;

    /**
     * 物资大类。参考物资在GB/T 38565 中的分类信息。
     */
    @NotBlank(message = "物资大类不能为空")
    private String materialOneType;

    /**
     * 物资小类。参考物资在GB/T 38565 中的分类信息。
     */
    @NotBlank(message = "物资小类不能为空")
    private String materialTwoType;

    /**
     * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
     */
    @NotNull(message = "用途不能为空")
    private Long materialUse;

    /**
     * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
     */
    @NotNull(message = "物资状态不能为空")
    private Long materialStatus;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空")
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
    @NotBlank(message = "存储和运输要求不能为空")
    private String storageTransportRequirement;

    /**
     * 存放位置。物资存放位置信息描述。
     */
    @NotBlank(message = "存放位置不能为空")
    private String address;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 联系方式
     */
    @NotBlank(message = "联系方式不能为空")
    private String leaderTel;

    /**
     * 部门ID
     */
    private Long deptId;

}
