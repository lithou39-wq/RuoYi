package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeProtectionPlace;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 重点防护目标业务对象 eme_eme_protection_place
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeProtectionPlace.class, reverseConvertGenerate = false)
public class EmeEmeProtectionPlaceBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 防护目标名称编码
     */
    @NotBlank(message = "防护目标名称编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String placeCode;

    /**
     * 防护目标名称名称
     */
    @NotBlank(message = "防护目标名称名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String placeName;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
     */
    @NotNull(message = "防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long placeType;

    /**
     * 人口密度1=人数<30;2=30<=人数<100;3=人数≥100
     */
    @NotNull(message = "人口密度1=人数<30;2=30<=人数<100;3=人数≥100不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long populationDensity;

    /**
     * 是否高敏感场所1=是0否
     */
    @NotNull(message = "是否高敏感场所1=是0否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isKeyPlace;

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
