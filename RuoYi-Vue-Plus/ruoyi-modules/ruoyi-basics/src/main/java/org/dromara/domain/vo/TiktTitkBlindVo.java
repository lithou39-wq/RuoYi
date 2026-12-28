package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.TiktTitkBlind;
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
 * 盲板抽堵安全作业票视图对象 tikt_titk_blind
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTitkBlind.class)
public class TiktTitkBlindVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 作业活动ID
     */
    private Long jobId;
    @ExcelProperty(value = "作业活动")
    private String jobName;

    /**
     * 作业票编号[自动生成][DHZY+时间+俩位流水号]:DHZY2026042001
     */
    @ExcelProperty(value = "作业票编号[自动生成][DHZY+时间+俩位流水号]:DHZY2026042001")
    private String ticketNo;

    /**
     * 申请部门
     */
    private Long applicantDeptId;
    @ExcelProperty(value = "申请部门")
    private String applicantDeptName;

    /**
     * 申请人
     */
    private Long applicantPersonId;
    @ExcelProperty(value = "申请人")
    private String applicantPersonName;

    /**
     * 申请日期
     */
    @ExcelProperty(value = "申请日期")
    private Date applicantDate;

    /**
     * 作业地点
     */
    @ExcelProperty(value = "作业地点")
    private String workLocation;

    /**
     * 作业内容
     */
    @ExcelProperty(value = "作业内容")
    private String workContent;

    /**
     * 签发时间
     */
    @ExcelProperty(value = "签发时间")
    private Date issueTime;

    /**
     * 作业开始时间
     */
    @ExcelProperty(value = "作业开始时间")
    private Date startTime;

    /**
     * 作业结束时间
     */
    @ExcelProperty(value = "作业结束时间")
    private Date endTime;

    /**
     * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
     */
    @ExcelProperty(value = "风险辨识结果", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tike_job_risk_result")
    private String riskResult;

    /**
     * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
     */
    @ExcelProperty(value = "防护用品", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_tike_job_fhyp")
    private String fhyp;

    /**
     * 视频基础信息视频编码，按照国标编码
     */
    @ExcelProperty(value = "视频基础信息视频编码，按照国标编码")
    private String videoCode;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 监护人
     */
    private Long supervisorId;
    @ExcelProperty(value = "监护人")
    private String supervisorName;
    /**
     * 监护人证书编号
     */
    @ExcelProperty(value = "监护人证书编号")
    private String supervisorCertificate;

    /**
     * 作业负责人
     */
    @ExcelProperty(value = "作业负责人")
    private String workCharge;

    /**
     * 作业负责人证书编号
     */
    @ExcelProperty(value = "作业负责人证书编号")
    private String workChargeCertificate;

    /**
     * 负责人联系方式
     */
    @ExcelProperty(value = "负责人联系方式")
    private String workChargeTel;

    /**
     * 是否承包商作业：1=是0=否
     */
    @ExcelProperty(value = "是否承包商作业", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isContractorWork;

    /**
     * 施工单位ID,是承包商作业对应承包商,否则企业部门
     */
    private Long workDepartmentId;

    /**
     * 作业单位：施工单位名称
     */
    @ExcelProperty(value = "作业单位")
    private String workDepartment;

    /**
     * 施工单位统一社会信用代码：当是承包商作业时，需上传，多个通过英文逗号隔开
     */
    @ExcelProperty(value = "施工单位统一社会信用代码")
    private String workCreditCode;

    /**
     * 施工人员ID,是承包商作业对应承包商人员否则企业人员
     */
    @ExcelProperty(value = "施工人员ID,是承包商作业对应承包商人员否则企业人员")
    private String workerIds;

    /**
     * 施工人员信息:姓名、身份证号、特殊作业工种、特殊工作证号。非动火和临时用电不需要传特殊作业工种和特殊工作证号：张三:32013020083058,电焊工,T3201320083058通过英文逗号隔开
     */
    @ExcelProperty(value = "施工人员信息")
    private String workerName;

    /**
     * 其它特殊作业作业证编号
     */
    @ExcelProperty(value = "其它特殊作业作业证编号")
    private String otherTicketNos;

    /**
     * 作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销
     */
    @ExcelProperty(value = "作业状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_titk_fire_ticket_status")
    private Long ticketStatus;

    /**
     * 作业是否变更过：1=是0=否
     */
    @ExcelProperty(value = "作业是否变更过", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isChanged;

    /**
     * 作业变更原因
     */
    @ExcelProperty(value = "作业变更原因")
    private String changedCause;

    /**
     * 作业是否取消：1=是0=否
     */
    @ExcelProperty(value = "作业是否取消", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isCancelled;

    /**
     * 作业作废原因
     */
    @ExcelProperty(value = "作业作废原因")
    private String cancelledCause;

    /**
     * 作业类别1=抽盲板2=堵盲板
     */
    @ExcelProperty(value = "作业类别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "tikt_titk_blind_blind_type")
    private Long blindType;

    /**
     * 设备管道名称
     */
    @ExcelProperty(value = "设备管道名称")
    private String pipelineName;

    /**
     * 介质
     */
    @ExcelProperty(value = "介质")
    private String medium;

    /**
     * 温度
     */
    @ExcelProperty(value = "温度")
    private String temperature;

    /**
     * 压力
     */
    @ExcelProperty(value = "压力")
    private String pressure;

    /**
     * 材质
     */
    @ExcelProperty(value = "材质")
    private String material;

    /**
     * 规格
     */
    @ExcelProperty(value = "规格")
    private String format;

    /**
     * 盲板编号
     */
    @ExcelProperty(value = "盲板编号")
    private String blindNum;

    /**
     * 盲板编制人
     */
    @ExcelProperty(value = "盲板编制人")
    private String preparedPerson;

    /**
     * 盲板编制时间
     */
    @ExcelProperty(value = "盲板编制时间")
    private Date preparationTime;

    /**
     * 盲板位置图
     */
    @ExcelProperty(value = "盲板位置图")
    private String blindPic;

    /**
     * 安全交底人
     */
    @ExcelProperty(value = "安全交底人")
    private String safeDisclosure;

    /**
     * 接收交底人
     */
    @ExcelProperty(value = "接收交底人")
    private String receivePerson;

    /**
     * 安全措施编制人
     */
    @ExcelProperty(value = "安全措施编制人")
    private String measureEditor;

    /**
     * 验收人
     */
    @ExcelProperty(value = "验收人")
    private String acceptPerson;

    /**
     * 验收签字
     */
    private String acceptPersonSign;

    /**
     * 验收意见
     */
    @ExcelProperty(value = "验收意见")
    private String acceptOpinion;

    /**
     * 验收时间
     */
    @ExcelProperty(value = "验收时间")
    private Date acceptTime;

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
