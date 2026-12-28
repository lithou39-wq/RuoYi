package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.TiktTiktSpaceEquipmentRecord;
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
 * 受限空间器具记录视图对象 tikt_tikt_space_equipment_record
 *
 * @author Lion Li
 * @date 2026-04-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktSpaceEquipmentRecord.class)
public class TiktTiktSpaceEquipmentRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketid;

    /**
     * 工器具进入时间
     */
    @ExcelProperty(value = "工器具进入时间")
    private Date enterTime;

    /**
     * 工器具出来时间
     */
    @ExcelProperty(value = "工器具出来时间")
    private Date outTime;

    /**
     * 工器具名称
     */
    @ExcelProperty(value = "工器具名称")
    private String toolsName;

    /**
     * 工器具数量
     */
    @ExcelProperty(value = "工器具数量")
    private Long number;

    /**
     * 确认人签字
     */
    private String confirmerSign;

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
