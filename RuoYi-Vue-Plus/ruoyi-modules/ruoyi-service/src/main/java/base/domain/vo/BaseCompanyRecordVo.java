package base.domain.vo;

import java.util.Date;

import base.domain.BaseCompanyRecord;
import com.fasterxml.jackson.annotation.JsonFormat;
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
 * 企业信息视图对象 base_company_record
 *
 * @author Lion Li
 * @date 2026-04-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseCompanyRecord.class)
public class BaseCompanyRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    private String companyName;

    /**
     * 企业简称
     */
    @ExcelProperty(value = "企业简称")
    private String companyShortName;

    /**
     * 企业编码
     */
    @ExcelProperty(value = "企业编码")
    private String companyCode;

    /**
     * 是否在化工园区:1=是0=否
     */
    @ExcelProperty(value = "是否在化工园区:1=是0=否")
    private Long isInpark;

    /**
     * 所属化工园区名称
     */
    @ExcelProperty(value = "所属化工园区名称")
    private String parkAme;

    /**
     * 行政区域编码
     */
    @ExcelProperty(value = "行政区域编码")
    private String areaCode;

    /**
     * 生产地址
     */
    @ExcelProperty(value = "生产地址")
    private String produceAddress;

    /**
     * 工商注册地址
     */
    @ExcelProperty(value = "工商注册地址")
    private String registeredAddress;

    /**
     * 注册时间
     */
    @ExcelProperty(value = "注册时间")
    private Date registerTime;

    /**
     * 注册资本（万元）
     */
    @ExcelProperty(value = "注册资本", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "万=元")
    private Long registerCapital;

    /**
     * 企业法人
     */
    @ExcelProperty(value = "企业法人")
    private String legalPersonName;

    /**
     * 企业法人电话
     */
    @ExcelProperty(value = "企业法人电话")
    private String legalPersonTel;

    /**
     * 企业负责人
     */
    @ExcelProperty(value = "企业负责人")
    private String leaderPersonName;

    /**
     * 企业负责人电话
     */
    @ExcelProperty(value = "企业负责人电话")
    private String leaderPersonTel;

    /**
     * 安全生产负责人
     */
    @ExcelProperty(value = "安全生产负责人")
    private String safetyResponsiblePersonName;

    /**
     * 安全生产负责人电话
     */
    @ExcelProperty(value = "安全生产负责人电话")
    private String safetyResponsiblePersonTel;

    /**
     * 安全生产值班电话
     */
    @ExcelProperty(value = "安全生产值班电话")
    private String safeDutyPhone;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    private String postalCode;

    /**
     * 企业网址
     */
    @ExcelProperty(value = "企业网址")
    private String webSite;

    /**
     * 企业规模:1= 大,2=中,3=小,4= 微
     */
    @ExcelProperty(value = "企业规模:1= 大,2=中,3=小,4= 微")
    private Long companyScale;

    /**
     * 企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他
     */
    @ExcelProperty(value = "企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他")
    private Long companyType;

    /**
     * 经营二级分类:1= 仓储经营,2=带储存设施经营（不限是否重大危险源）,3=不带储存设施经营（贸易经营）,4=加油站,5= 管道企业,6=不带储存设施经营（门店经营
     */
    @ExcelProperty(value = "经营二级分类:1= 仓储经营,2=带储存设施经营", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "不=限是否重大危险源")
    private Long businessTwoType;

    /**
     * 涉及进口:1=是0=否
     */
    @ExcelProperty(value = "涉及进口:1=是0=否")
    private Long isImport;

    /**
     * 进口二级分类:1= 贸易经营性进口,2=使用型进口
     */
    @ExcelProperty(value = "进口二级分类:1= 贸易经营性进口,2=使用型进口")
    private Long importType;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    private String creditCode;

    /**
     * 营业执照经营范围
     */
    @ExcelProperty(value = "营业执照经营范围")
    private String businessScope;

    /**
     * 经济类型。参照国标GB/T12402-2000,保留两级
     */
    @ExcelProperty(value = "经济类型。参照国标GB/T12402-2000,保留两级")
    private String economicType;

    /**
     * 所属行业门类。参照国标 GB/T4754—2017
     */
    @ExcelProperty(value = "所属行业门类。参照国标 GB/T4754—2017")
    private String industryCaegory;

    /**
     * 所属行业大类。参照国标GB/T4754—2017
     */
    @ExcelProperty(value = "所属行业大类。参照国标GB/T4754—2017")
    private String industryClass;

    /**
     * 职工人数
     */
    @ExcelProperty(value = "职工人数")
    private Long employeeNum;

    /**
     * 从业人员人数
     */
    @ExcelProperty(value = "从业人员人数")
    private Long practitionerNum;

    /**
     * 剧毒化学品作剧毒化学品作业人员人数
     */
    @ExcelProperty(value = "剧毒化学品作剧毒化学品作业人员人数")
    private Long highToxicOperatornNum;

    /**
     * 危险化学品作业人员人数
     */
    @ExcelProperty(value = "危险化学品作业人员人数")
    private Long hazardousOperatorNum;

    /**
     * 特种作业人员人数
     */
    @ExcelProperty(value = "特种作业人员人数")
    private Long specialOperaterNum;

    /**
     * 企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产
     */
    @ExcelProperty(value = "企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产")
    private Long enterpriseStatus;

    /**
     * 厂区面积
     */
    @ExcelProperty(value = "厂区面积")
    private Long factoryArea;

    /**
     * 企业风险等级:1= 红,2=橙,3=黄,4= 蓝
     */
    @ExcelProperty(value = "企业风险等级:1= 红,2=橙,3=黄,4= 蓝")
    private Long riskLevel;

    /**
     * 企业坐标
     */
    @ExcelProperty(value = "企业坐标")
    private String geo;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    private Long deptId;


}
