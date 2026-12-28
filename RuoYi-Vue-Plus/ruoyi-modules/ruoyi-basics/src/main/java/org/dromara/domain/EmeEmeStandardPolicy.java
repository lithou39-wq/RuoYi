package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 政策文件对象 eme_eme_standard_policy
 *
 * @author Lion Li
 * @date 2026-04-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eme_eme_standard_policy")
public class EmeEmeStandardPolicy extends TenantEntity {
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
    private String name;

    /**
     * 主题分类1=国务院组织机构2=综合政务3=国民经济管理、国有资产监管4=财政、金融、审计5=国土资源、能源6=农业、林业、水利7=工业、交通8=商贸、海关、旅游9=市场监管、安全生产监管10=城乡建设、环境保护11=科技、教育12=文化、广电、新闻出版13=卫生、体育15=人口与计划生育、妇女儿童工作16=劳动、人事、监察17=公安、安全、司法18=民政、扶贫、救灾19=民族、宗教20=对外事务21=港澳台侨工作22=国防23=其他
     */
    private Long theme;

    /**
     * 现行法规 0:即将施行 1:现行 2:废除
     */
    private Long currentLaw;

    /**
     * 发布机关
     */
    private String publishOffice;

    /**
     * 发布文号
     */
    private String publishNo;

    /**
     * 发布日期
     */
    private Date publishDate;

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
    private String remark;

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
