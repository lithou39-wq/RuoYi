package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 气体分析数据对象 tikt_tikt_gas_analysis
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tikt_tikt_gas_analysis")
public class TiktTiktGasAnalysis extends TenantEntity {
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
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 采样分析部位1=上部2=中部3=下部
     */
    private Long analysisSite;

    /**
     * 采样地点
     */
    private String sampPosition;

    /**
     * 气体名称
     */
    private String gasName;

    /**
     * 合理标准【气体上限-下限】
     */
    private String eligibility;

    /**
     * 气体cas号
     */
    private String gasCash;

    /**
     * 气体类型1=有毒2=可燃3=氧气
     */
    private Long gasType;

    /**
     * 采样时间
     */
    private Date sampTime;

    /**
     * 分析结果:1=合格2=不合格
     */
    private Long analyticResult;

    /**
     * 分析人
     */
    private String assayer;

    /**
     * 签名
     */
    private String sign;

    /**
     * 采集数值
     */
    private String value;

    /**
     * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
     */
    private Long unit;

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
