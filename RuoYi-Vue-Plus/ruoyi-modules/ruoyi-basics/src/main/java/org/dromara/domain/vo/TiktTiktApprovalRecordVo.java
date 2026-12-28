package org.dromara.domain.vo;

import org.dromara.domain.TiktTiktApprovalRecord;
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
 * 审批流转记录视图对象 tikt_tikt_approval_record
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktApprovalRecord.class)
public class TiktTiktApprovalRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @ExcelProperty(value = "作业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_special_work_type")
    private Long ticketType;

    /**
     * 关联的特殊作业基础信息id
     */
    private Long ticketId;

    /**
     * 审核节点编码
     */
    @ExcelProperty(value = "审核节点编码")
    private Long nodeNo;

    /**
     * 审核节点名称
     */
    @ExcelProperty(value = "审核节点名称")
    private String nodeName;

    /**
     * 火种残留情况1=无残留2=有残留
     */
    @ExcelProperty(value = "火种残留情况", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tikt_approval_record_hzwclqk")
    private Long hzwclqk;

    /**
     * 确认人
     */
    @ExcelProperty(value = "确认人")
    private String reviewer;

    /**
     * 确认人签字
     */
    @ExcelProperty(value = "确认人签字")
    private String reviewSign;

    /**
     * 签字日期
     */
    private Date reviewSignTime;

    /**
     * 处理意见
     */
    @ExcelProperty(value = "处理意见")
    private String opinion;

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
