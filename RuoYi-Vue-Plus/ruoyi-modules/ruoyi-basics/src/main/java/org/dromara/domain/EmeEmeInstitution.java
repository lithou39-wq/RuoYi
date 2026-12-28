package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 应急机构对象 eme_eme_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_institution")
public class EmeEmeInstitution extends TenantEntity {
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
     * 机构编码
     */
    private String institutionCode;

    /**
     * 机构名称
     */
    private String institutionName;

    /**
     * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
     */
    private Long type;

    /**
     * 机构级别1=国家级2=省级3=市级4=县级5=企业
     */
    private Long leve;

    /**
     * 应急组织职责
     */
    private String duty;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 负责人手机号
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
