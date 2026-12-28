package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

/**
 * 应急机构 同步DTO
 */
@Data
public class EmeEmeInstitutionSyncDto {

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
     * 机构编码
     */
    @NotBlank(message = "机构编码不能为空")
    private String institutionCode;

    /**
     * 机构名称
     */
    @NotBlank(message = "机构名称不能为空")
    private String institutionName;

    /**
     * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
     */
    @NotNull(message = "机构类型不能为空")
    private Long type;

    /**
     * 机构级别1=国家级2=省级3=市级4=县级5=企业
     */
    @NotNull(message = "机构级别不能为空")
    private Long leve;

    /**
     * 应急组织职责
     */
    @NotBlank(message = "应急组织职责不能为空")
    private String duty;

    /**
     * 负责人
     */
    @NotBlank(message = "负责人不能为空")
    private String leader;

    /**
     * 负责人手机号
     */
    @NotBlank(message = "负责人手机号不能为空")
    private String leaderTel;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空")
    private String geo;

    /**
     * 部门ID
     */
    private Long deptId;

}
