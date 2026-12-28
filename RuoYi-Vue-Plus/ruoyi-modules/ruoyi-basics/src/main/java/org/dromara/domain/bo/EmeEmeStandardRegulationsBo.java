package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeStandardRegulations;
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
 * 规章制度业务对象 eme_eme_standard_regulations
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeStandardRegulations.class, reverseConvertGenerate = false)
public class EmeEmeStandardRegulationsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 规章制度名称
     */
    private String name;

    /**
     * 规章制度编号
     */
    private String no;

    /**
     * 发布部门
     */
    private String publishDepartment;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 启用日期
     */
    private Date executeDate;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    private Long currentLaw;

    /**
     * 备注
     */
    private String remark;

    /**
     * 正文
     */
    private String content;

    /**
     * 评审人
     */
    private String checkPerson;

    /**
     * 评审意见
     */
    private String comment;

    /**
     * 评审日期
     */
    private Date checkDate;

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
