package org.dromara.domain.vo;

import org.dromara.domain.PlsZoneInfo;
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
 * 区域边界信息视图对象 pls_zone_info
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PlsZoneInfo.class)
public class PlsZoneInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 区域名称
     */
    @ExcelProperty(value = "区域名称")
    private String zoneName;

    /**
     * 区域类型0=临时区域1=固定区域
     */
    @ExcelProperty(value = "区域类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "pls_zone_info_zone_type")
    private Long zoneType;

    /**
     * 区域负责人
     */
    @ExcelProperty(value = "区域负责人")
    private String leader;

    /**
     * 区域负责人电话
     */
    @ExcelProperty(value = "区域负责人电话")
    private String leaderTel;

    /**
     * 坐标面
     */
    private String geo;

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
