package org.dromara.domain.bo;

import org.dromara.domain.EmeEmeStandardLaws;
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
 * 法律法规业务对象 eme_eme_standard_laws
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EmeEmeStandardLaws.class, reverseConvertGenerate = false)
public class EmeEmeStandardLawsBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 标题
     */
    @NotBlank(message = "标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 编号
     */
    private String code;

    /**
     * 类别地方法规1=国家法律法规2=地方法规3=其他
     */
    @NotBlank(message = "类别地方法规1=国家法律法规2=地方法规3=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 发布机关
     */
    @NotBlank(message = "发布机关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String office;

    /**
     * 发布文号
     */
    private String publishNo;

    /**
     * 发布日期
     */
    @NotNull(message = "发布日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date publishDate;

    /**
     * 施行日期
     */
    @NotNull(message = "施行日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date executeDate;

    /**
     * 强制程度 0:强制性 1:推荐性
     */
    @NotNull(message = "强制程度 0:强制性 1:推荐性不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long coerceDegree;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    private Long currentLaw;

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
     * 备注
     */
    private String note;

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
