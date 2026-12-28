package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 医疗机构资源对象 eme_eme_medical_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_medical_org")
public class EmeEmeMedicalOrg extends TenantEntity {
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
     * 医院名称
     */
    private String hospitalName;

    /**
     * 所属行政区划
     */
    private String areaCode;

    /**
     * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
     */
    private Long hospitalType;

    /**
     * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
     */
    private Long institutionLevel;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系方式
     */
    private String leaderTel;

    /**
     * 固定电话
     */
    private String landline;

    /**
     * 床位数
     */
    private Long bedsNum;

    /**
     * 救护车数量
     */
    private Long ambulancesNum;

    /**
     * 医院简介
     */
    private String introduction;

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
