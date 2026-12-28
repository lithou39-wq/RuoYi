package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseDangerCheckRecord;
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
 * 重大危险源抽查记录视图对象 base_danger_check_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseDangerCheckRecord.class)
public class BaseDangerCheckRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    private String enterpriseName;

    /**
     * 抽查日期
     */
    @ExcelProperty(value = "抽查日期")
    private Date spotCheckDate;

    /**
     * 检查人
     */
    @ExcelProperty(value = "检查人")
    private String inspector;

    /**
     * 是否发现隐患：1=是0=否
     */
    @ExcelProperty(value = "是否发现隐患", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long hasHazards;

    /**
     * 隐患排查ID[多选]
     */
    private String dangerInvestigationIds;
    @ExcelProperty(value = "隐患排查")
    private String dangerInvestigationName;
    /**
     * 监测指标是否全部在线：1=是0=否
     */
    @ExcelProperty(value = "监测指标是否全部在线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long metricsOnline;

    /**
     * 视频监控是否全部在线：1=是0=否
     */
    @ExcelProperty(value = "视频监控是否全部在线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long videoOnline;

    /**
     * 值班值守人员是否在岗：1=是0=否
     */
    @ExcelProperty(value = "值班值守人员是否在岗", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long dutyPersonnel;

    /**
     * 安全承诺是否按时提交：1=是0=否
     */
    @ExcelProperty(value = "安全承诺是否按时提交", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long safetyCommitment;

    /**
     * 包保责任是否全部落实：1=是0=否
     */
    @ExcelProperty(value = "包保责任是否全部落实", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long contractedResponsibility;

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
