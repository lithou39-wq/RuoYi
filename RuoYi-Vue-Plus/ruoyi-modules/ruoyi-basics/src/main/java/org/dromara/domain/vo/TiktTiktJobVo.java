package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.TiktTiktJob;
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
 * 特殊作业活动信息视图对象 tikt_tikt_job
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TiktTiktJob.class)
public class TiktTiktJobVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 申请人默认当前人，可以选择
     */
    private Long applicantId;
    @ExcelProperty(value = "申请人")
    private String applicantName;
    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @ExcelProperty(value = "作业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "prev_risk_unit_special_work_type")
    private String ticketType;

    /**
     * 作业实际开始
     */
    @ExcelProperty(value = "作业实际开始")
    private Date startTime;

    /**
     * 作业结束时间
     */
    @ExcelProperty(value = "作业结束时间")
    private Date endTime;

    /**
     * 作业地点
     */
    @ExcelProperty(value = "作业地点")
    private String ticketPosition;

    /**
     * 作业内容
     */
    @ExcelProperty(value = "作业内容")
    private String ticketContent;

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
     * 坐标点
     */
    private String geo;

    /**
     * 监护人员
     */
    @ExcelProperty(value = "监护人员")
    private Long supervisorId;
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
    @ExcelProperty(value = "施工单位")
    private String workDepartmentName;
    /**
     * 施工人员ID,是承包商作业对应承包商人员否则企业人员
     */
    private String workerIds;

    /**
     * 施工人员姓名，通过英文逗号隔开
     */
    @ExcelProperty(value = "施工人员姓名，通过英文逗号隔开")
    private String workerName;

    /**
     * 施工单位统一社会信用代码，当是承包商作业时自动填充
     */
    @ExcelProperty(value = "施工单位统一社会信用代码，当是承包商作业时自动填充")
    private String socialCreditCode;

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

}
