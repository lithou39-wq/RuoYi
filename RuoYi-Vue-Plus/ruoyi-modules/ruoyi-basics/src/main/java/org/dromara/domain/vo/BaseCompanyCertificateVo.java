package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseCompanyCertificate;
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
 * 企业资质信息视图对象 base_company_certificate
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseCompanyCertificate.class)
public class BaseCompanyCertificateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 证照类型:1=安全经营许可证,2=安全生产标准化证书,3=安全评价报告,4=HAZOP 分析报告,5=SIL 等级评估报告6=防雷检测报告,7=安全“三同时”,8=重大危险源评估报告附件,9=危险化学品重大危险源备案登记表,10=工商营业执照扫描件,11=安全生产许可证
     */
    @ExcelProperty(value = "证照类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_certificate_cert_type")
    private Long certType;

    /**
     * 证照名称
     */
    @ExcelProperty(value = "证照名称")
    private String certName;

    /**
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    private String certCode;

    /**
     * 证书等级
     */
    @ExcelProperty(value = "证书等级")
    private String certLevel;

    /**
     * 发证机构
     */
    @ExcelProperty(value = "发证机构")
    private String issuingAuthority;

    /**
     * 发放日期
     */
    @ExcelProperty(value = "发放日期")
    private Date sendTime;

    /**
     * 有效日期
     */
    @ExcelProperty(value = "有效日期")
    private Date overTime;

    /**
     * 是否有效:有效=1,无效=0
     */
    @ExcelProperty(value = "是否有效", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_certificate_is_valid")
    private Long isValid;

    /**
     * 下次审核时间
     */
    @ExcelProperty(value = "下次审核时间")
    private Date nextChecktime;

    /**
     * 证书文件id
     */
    private Long ssoId;

    /**
     * 部门id
     */
    private Long deptId;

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
