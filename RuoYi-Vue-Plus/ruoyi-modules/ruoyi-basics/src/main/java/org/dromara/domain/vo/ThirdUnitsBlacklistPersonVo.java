package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ThirdUnitsBlacklistPerson;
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
 * 黑名单管理-人员视图对象 third_units_blacklist_person
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ThirdUnitsBlacklistPerson.class)
public class ThirdUnitsBlacklistPersonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 拉黑原因
     */
    @ExcelProperty(value = "拉黑原因")
    private String blackCause;

    /**
     * 第三方单位ID
     */
    private Long thirdUnitId;
    @ExcelProperty(value = "第三方单位")
    private String thirdUnitName;
    /**
     * 第三方单位编码
     */
    @ExcelProperty(value = "第三方单位编码")
    private String thirdUnitCode;

    /**
     * 第三方单位人员ID
     */
    private Long thirdUnitPersonId;
    @ExcelProperty(value = "第三方单位人员")
    private String thirdUnitPersonName;
    /**
     * 黑名单开始日期
     */
    @ExcelProperty(value = "黑名单开始日期")
    private Date blackListStart;

    /**
     * 黑名单结束日期
     */
    @ExcelProperty(value = "黑名单结束日期")
    private Date blackListEnd;

    /**
     * 黑名单状态：1=正常2=已拉黑
     */
    @ExcelProperty(value = "黑名单状态：1=正常2=已拉黑", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "third_units_blacklist_black_status")
    private Long blackStatus;

    /**
     * 到期恢复
     */
    @ExcelProperty(value = "到期恢复")
    private String expirationRecovery;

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
