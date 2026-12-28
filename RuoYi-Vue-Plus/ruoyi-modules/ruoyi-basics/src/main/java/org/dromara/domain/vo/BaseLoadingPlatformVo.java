package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseLoadingPlatform;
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
 * 装卸台信息视图对象 base_loading_platform
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseLoadingPlatform.class)
public class BaseLoadingPlatformVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 装卸台名称
     */
    @ExcelProperty(value = "装卸台名称")
    private String loadingPlatformName;

    /**
     * 装卸台编码
     */
    @ExcelProperty(value = "装卸台编码")
    private String loadingPlatformCode;

    /**
     * 所属重大危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 装卸台类型1=铁路装卸站台;2=汽车装卸站台;3=装卸码头
     */
    @ExcelProperty(value = "装卸台类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_loading_platform_store_type")
    private Long storeType;

    /**
     * 投产日期
     */
    @ExcelProperty(value = "投产日期")
    private Date startDate;

    /**
     * 建设日期
     */
    @ExcelProperty(value = "建设日期")
    private Date buildDate;

    /**
     * 装卸物质名称
     */
    @ExcelProperty(value = "装卸物质名称")
    private String casName;

    /**
     * CAS 号
     */
    @ExcelProperty(value = "CAS 号")
    private String casNo;

    /**
     * 所在位置
     */
    @ExcelProperty(value = "所在位置")
    private String address;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 使用状态0=停用1=在用
     */
    @ExcelProperty(value = "使用状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_tank_equip_status")
    private Long runningStatus;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门名称")
    private String deptName;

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
