package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 法律法规对象 eme_eme_standard_laws
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_standard_laws")
public class EmeEmeStandardLaws extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 编号
     */
    private String code;

    /**
     * 类别地方法规1=国家法律法规2=地方法规3=其他
     */
    private String type;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 发布机关
     */
    private String office;

    /**
     * 发布文号
     */
    private String publishNo;

    /**
     * 发布日期
     */
    private Date publishDate;

    /**
     * 施行日期
     */
    private Date executeDate;

    /**
     * 强制程度 0:强制性 1:推荐性
     */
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
    private String file;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
