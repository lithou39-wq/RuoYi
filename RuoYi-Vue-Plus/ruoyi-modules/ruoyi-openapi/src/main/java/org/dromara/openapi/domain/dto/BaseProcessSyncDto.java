package org.dromara.openapi.domain.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.math.BigDecimal;

/**
 * BaseProcess 同步DTO
 */
@Data
public class BaseProcessSyncDto {

    @NotBlank(message = "企业侧唯一ID(externalId)不能为空")
    private String externalId;

    private String delFlag = "0";

    /**
     * 工艺名称
     */
    @NotBlank(message = "工艺名称不能为空")
    private String processName;

    /**
     * 工艺编码
     */
    @NotBlank(message = "工艺编码不能为空")
    private String processCode;

    /**
     * 是否重点监管化工工艺0:否、1：是
     */
    @NotNull(message = "是否重点监管化工工艺0:否、1：是不能为空")
    private Long isKeyCrafts;

    /**
     * 是否满足国家规定的要求0:否、1：是
     */
    @NotNull(message = "是否满足国家规定的要求0:否、1：是不能为空")
    private Long isKeyCountryNeed;

    /**
     * 工艺类型:1=光气及光气化工艺2=电解工艺（氯碱）3=氯化工艺4=硝化工艺5=合成氨工艺6=裂解（裂化）工艺7氟化工艺8=加氢工艺9=重氮化工艺10=氧化工艺11=过氧化工艺12=胺基化工艺13=磺化工艺14=聚合工艺15=烷基化工艺16=新型煤化工工艺17=电石生产工艺18=偶氮化工艺
     */
    private Long processType;

    /**
     * 投用时间
     */
    private Date useDate;

    /**
     * 重点监控工艺参数
     */
    private String processParameters;

    /**
     * 工艺危险特点
     */
    private String processHazardPoint;

    /**
     * 自动控制措施
     */
    private String controlMeasure;

    /**
     * 最终产品
     */
    private String finalProduct;

    /**
     * 最终产品1：固体、2：液体、3：气体
     */
    private Long finalMaterialForm;

    /**
     * 中间产品
     */
    private String intermediateProduct;

    /**
     * 中间产品物质形态1：固体、2：液体、3：气体
     */
    private Long intermediateMaterialForm;

    /**
     * 设计单位
     */
    private String designUnits;

    /**
     * 反应连续性0：间接性操作，1：半连续操作、2：连续操作
     */
    private Long continuity;

    /**
     * 控制方式0：温度压力联锁、1：安全阀、2：防爆片、3：进料紧急切断、4：报警
     */
    private Long controlMode;

    /**
     * 偏离正常工况后果的评估
     */
    private String assessment;

    /**
     * 工艺化学原理资料
     */
    private String chemistryInfo;

    /**
     * 工艺系统简况
     */
    private String systemOverview;

    /**
     * 持证人数
     */
    private Long holderNumber;

    /**
     * 反应类型1.放热反应2.吸热反应3.高温吸热反应4.绝大多数是放热反应5.吸热反应或放热反应
     */
    private Long reactionType;

    /**
     * 设计单位资质等级
     */
    private String qualificationLevel;

    /**
     * 重点监控单元
     */
    private String monitoringUnit;

    /**
     * 岗位操作人数
     */
    private Long operatorsNumber;

    /**
     * 工艺温度(℃)
     */
    private Long temperature;

    /**
     * 工艺压力(Mpa）
     */
    private Long pressure;

    /**
     * 设计的物料最大存储量(吨/方)
     */
    private Long maxStorageCapacity;

}
