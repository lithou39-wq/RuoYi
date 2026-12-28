package org.dromara.domain.bo;

import org.dromara.domain.BaseDutyManage;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 值班管理业务对象 base_duty_manage
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseDutyManage.class, reverseConvertGenerate = false)
public class BaseDutyManageBo extends BaseEntity {

    @NotNull(message = "20不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 值班时间
     */
    @NotNull(message = "值班时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date dutyDate;

    /**
     * 值班班次1=班次一;2=班次二；3=班次三
     */
    @NotNull(message = "值班班次1=班次一;2=班次二；3=班次三不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dutyNum;

    /**
     * 上岗时间
     */
    @NotNull(message = "上岗时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startTime;

    /**
     * 离岗时间
     */
    @NotNull(message = "离岗时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endTime;

    /**
     * 星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日
     */
    @NotNull(message = "星期:1=星期一2=星期二3=星期三4=星期四5=星期五6=星期六7=星期日不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long week;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 人员集合
     */
    private List<BaseDutyPersonBo> personBoList;

    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
