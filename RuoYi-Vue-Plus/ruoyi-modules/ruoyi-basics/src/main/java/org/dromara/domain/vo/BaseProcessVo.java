package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseProcess;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 重点监管工艺信息视图对象 base_process
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseProcess.class)
public class BaseProcessVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 工艺名称
     */
    @ExcelProperty(value = "工艺名称")
    private String processName;

    /**
     * 工艺编码
     */
    @ExcelProperty(value = "工艺编码")
    private String processCode;

    /**
     * 是否重点监管化工工艺0:否、1：是
     */
    @ExcelProperty(value = "是否重点监管化工工艺", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isKeyCrafts;

    /**
     * 是否满足国家规定的要求0:否、1：是
     */
    @ExcelProperty(value = "是否满足国家规定的要求", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isKeyCountryNeed;

    /**
     * 工艺类型:1=光气及光气化工艺2=电解工艺（氯碱）3=氯化工艺4=硝化工艺5=合成氨工艺6=裂解（裂化）工艺7氟化工艺8=加氢工艺9=重氮化工艺10=氧化工艺11=过氧化工艺12=胺基化工艺13=磺化工艺14=聚合工艺15=烷基化工艺16=新型煤化工工艺17=电石生产工艺18=偶氮化工艺
     */
    @ExcelProperty(value = "工艺类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_process_type")
    private Long processType;

    /**
     * 投用时间
     */
    @ExcelProperty(value = "投用时间")
    private Date useDate;

    /**
     * 重点监控工艺参数
     */
    @ExcelProperty(value = "重点监控工艺参数")
    private String processParameters;

    /**
     * 工艺危险特点
     */
    @ExcelProperty(value = "工艺危险特点")
    private String processHazardPoint;

    /**
     * 自动控制措施
     */
    @ExcelProperty(value = "自动控制措施")
    private String controlMeasure;

    /**
     * 最终产品
     */
    @ExcelProperty(value = "最终产品")
    private String finalProduct;

    /**
     * 最终产品1：固体、2：液体、3：气体
     */
    @ExcelProperty(value = "最终产品", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_final_material_form")
    private Long finalMaterialForm;

    /**
     * 中间产品
     */
    @ExcelProperty(value = "中间产品")
    private String intermediateProduct;

    /**
     * 中间产品物质形态1：固体、2：液体、3：气体
     */
    @ExcelProperty(value = "中间产品物质形态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_intermediate_material_form")
    private Long intermediateMaterialForm;

    /**
     * 设计单位
     */
    @ExcelProperty(value = "设计单位")
    private String designUnits;

    /**
     * 反应连续性0：间接性操作，1：半连续操作、2：连续操作
     */
    @ExcelProperty(value = "反应连续性", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_continuity")
    private Long continuity;

    /**
     * 控制方式0：温度压力联锁、1：安全阀、2：防爆片、3：进料紧急切断、4：报警
     */
    @ExcelProperty(value = "控制方式", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_control_mode")
    private Long controlMode;

    /**
     * 偏离正常工况后果的评估
     */
    @ExcelProperty(value = "偏离正常工况后果的评估")
    private String assessment;

    /**
     * 工艺化学原理资料
     */
    @ExcelProperty(value = "工艺化学原理资料")
    private String chemistryInfo;

    /**
     * 工艺系统简况
     */
    @ExcelProperty(value = "工艺系统简况")
    private String systemOverview;

    /**
     * 持证人数
     */
    @ExcelProperty(value = "持证人数")
    private Long holderNumber;

    /**
     * 反应类型1.放热反应2.吸热反应3.高温吸热反应4.绝大多数是放热反应5.吸热反应或放热反应
     */
    @ExcelProperty(value = "反应类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_process_reaction_type")
    private Long reactionType;

    /**
     * 设计单位资质等级
     */
    @ExcelProperty(value = "设计单位资质等级")
    private String qualificationLevel;

    /**
     * 重点监控单元
     */
    @ExcelProperty(value = "重点监控单元")
    private String monitoringUnit;

    /**
     * 岗位操作人数
     */
    @ExcelProperty(value = "岗位操作人数")
    private Long operatorsNumber;

    /**
     * 工艺温度(℃)
     */
    @ExcelProperty(value = "工艺温度(℃)")
    private Long temperature;

    /**
     * 工艺压力(Mpa）
     */
    @ExcelProperty(value = "工艺压力(Mpa）")
    private Long pressure;

    /**
     * 设计的物料最大存储量(吨/方)
     */
    @ExcelProperty(value = "设计的物料最大存储量(吨/方)")
    private Long maxStorageCapacity;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
