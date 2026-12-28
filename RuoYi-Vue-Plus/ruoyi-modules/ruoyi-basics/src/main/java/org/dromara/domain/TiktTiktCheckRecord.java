package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 作业票抽查记录对象 tikt_tikt_check_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tikt_tikt_check_record")
public class TiktTiktCheckRecord extends TenantEntity {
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
     * 作业类型:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 抽查人员
     */
    private String checker;

    /**
     * 检查位置
     */
    private String checkPosition;

    /**
     * 是否必须现场监督作业：1=是0=否
     */
    private Long xcjd;

    /**
     * 风险辨识结果准确度:4=准确3=基本准确2=部分不准确1=不准确
     */
    private Long riskResult;

    /**
     * 安全措施落实4=全面落实3=基本落实2=部分落实1=未落实
     */
    private Long measureResult;

    /**
     * 特殊作业结果:1=合格0不合格【风险辨识准确度 * 安全措施落实】>=9
     */
    private Long tiktResult;

    /**
     * 有无违章:0=无1=有
     */
    private Long isViolation;

    /**
     * 违章人员
     */
    private String violationPerson;

    /**
     * 违章类型[多选]:1=票证过期2=未经审批擅自作业3=监护人离岗4=作业人员无证上岗5=交底不到位6=不正确佩戴防护用品7=未做风险辨识8=违章指挥、强令冒险作业9=擅自改变作业方案
     */
    private String violationType;

    /**
     * 有无隐患:0=无1=有
     */
    private Long isDanger;

    /**
     * 隐患名称
     */
    private String dangerName;

    /**
     * 隐患描述
     */
    private String dangerContent;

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
