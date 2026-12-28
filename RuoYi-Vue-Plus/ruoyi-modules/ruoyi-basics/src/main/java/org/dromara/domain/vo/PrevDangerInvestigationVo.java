package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.PrevDangerInvestigation;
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
 * 隐患信息数据视图对象 prev_danger_investigation
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PrevDangerInvestigation.class)
public class PrevDangerInvestigationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 危险源编码
     */
    @ExcelProperty(value = "危险源编码")
    private String hazardCode;

    /**
     * 重大危险源
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 管控措施 ID
     */
    private Long riskMeasureId;

    /**
     * 隐患排查记录ID
     */
    private Long checkRecordId;

    /**
     * 隐患排查内容
     */
    @ExcelProperty(value = "隐患排查内容")
    private String troubleshootContent;

    /**
     * 管控措施描述
     */
    @ExcelProperty(value = "管控措施描述")
    private String riskMeasureDesc;

    /**
     * 排查时间
     */
    @ExcelProperty(value = "排查时间")
    private Date checkTime;

    /**
     * 排查人名称
     */
    @ExcelProperty(value = "排查人名称")
    private String checkPersonName;

    /**
     * 隐患名称
     */
    @ExcelProperty(value = "隐患名称")
    private String dangerName;

    /**
     * 隐患等级：0=一般隐患1=重大隐患
     */
    @ExcelProperty(value = "隐患等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_danger_level")
    private Long dangerLevel;

    /**
     * 隐患来源：1 = 日常排查；2 = 综合性排查；3 = 专业性排查；4 = 季节性排查；5 = 重点时段及节假日前排查；6 = 事故类比排查；7 = 复产复工前排查；8 = 外聘专家诊断式排查；9 = 管控措施实效；10 = 其他
     */
    @ExcelProperty(value = "隐患来源", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_danger_src")
    private Long dangerSrc;

    /**
     * 治理类型：0=即查即改；1=限期整改
     */
    @ExcelProperty(value = "治理类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_danger_manage_type")
    private Long dangerManageType;

    /**
     * 隐患描述
     */
    @ExcelProperty(value = "隐患描述")
    private String dangerDesc;

    /**
     * 隐患产生原因
     */
    @ExcelProperty(value = "隐患产生原因")
    private String dangerReason;

    /**
     * 控制措施
     */
    @ExcelProperty(value = "控制措施")
    private String controlMeasures;

    /**
     * 资金单位（万元）
     */
    @ExcelProperty(value = "资金单位(万元)")
    private Long cost;

    /**
     * 隐患治理期限
     */
    @ExcelProperty(value = "隐患治理期限")
    private Date dangerManageDeadline;

    /**
     * 隐患状态：0 = 整改中；1 = 待验收；9 = 已验收
     */
    @ExcelProperty(value = "隐患状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_danger_state")
    private Long dangerState;

    /**
     * 隐患类型：1 = 安全；2 = 工艺；3 = 电气；4 = 仪表；5 = 消防；6 = 总图；7 = 设备；8 = 其他
     */
    @ExcelProperty(value = "隐患类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_hazard_danger_type")
    private Long hazardDangerType;

    /**
     * 隐患类别：0 = 其他隐患；1 = 主要负责人登记隐患；2 = 技术负责人登记隐患；3 = 操作负责人登记隐患
     */
    @ExcelProperty(value = "隐患类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_danger_investigation_hazard_category")
    private Long hazardCategory;

    /**
     * 登记人ID
     */
    private Long registrantId;

    /**
     * 登记人
     */
    @ExcelProperty(value = "登记人")
    private String registrant;

    /**
     * 登记时间
     */
    @ExcelProperty(value = "登记时间")
    private Date registTime;

    /**
     * 整改责任人ID
     */
    private Long liablePersonId;

    /**
     * 整改责任人人
     */
    @ExcelProperty(value = "整改责任人人")
    private String liablePerson;

    /**
     * 验收人ID
     */
    private Long checkAcceptPersonId;

    /**
     * 验收人姓名
     */
    @ExcelProperty(value = "验收人姓名")
    private String checkAcceptPerson;

    /**
     * 验收时间
     */
    @ExcelProperty(value = "验收时间")
    private Date checkAcceptTime;

    /**
     * 验收情况
     */
    @ExcelProperty(value = "验收情况")
    private String checkAcceptComment;

    /**
     * 隐患照片
     */
    private String dangerPic;

    /**
     * 整改后照片
     */
    private String dangerRectPic;

    /**
     * 部门id
     */
    private Long deptId;
    @ExcelProperty(value = "部门")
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

    /**
     * 位置信息
     */
    private String geo;

    /**
     * 是否超期
     */
    @ExcelProperty(value = "是否超期")
    private Boolean isOverdue;

}
