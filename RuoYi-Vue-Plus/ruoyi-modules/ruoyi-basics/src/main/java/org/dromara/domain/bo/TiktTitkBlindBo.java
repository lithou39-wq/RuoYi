package org.dromara.domain.bo;

import org.dromara.domain.TiktTitkBlind;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 盲板抽堵安全作业票业务对象 tikt_titk_blind
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTitkBlind.class, reverseConvertGenerate = false)
public class TiktTitkBlindBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 作业活动ID
     */
    private Long jobId;

    /**
     * 作业票编号[自动生成][DHZY+时间+俩位流水号]:DHZY2026042001
     */
    private String ticketNo;

    /**
     * 申请部门
     */
    @NotNull(message = "申请部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long applicantDeptId;

    /**
     * 申请人
     */
    @NotNull(message = "申请人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long applicantPersonId;

    /**
     * 申请日期
     */
    @NotNull(message = "申请日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date applicantDate;

    /**
     * 作业地点
     */
    @NotBlank(message = "作业地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workLocation;

    /**
     * 作业内容
     */
    @NotBlank(message = "作业内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workContent;

    /**
     * 签发时间
     */
    @NotNull(message = "签发时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date issueTime;

    /**
     * 作业开始时间
     */
    @NotNull(message = "作业开始时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 作业结束时间
     */
    @NotNull(message = "作业结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endTime;

    /**
     * 风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;
     */
    @NotBlank(message = "风险辨识结果[多选]:1= 物体打击;2=机械伤害;3= 车辆伤害;4=起重伤害;5= 高处坠落;6= 中毒和窒息;7= 触电;8=淹溺;9=灼烫;10=火灾;11= 坍塌;12=透水;13=放炮;14=冒顶片帮;15=火药爆炸;16=瓦斯爆炸;17=锅炉爆炸;18=容器爆炸;19=其他爆炸;20=其他;不能为空", groups = { AddGroup.class, EditGroup.class })
    private String riskResult;

    /**
     * 防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他
     */
    @NotBlank(message = "防护用品【多选】1=安全帽;2=防静电工作帽;3=空气呼吸器;4=防毒面具;5=过滤式呼吸器;6=眼面部防护具;7=安全鞋;8=防化学品鞋;9=防静电服;10=化学防护服;11=防电弧服;12=阻燃服 13=防化学品手套 14=防静电手套;15=绝缘手套;16=防护手套;17=安全带;18=安全绳;19=安全网;20=缓降装置;21=水平生命线装置;22=其他不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fhyp;

    /**
     * 视频基础信息视频编码，按照国标编码
     */
    private String videoCode;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 监护人
     */
    @NotNull(message = "监护人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long supervisorId;

    /**
     * 监护人证书编号
     */
    @NotBlank(message = "监护人证书编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String supervisorCertificate;

    /**
     * 作业负责人
     */
    @NotBlank(message = "作业负责人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workCharge;

    /**
     * 作业负责人证书编号
     */
    @NotBlank(message = "作业负责人证书编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workChargeCertificate;

    /**
     * 负责人联系方式
     */
    @NotBlank(message = "负责人联系方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workChargeTel;

    /**
     * 是否承包商作业：1=是0=否
     */
    @NotNull(message = "是否承包商作业：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isContractorWork;

    /**
     * 施工单位ID,是承包商作业对应承包商,否则企业部门
     */
    @NotNull(message = "施工单位ID,是承包商作业对应承包商,否则企业部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long workDepartmentId;

    /**
     * 作业单位：施工单位名称
     */
    @NotBlank(message = "作业单位：施工单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workDepartment;

    /**
     * 施工单位统一社会信用代码：当是承包商作业时，需上传，多个通过英文逗号隔开
     */
    private String workCreditCode;

    /**
     * 施工人员ID,是承包商作业对应承包商人员否则企业人员
     */
    @NotBlank(message = "施工人员ID,是承包商作业对应承包商人员否则企业人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workerIds;

    /**
     * 施工人员信息:姓名、身份证号、特殊作业工种、特殊工作证号。非动火和临时用电不需要传特殊作业工种和特殊工作证号：张三:32013020083058,电焊工,T3201320083058通过英文逗号隔开
     */
    @NotBlank(message = "施工人员信息:姓名、身份证号、特殊作业工种、特殊工作证号。非动火和临时用电不需要传特殊作业工种和特殊工作证号：张三:32013020083058,电焊工,T3201320083058通过英文逗号隔开不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workerName;

    /**
     * 其它特殊作业作业证编号
     */
    private String otherTicketNos;

    /**
     * 作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销
     */
    @NotNull(message = "作业状态：0=未签发;1=已签发;3=已验收;4=作废;5=撤销不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ticketStatus;

    /**
     * 作业是否变更过：1=是0=否
     */
    @NotNull(message = "作业是否变更过：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isChanged;

    /**
     * 作业变更原因
     */
    private String changedCause;

    /**
     * 作业是否取消：1=是0=否
     */
    @NotNull(message = "作业是否取消：1=是0=否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isCancelled;

    /**
     * 作业作废原因
     */
    private String cancelledCause;

    /**
     * 作业类别1=抽盲板2=堵盲板
     */
    @NotNull(message = "作业类别1=抽盲板2=堵盲板不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long blindType;

    /**
     * 设备管道名称
     */
    @NotBlank(message = "设备管道名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pipelineName;

    /**
     * 介质
     */
    @NotBlank(message = "介质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String medium;

    /**
     * 温度
     */
    @NotBlank(message = "温度不能为空", groups = { AddGroup.class, EditGroup.class })
    private String temperature;

    /**
     * 压力
     */
    @NotBlank(message = "压力不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pressure;

    /**
     * 材质
     */
    @NotBlank(message = "材质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String material;

    /**
     * 规格
     */
    @NotBlank(message = "规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String format;

    /**
     * 盲板编号
     */
    @NotBlank(message = "盲板编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String blindNum;

    /**
     * 盲板编制人
     */
    @NotBlank(message = "盲板编制人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String preparedPerson;

    /**
     * 盲板编制时间
     */
    @NotNull(message = "盲板编制时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date preparationTime;

    /**
     * 盲板位置图
     */
    @NotBlank(message = "盲板位置图不能为空", groups = { AddGroup.class, EditGroup.class })
    private String blindPic;

    /**
     * 安全交底人
     */
    private String safeDisclosure;

    /**
     * 接收交底人
     */
    private String receivePerson;

    /**
     * 安全措施编制人
     */
    private String measureEditor;

    /**
     * 验收人
     */
    private String acceptPerson;

    /**
     * 验收签字
     */
    private String acceptPersonSign;

    /**
     * 验收意见
     */
    private String acceptOpinion;

    /**
     * 验收时间
     */
    private Date acceptTime;

    /**
     * 租户编号
     */
    private String tenantId;

}
