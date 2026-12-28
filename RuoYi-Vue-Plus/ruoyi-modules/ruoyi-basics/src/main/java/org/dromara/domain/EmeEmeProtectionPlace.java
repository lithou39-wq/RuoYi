package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 重点防护目标对象 eme_eme_protection_place
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_protection_place")
public class EmeEmeProtectionPlace extends TenantEntity {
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
     * 防护目标名称编码
     */
    private String placeCode;

    /**
     * 防护目标名称名称
     */
    private String placeName;

    /**
     * 所属行政区划
     */
    private String areaCode;

    /**
     * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
     */
    private Long placeType;

    /**
     * 人口密度1=人数<30;2=30<=人数<100;3=人数≥100
     */
    private Long populationDensity;

    /**
     * 是否高敏感场所1=是0否
     */
    private Long isKeyPlace;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系方式
     */
    private String leaderTel;

    /**
     * 地址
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
