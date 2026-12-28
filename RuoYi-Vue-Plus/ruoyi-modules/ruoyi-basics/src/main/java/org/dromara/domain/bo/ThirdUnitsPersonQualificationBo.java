package org.dromara.domain.bo;

import org.dromara.domain.ThirdUnitsPersonQualification;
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
 * 第三方人员资质业务对象 third_units_person_qualification
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ThirdUnitsPersonQualification.class, reverseConvertGenerate = false)
public class ThirdUnitsPersonQualificationBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 第三方人员id
     */
    @NotNull(message = "第三方人员id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thirdUnitsPersonId;

    /**
     * 证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书
     */
    @NotNull(message = "证书类型:1=主要负责人安全考核合格证2=安全生产管理人员合格证3=注册安全工程师4=消防设施操作员5=职业健康管理人员证6=电工证（高压 / 低压）7=焊工证（焊接与热切割）8=制冷与空调作业9=危险化学品特种作业10=起重机械作业（行车、叉车、吊车指挥）11=压力容器 / 管道操作证12=特种设备安全管理负责人证13=其他证书不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long qualificationType;

    /**
     * 证书名称
     */
    @NotBlank(message = "证书名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certificateName;

    /**
     * 证书编号
     */
    @NotBlank(message = "证书编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String certificateNo;

    /**
     * 发证机关
     */
    @NotBlank(message = "发证机关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String licenceIssuingAuthority;

    /**
     * 初领时间
     */
    @NotNull(message = "初领时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date initialCollectionTime;

    /**
     * 下次复审日期
     */
    @NotNull(message = "下次复审日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date nextReviewDate;

    /**
     * 证书有效期起
     */
    @NotNull(message = "证书有效期起不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date fromCertificateValidity;

    /**
     * 证书有效期止
     */
    @NotNull(message = "证书有效期止不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endValidityCertificate;

    /**
     * 资质等级
     */
    @NotBlank(message = "资质等级不能为空", groups = { AddGroup.class, EditGroup.class })
    private String qualificationGrade;

    /**
     * 证书文件
     */
    private String certFile;



    /**
     * 租户编号
     */
    private String tenantId;
}
