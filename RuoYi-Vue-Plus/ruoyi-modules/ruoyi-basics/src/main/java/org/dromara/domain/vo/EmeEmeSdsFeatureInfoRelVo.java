package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeSdsFeatureInfoRel;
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
 * 危化品特性信息视图对象 eme_eme_sds_feature_info_rel
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeSdsFeatureInfoRel.class)
public class EmeEmeSdsFeatureInfoRelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * sds_id
     */
    private Long sdsId;

    /**
     * 外观和性状
     */
    @ExcelProperty(value = "外观和性状")
    private String appearanceCharacter;

    /**
     * 气味
     */
    @ExcelProperty(value = "气味")
    private String smell;

    /**
     * PH
     */
    @ExcelProperty(value = "PH")
    private String ph;

    /**
     * 熔点
     */
    @ExcelProperty(value = "熔点")
    private String meltingPoint;

    /**
     * 沸点
     */
    @ExcelProperty(value = "沸点")
    private String boilingPoint;

    /**
     * 升华点
     */
    @ExcelProperty(value = "升华点")
    private String sublimationPoint;

    /**
     * 临界温度
     */
    @ExcelProperty(value = "临界温度")
    private String criticalTemperature;

    /**
     * 临界压力
     */
    @ExcelProperty(value = "临界压力")
    private String criticalPressure;

    /**
     * 饱和蒸汽压
     */
    @ExcelProperty(value = "饱和蒸汽压")
    private String saturatedVaporPressure;

    /**
     * 相对蒸汽密度
     */
    @ExcelProperty(value = "相对蒸汽密度")
    private String relativeVaporDensity;

    /**
     * 相对密度
     */
    @ExcelProperty(value = "相对密度")
    private String relativeDensity;

    /**
     * 辛醇/水分配系数
     */
    @ExcelProperty(value = "辛醇/水分配系数")
    private String octanolWaterPartitionCoefficient;

    /**
     * 分解温度
     */
    @ExcelProperty(value = "分解温度")
    private String decompositionTemperature;

    /**
     * 自燃温度
     */
    @ExcelProperty(value = "自燃温度")
    private String autoignitionTemperature;

    /**
     * 燃烧热
     */
    @ExcelProperty(value = "燃烧热")
    private String heatCombustion;

    /**
     * 热值
     */
    @ExcelProperty(value = "热值")
    private String calorificValue;

    /**
     * 汽化热
     */
    @ExcelProperty(value = "汽化热")
    private String heatVaporization;

    /**
     * 闪点
     */
    @ExcelProperty(value = "闪点")
    private String flashPoint;

    /**
     * 爆炸上限
     */
    @ExcelProperty(value = "爆炸上限")
    private String upperExplosionLimit;

    /**
     * 爆炸下限
     */
    @ExcelProperty(value = "爆炸下限")
    private String lowerExplosiveLimit;

    /**
     * 最小点火能MIE
     */
    @ExcelProperty(value = "最小点火能MIE")
    private String minIgnitionEnergyMie;

    /**
     * 最小爆炸浓度MEC
     */
    @ExcelProperty(value = "最小爆炸浓度MEC")
    private String minExplosiveConcentrationMec;

    /**
     * 黏度
     */
    @ExcelProperty(value = "黏度")
    private String viscosity;

    /**
     * 绝热指数
     */
    @ExcelProperty(value = "绝热指数")
    private String adiabaticIndex;

    /**
     * 放射性 0：否，1：是
     */
    @ExcelProperty(value = "放射性", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long radioactivity;

    /**
     * 软化点
     */
    @ExcelProperty(value = "软化点")
    private String softeningPoint;

    /**
     * 溶解性
     */
    @ExcelProperty(value = "溶解性")
    private String solubility;

    /**
     * 定压比热容
     */
    @ExcelProperty(value = "定压比热容")
    private String specificHeatCapacityConstantPressure;

    /**
     * 稳定性
     */
    @ExcelProperty(value = "稳定性")
    private String stability;

    /**
     * 危险反应
     */
    @ExcelProperty(value = "危险反应")
    private String hazardousReactions;

    /**
     * 避免接触反应
     */
    @ExcelProperty(value = "避免接触反应")
    private String conditionsAvoidContact;

    /**
     * 禁配物
     */
    @ExcelProperty(value = "禁配物")
    private String forbiddenCompound;

    /**
     * 危险的分解产物
     */
    @ExcelProperty(value = "危险的分解产物")
    private String hazardousDecompositionProducts;

    /**
     * 急性毒性
     */
    @ExcelProperty(value = "急性毒性")
    private String acuteToxicity;

    /**
     * 皮肤刺激或腐蚀
     */
    @ExcelProperty(value = "皮肤刺激或腐蚀")
    private String skinIrritationCorrosion;

    /**
     * 眼睛刺激或腐蚀
     */
    @ExcelProperty(value = "眼睛刺激或腐蚀")
    private String eyeIrritationCorrosion;

    /**
     * 呼吸或皮肤过敏
     */
    @ExcelProperty(value = "呼吸或皮肤过敏")
    private String respiratorySkinAllergy;

    /**
     * 生殖细胞突变性
     */
    @ExcelProperty(value = "生殖细胞突变性")
    private String germCellMutagenicity;

    /**
     * 致癌性
     */
    @ExcelProperty(value = "致癌性")
    private String carcinogenicity;

    /**
     * 生殖毒性
     */
    @ExcelProperty(value = "生殖毒性")
    private String reproductiveToxicity;

    /**
     * 一次接触
     */
    @ExcelProperty(value = "一次接触")
    private String oneContact;

    /**
     * 反复接触
     */
    @ExcelProperty(value = "反复接触")
    private String repeatedContact;

    /**
     * 吸入危害
     */
    @ExcelProperty(value = "吸入危害")
    private String inhalationHazard;

    /**
     * 毒性终点浓度-1
     */
    @ExcelProperty(value = "毒性终点浓度-1")
    private String toxicEndPointConcentration1;

    /**
     * 毒性终点浓度-2
     */
    @ExcelProperty(value = "毒性终点浓度-2")
    private String toxicEndPointConcentration2;

    /**
     * 生态毒性
     */
    @ExcelProperty(value = "生态毒性")
    private String ecotoxicity;

    /**
     * 生物降解性
     */
    @ExcelProperty(value = "生物降解性")
    private String biodegradability;

    /**
     * 非生物降解性
     */
    @ExcelProperty(value = "非生物降解性")
    private String nonBiodegradable;

    /**
     * 潜在生物积累性
     */
    @ExcelProperty(value = "潜在生物积累性")
    private String potentialBioaccumulation;

    /**
     * 土壤中迁移性
     */
    @ExcelProperty(value = "土壤中迁移性")
    private String mobilitySoil;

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
