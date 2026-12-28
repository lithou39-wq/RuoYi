package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 应急救援队伍对象 eme_eme_team
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_team")
public class EmeEmeTeam extends TenantEntity {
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
     * 队伍所属行政区划
     */
    private String areaCode;

    /**
     * 队伍编码
     */
    private String unitCode;

    /**
     * 队伍名称
     */
    private String unitName;

    /**
     * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
     */
    private Long unitType;

    /**
     * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
     */
    private Long unitSize;

    /**
     * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
     */
    private Long goodAccidentType;

    /**
     * 标准化等级1=一级2=二级3=三级4=特级5=其他
     */
    private Long standardLevel;

    /**
     * 成立日期
     */
    private Date establishDate;

    /**
     * 值班室电话
     */
    private String dutyTel;

    /**
     * 总人数
     */
    private Long total;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 负责人手机号
     */
    private String leaderTel;

    /**
     * 地址
     */
    private String address;

    /**
     * 主要装备描述
     */
    private String mainEquipment;

    /**
     * 专长描述
     */
    private String specialtyDescription;

    /**
     * 救援经历
     */
    private String rescueExperience;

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
