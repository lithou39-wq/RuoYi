package org.dromara.domain.bo;

import org.dromara.domain.TiktTiktJob;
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
 * 特殊作业活动信息业务对象 tikt_tikt_job
 *
 * @author Lion Li
 * @date 2026-04-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TiktTiktJob.class, reverseConvertGenerate = false)
public class TiktTiktJobBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 申请人默认当前人，可以选择
     */
    @NotNull(message = "申请人默认当前人，可以选择不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long applicantId;

    /**
     * 作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业
     */
    @NotBlank(message = "作业类型[多选]:1=动火作业,2=受限空间作业,3=盲板抽堵作业,4=高处作业,5=吊装作业,6=临时用电作业,7=动土作业,8=断路作业不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ticketType;

    /**
     * 作业实际开始
     */
    @NotNull(message = "作业实际开始不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 作业结束时间
     */
    @NotNull(message = "作业结束时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endTime;

    /**
     * 作业地点
     */
    @NotBlank(message = "作业地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ticketPosition;

    /**
     * 作业内容
     */
    @NotBlank(message = "作业内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ticketContent;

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
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 监护人员
     */
    @NotNull(message = "监护人员不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 施工人员ID,是承包商作业对应承包商人员否则企业人员
     */
    @NotBlank(message = "施工人员ID,是承包商作业对应承包商人员否则企业人员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workerIds;

    /**
     * 施工人员姓名，通过英文逗号隔开
     */
    @NotBlank(message = "施工人员姓名，通过英文逗号隔开不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workerName;

    /**
     * 施工单位统一社会信用代码，当是承包商作业时自动填充
     */
    private String socialCreditCode;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
}
