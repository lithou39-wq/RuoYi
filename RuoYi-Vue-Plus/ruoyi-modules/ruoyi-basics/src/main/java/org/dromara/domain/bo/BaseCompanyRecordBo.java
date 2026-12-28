package org.dromara.domain.bo;

import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.domain.BaseCompanyRecord;

/**
 * 企业信息业务对象 base_company_record
 *
 * @author xuxioashuo
 * @date 2026-04-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseCompanyRecord.class, reverseConvertGenerate = false)
public class BaseCompanyRecordBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 企业名称
     */
    @NotBlank(message = "企业名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 企业简称
     */
    @NotBlank(message = "企业简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyShortName;

    /**
     * 企业编码
     */
    @NotBlank(message = "企业编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyCode;

    /**
     * 是否在化工园区:1=是0=否
     */
    @NotNull(message = "是否在化工园区:1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isInpark;

    /**
     * 所属化工园区名称
     */
    private String parkAme;

    /**
     * 行政区域编码
     */
    @NotBlank(message = "行政区域编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 生产地址
     */
    @NotBlank(message = "生产地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String produceAddress;

    /**
     * 工商注册地址
     */
    @NotBlank(message = "工商注册地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String registeredAddress;

    /**
     * 注册时间
     */
    @NotNull(message = "注册时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date registerTime;

    /**
     * 注册资本（万元）
     */
    @NotNull(message = "注册资本（万元）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal registerCapital;

    /**
     * 企业法人
     */
    @NotBlank(message = "企业法人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String legalPersonName;

    /**
     * 企业法人电话
     */
    @NotBlank(message = "企业法人电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String legalPersonTel;

    /**
     * 企业负责人
     */
    @NotBlank(message = "企业负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderPersonName;

    /**
     * 企业负责人电话
     */
    @NotBlank(message = "企业负责人电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String leaderPersonTel;

    /**
     * 安全生产负责人
     */
    @NotBlank(message = "安全生产负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String safetyResponsiblePersonName;

    /**
     * 安全生产负责人电话
     */
    @NotBlank(message = "安全生产负责人电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String safetyResponsiblePersonTel;

    /**
     * 安全生产值班电话
     */
    @NotBlank(message = "安全生产值班电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String safeDutyPhone;

    /**
     * 邮政编码
     */
    private String postalCode;

    /**
     * 企业网址
     */
    private String webSite;

    /**
     * 企业规模:1= 大,2=中,3=小,4= 微
     */
    @NotNull(message = "企业规模:1= 大,2=中,3=小,4= 微不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyScale;

    /**
     * 企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他
     */
    @NotNull(message = "企业类型:1=生产,2=经营,3=使用,4=化工,5=医药,6=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyType;

    /**
     * 经营二级分类:1= 仓储经营,2=带储存设施经营（不限是否重大危险源）,3=不带储存设施经营（贸易经营）,4=加油站,5= 管道企业,6=不带储存设施经营（门店经营
     */
    private Long businessTwoType;

    /**
     * 涉及进口:1=是0=否
     */
    @NotNull(message = "涉及进口:1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isImport;

    /**
     * 进口二级分类:1= 贸易经营性进口,2=使用型进口
     */
    private Long importType;

    /**
     * 统一社会信用代码
     */
    @NotBlank(message = "统一社会信用代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String creditCode;

    /**
     * 营业执照经营范围
     */
    private String businessScope;

    /**
     * 经济类型。参照国标GB/T12402-2000,保留两级
     */
    @NotBlank(message = "经济类型。参照国标GB/T12402-2000,保留两级不能为空", groups = { AddGroup.class, EditGroup.class })
    private String economicType;

    /**
     * 所属行业门类。参照国标 GB/T4754—2017
     */
    @NotBlank(message = "所属行业门类。参照国标 GB/T4754—2017不能为空", groups = { AddGroup.class, EditGroup.class })
    private String industryCaegory;

    /**
     * 所属行业大类。参照国标GB/T4754—2017
     */
    @NotBlank(message = "所属行业大类。参照国标GB/T4754—2017不能为空", groups = { AddGroup.class, EditGroup.class })
    private String industryClass;

    /**
     * 职工人数
     */
    @NotNull(message = "职工人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeNum;

    /**
     * 从业人员人数
     */
    @NotNull(message = "从业人员人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long practitionerNum;

    /**
     * 剧毒化学品作剧毒化学品作业人员人数
     */
    @NotNull(message = "剧毒化学品作剧毒化学品作业人员人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long highToxicOperatornNum;

    /**
     * 危险化学品作业人员人数
     */
    @NotNull(message = "危险化学品作业人员人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hazardousOperatorNum;

    /**
     * 特种作业人员人数
     */
    @NotNull(message = "特种作业人员人数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long specialOperaterNum;

    /**
     * 企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产
     */
    @NotNull(message = "企业状态:0=正常生产;1:未投产;2=试生产;9=长期停产不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enterpriseStatus;

    /**
     * 厂区面积
     */
    @NotNull(message = "厂区面积不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal factoryArea;

    /**
     * 企业风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险
     */
    @NotNull(message = "企业风险等级:1=低风险,2=一般风险,3=较大风险,4=重大风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskLevel;

    /**
     * 企业坐标
     */
    @NotBlank(message = "企业坐标不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
