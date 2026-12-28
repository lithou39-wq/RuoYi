package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktGasAnalysis;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 气体分析数据业务对象 tikt_tikt_gas_analysis
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktGasAnalysis.class, reverseConvertGenerate = false)
public class TiktTiktGasAnalysisBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    private Long ticketType;

    /**
     * 特殊作业基础信息id
     */
    @NotNull(message = "特殊作业基础信息id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketId;

    /**
     * 采样分析部位1=上部2=中部3=下部
     */
    @NotNull(message = "采样分析部位1=上部2=中部3=下部不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long analysisSite;

    /**
     * 采样地点
     */
    @NotBlank(message = "采样地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sampPosition;

    /**
     * 气体名称
     */
    @NotBlank(message = "气体名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String gasName;

    /**
     * 合理标准【气体上限-下限】
     */
    @NotBlank(message = "合理标准【气体上限-下限】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String eligibility;

    /**
     * 气体cas号
     */
    @NotBlank(message = "气体cas号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String gasCash;

    /**
     * 气体类型1=有毒2=可燃3=氧气
     */
    @NotNull(message = "气体类型1=有毒2=可燃3=氧气不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long gasType;

    /**
     * 采样时间
     */
    @NotNull(message = "采样时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sampTime;

    /**
     * 分析结果:1=合格2=不合格
     */
    @NotNull(message = "分析结果:1=合格2=不合格不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long analyticResult;

    /**
     * 分析人
     */
    @NotBlank(message = "分析人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assayer;

    /**
     * 签名
     */
    @NotBlank(message = "签名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sign;

    /**
     * 采集数值
     */
    @NotBlank(message = "采集数值不能为空", groups = { AddGroup.class, EditGroup.class })
    private String value;

    /**
     * 分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol
     */
    @NotNull(message = "分析结果单位:1=% 2=ppm 3=mg/m³ 4=%VOL5=%LEL6=%UEL7=L/mol8=m³/mol不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unit;



    /**
     * 租户编号
     */
    private String tenantId;
}
