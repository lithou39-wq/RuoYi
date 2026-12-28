package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeStandardNorms;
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
 * 标准规范业务对象 eme_eme_standard_norms
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeStandardNorms.class, reverseConvertGenerate = false)
public class EmeEmeStandardNormsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 标准名称
     */
    private String name;

    /**
     * 标准号
     */
    private String no;

    /**
     * 修制定 0:制定 1:修订
     */
    private Long isRevise;

    /**
     * 标准类别
     */
    private String type;

    /**
     * 强制程度 0:强制 1:推荐
     */
    @NotNull(message = "强制程度 0:强制 1:推荐不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long coerceDegree;

    /**
     * 批准发布部门
     */
    private String office;

    /**
     * 技术归口
     */
    private String techDept;

    /**
     * 中国标准分类号
     */
    private String chinaClassifyNo;

    /**
     * 国际标准分类号
     */
    private String internationClassifyNo;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 实施日期
     */
    private Date executeDate;

    /**
     * 废止日期
     */
    private Date abolishDate;

    /**
     * 辨识日期
     */
    private Date identifyDate;

    /**
     * 复查日期
     */
    private Date reviewDate;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    private Long currentLaw;

    /**
     * 起草单位
     */
    private String draftOrg;

    /**
     * 起草人
     */
    private String draftPerson;

    /**
     * 备案号
     */
    private String recordNo;

    /**
     * 备案日期
     */
    private Date recordDate;

    /**
     * 备案公告名称
     */
    private String noticeName;

    /**
     * 备案公告地址
     */
    private String noticeAddr;

    /**
     * 备注
     */
    private String remark;

    /**
     * 正文
     */
    private String content;

    /**
     * 法律文件
     */
    @NotBlank(message = "法律文件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String file;



    /**
     * 租户编号
     */
    private String tenantId;
}
