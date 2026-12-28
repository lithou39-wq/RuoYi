package org.dromara.domain.vo;

import org.dromara.domain.ParkBan;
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
 * 禁限控目录视图对象 park_ban
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ParkBan.class)
public class ParkBanVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 产品名称
     */
    @ExcelProperty(value = "产品名称")
    private String productName;

    /**
     * 产品别名
     */
    @ExcelProperty(value = "产品别名")
    private String productAlias;

    /**
     * 产品类型：1=化学品；2=工艺；3=装置；4=其他
     */
    @ExcelProperty(value = "产品类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "park_ban_product_type")
    private Long productType;

    /**
     * 目录类型：1=禁止；2=限控
     */
    @ExcelProperty(value = "目录类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "park_ban_catalog_type")
    private String catalogType;

    /**
     * 描述
     */
    @ExcelProperty(value = "描述")
    private String description;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 附件【5个】
     */
    private String attachment;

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
