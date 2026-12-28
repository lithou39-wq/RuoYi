package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsPersonQualification;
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
 * 第三方人员资质视图对象 third_units_person_qualification
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsPersonQualification.class)
public class ThirdUnitsPersonQualificationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 第三方人员id
     */
    private Long thirdUnitsPersonId;
    @ExcelProperty(value = "第三方人员")
    private String thirdUnitsPersonName;
    /**
     * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
     */
    @ExcelProperty(value = "证书类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_person_certificate_certificate_type")
    private Long qualificationType;

    /**
     * 证书名称
     */
    @ExcelProperty(value = "证书名称")
    private String certificateName;

    /**
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    private String certificateNo;

    /**
     * 发证机关
     */
    @ExcelProperty(value = "发证机关")
    private String licenceIssuingAuthority;

    /**
     * 初领时间
     */
    @ExcelProperty(value = "初领时间")
    private Date initialCollectionTime;

    /**
     * 下次复审日期
     */
    @ExcelProperty(value = "下次复审日期")
    private Date nextReviewDate;

    /**
     * 证书有效期起
     */
    @ExcelProperty(value = "证书有效期起")
    private Date fromCertificateValidity;

    /**
     * 证书有效期止
     */
    @ExcelProperty(value = "证书有效期止")
    private Date endValidityCertificate;

    /**
     * 资质等级
     */
    @ExcelProperty(value = "资质等级")
    private String qualificationGrade;

    /**
     * 证书文件
     */
    @ExcelProperty(value = "证书文件")
    private String certFile;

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
