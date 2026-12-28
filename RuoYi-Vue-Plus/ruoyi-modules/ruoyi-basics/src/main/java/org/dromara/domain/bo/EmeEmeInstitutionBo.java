package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeInstitution;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 应急机构业务对象 eme_eme_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeInstitution.class, reverseConvertGenerate = false)
public class EmeEmeInstitutionBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 机构编码
     */
    @NotBlank(message = "机构编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String institutionCode;

    /**
     * 机构名称
     */
    @NotBlank(message = "机构名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String institutionName;

    /**
     * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
     */
    @NotNull(message = "机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long type;

    /**
     * 机构级别1=国家级2=省级3=市级4=县级5=企业
     */
    @NotNull(message = "机构级别1=国家级2=省级3=市级4=县级5=企业不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long leve;

    /**
     * 应急组织职责
     */
    @NotBlank(message = "应急组织职责不能为空", groups = { AddGroup.class, EditGroup.class })
    private String duty;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leader;

    /**
     * 负责人手机号
     */
    @NotBlank(message = "负责人手机号不能为空", groups = { AddGroup.class, EditGroup.class })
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
