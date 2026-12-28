package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeMedicalOrg;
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
 * 医疗机构资源视图对象 eme_eme_medical_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeMedicalOrg.class)
public class EmeEmeMedicalOrgVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 所属行政区划
     */
    @ExcelProperty(value = "所属行政区划")
    private String areaCode;

    /**
     * 机构类别1=综合医院;2=专科医院;3=社区卫生服务中心;4=其他
     */
    @ExcelProperty(value = "机构类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_medical_org_hospital_type")
    private Long hospitalType;

    /**
     * 机构等级1=一级丙等2=三级乙等3=三级丙等4=三级特等5=三级甲等6=二级丙等7=一级甲等8=二级甲等9=二级乙等10=一级乙等11=其他
     */
    @ExcelProperty(value = "机构等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_medical_org_institution_level")
    private Long institutionLevel;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String leader;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String leaderTel;

    /**
     * 固定电话
     */
    @ExcelProperty(value = "固定电话")
    private String landline;

    /**
     * 床位数
     */
    @ExcelProperty(value = "床位数")
    private Long bedsNum;

    /**
     * 救护车数量
     */
    @ExcelProperty(value = "救护车数量")
    private Long ambulancesNum;

    /**
     * 医院简介
     */
    @ExcelProperty(value = "医院简介")
    private String introduction;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

    /**
     * 坐标点
     */
    private String geo;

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
