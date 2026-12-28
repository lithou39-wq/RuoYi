package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 应急避难场所对象 eme_eme_shelter
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_shelter")
public class EmeEmeShelter extends TenantEntity {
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
     * 所属行政区划
     */
    private String areaCode;

    /**
     * 避难场所编码
     */
    private String shelterCode;

    /**
     * 避难场所名称
     */
    private String shelterName;

    /**
     * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
     */
    private Long shelterLevel;

    /**
     * 避难场所类型1=公园2=绿地3=绿地4=学校操场5=地下空间6=体育场馆8=停车场9=其它空地
     */
    private Long shelterType;

    /**
     * 地址
     */
    private String address;

    /**
     * 容纳人数
     */
    private Long capacity;

    /**
     * 有效避难面积(㎡)
     */
    private BigDecimal area;

    /**
     * 负责人
     */
    private String leader;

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
