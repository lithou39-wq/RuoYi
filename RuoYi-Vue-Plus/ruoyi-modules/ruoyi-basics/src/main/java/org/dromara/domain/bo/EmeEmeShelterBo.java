package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeShelter;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 应急避难场所业务对象 eme_eme_shelter
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeShelter.class, reverseConvertGenerate = false)
public class EmeEmeShelterBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 所属行政区划
     */
    @NotBlank(message = "所属行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 避难场所编码
     */
    @NotBlank(message = "避难场所编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shelterCode;

    /**
     * 避难场所名称
     */
    @NotBlank(message = "避难场所名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shelterName;

    /**
     * 避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）
     */
    @NotNull(message = "避难场所级别1=紧急避难场所（避难时长1天内）2=短期避难场所（避难时长2-14天内）3=长期避难场所（避难时长15-180天内）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long shelterLevel;

    /**
     * 避难场所类型1=公园2=绿地3=绿地4=学校操场5=地下空间6=体育场馆8=停车场9=其它空地
     */
    @NotNull(message = "避难场所类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long shelterType;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 容纳人数
     */
    @NotNull(message = "容纳人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long capacity;

    /**
     * 有效避难面积(㎡)
     */
    @NotNull(message = "有效避难面积(㎡)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal area;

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
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;



    /**
     * 租户编号
     */
    private String tenantId;
}
