package org.dromara.domain.vo;

import org.dromara.domain.ParkSafetySystem;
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
 * 园区安全管理体系视图对象 park_safety_system
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ParkSafetySystem.class)
public class ParkSafetySystemVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 小组名称
     */
    @ExcelProperty(value = "小组名称")
    private String groupName;

    /**
     * 层级：1=政府；2=企业
     */
    @ExcelProperty(value = "层级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "park_safety_system_level")
    private Long level;

    /**
     * 编号
     */
    @ExcelProperty(value = "编号")
    private Long serialNumber;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 附件【5个,pdf】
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
