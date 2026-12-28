package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急消防设施对象 eme_eme_consumption_facility
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_consumption_facility")
public class EmeEmeConsumptionFacility extends TenantEntity {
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
     * 设施编码
     */
    private String facilityCode;

    /**
     * 设施名称
     */
    private String facilityName;

    /**
     * 设施类型1=建筑防火及疏散设施2=移动式灭火器材3=消防及给水4=其他灭火系统5=高、中倍数泡沫灭火系统6=蒸汽灭火系统7=自动喷水与灭火系统8=火灾自动报警系统9=防烟及排烟设施10=电器与通讯11=低倍数泡沫灭火系统12=气体自动灭火系统13=水喷雾自动灭火系统
     */
    private Long facilityType;

    /**
     * 数量
     */
    private Long number;

    /**
     * 单位1=个2=袋3=包4=件5=套6=公斤7=其他
     */
    private Long unit;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系方式
     */
    private String leaderTel;

    /**
     * 出厂日期
     */
    private Date manufacturingDate;

    /**
     * 使用期限
     */
    private Date validityDate;

    /**
     * 生产厂家
     */
    private String manufacturer;

    /**
     * 详细地址
     */
    private String address;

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
