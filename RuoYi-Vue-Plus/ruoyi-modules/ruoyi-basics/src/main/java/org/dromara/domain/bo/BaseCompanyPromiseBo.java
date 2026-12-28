package org.dromara.domain.bo;

import org.dromara.domain.BaseCompanyPromise;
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
 * 企业承诺业务对象 base_company_promise
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseCompanyPromise.class, reverseConvertGenerate = false)
public class BaseCompanyPromiseBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 生产装置套数
     */
    @NotNull(message = "生产装置套数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long unitsNum;

    /**
     * 运行装置套数
     */
    @NotNull(message = "运行装置套数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long runNum;

    /**
     * 停产装置套数
     */
    @NotNull(message = "停产装置套数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long parkNum;

    /**
     * 重点监管工艺种类
     */
    @NotNull(message = "重点监管工艺种类不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long processNum;

    /**
     * 重点监管危化品种类
     */
    @NotNull(message = "重点监管危化品种类不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dangerNum;

    /**
     * 断路用电数量
     */
    @NotNull(message = "断路用电数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long roadWorkNum;

    /**
     * 动土作业数量
     */
    @NotNull(message = "动土作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long soilWorkNum;

    /**
     * 高处作业数量
     */
    @NotNull(message = "高处作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long highWorkNum;

    /**
     * 临时用电作业数量
     */
    @NotNull(message = "临时用电作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long electricityWorkNum;

    /**
     * 吊装作业数量
     */
    @NotNull(message = "吊装作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long liftingWorkNum;

    /**
     * 盲板作业数量
     */
    @NotNull(message = "盲板作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long blindplateWorkNum;

    /**
     * 特级动火作业数量
     */
    @NotNull(message = "特级动火作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long firesWorkNum;

    /**
     * 二级动火作业数量
     */
    @NotNull(message = "二级动火作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fire2WorkNum;

    /**
     * 一级动火作业数量
     */
    @NotNull(message = "一级动火作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fire1WorkNum;

    /**
     * 受限空间作业数量
     */
    @NotNull(message = "受限空间作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long spaceWorkNum;

    /**
     * 检维修作业数量
     */
    @NotNull(message = "检维修作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inspectionWorkNum;

    /**
     * 是否承包商作业，0=否1=是
     */
    @NotNull(message = "是否承包商作业，0=否1=是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long contractor;

    /**
     * 是否处于开停车状态，0停车，1开车
     */
    @NotNull(message = "是否处于开停车状态，0停车，1开车不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long openParking;

    /**
     * 正在开停车装置数
     */
    private Long openParkingNum;

    /**
     * 是否处于试生产期，0否，1是
     */
    @NotNull(message = "是否处于试生产期，0否，1是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trialProduction;

    /**
     * 有无重大隐患，0否，1是
     */
    @NotNull(message = "有无重大隐患，0否，1是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hasHazards;

    /**
     * 一级危险源数量
     */
    private Long hazardRank1;

    /**
     * 二级危险源数量
     */
    private Long hazardRank2;

    /**
     * 三级危险源数量
     */
    private Long hazardRank3;

    /**
     * 四级危险源数量
     */
    private Long hazardRank4;

    /**
     * 非重大危险源数量
     */
    private Long hazardRank5;

    /**
     * 是否处于开展中，0否，1是
     */
    @NotNull(message = "是否处于开展中，0否，1是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isLaunch;

    /**
     * 风险级别 0未填报 4低风险 3一般风险 2较大风险 1重大风险
     */
    @NotNull(message = "风险级别 0未填报 4低风险 3一般风险 2较大风险 1重大风险不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long riskGrade;

    /**
     * 承诺日期
     */
    private Date createDate;

    /**
     * 承诺时间
     */
    private Date promiseTime;
    private Date promiseTimeStart;
    private Date promiseTimeEnd;
    /**
     * 承诺人
     */
    @NotBlank(message = "承诺人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String commitment;

    /**
     * 承诺公告
     */
    @NotBlank(message = "承诺公告不能为空", groups = { AddGroup.class, EditGroup.class })
    private String promiseNotice;

    /**
     * 承诺状态 0待承诺 1已承诺 2同步省平台成功 3同步失败
     */
    @NotNull(message = "承诺状态 0待承诺 1已承诺 2同步省平台成功 3同步失败不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long status;

    /**
     * 倒灌作业数量
     */
    @NotNull(message = "倒灌作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long backflowNum;

    /**
     * 清灌作业数量
     */
    @NotNull(message = "清灌作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long cleanupNum;

    /**
     * 切水作业数量
     */
    @NotNull(message = "切水作业数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long cutWaterNum;

    /**
     * 变更作业数量
     */
    private Long changeNum;

    /**
     * 试生产数量
     */
    @NotNull(message = "试生产数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long trialProductionNum;

    /**
     * 承包商作业数量
     */
    private Long contractorNum;

    /**
     * 值班领导
     */
    private String leader;

    /**
     * 值班领导电话
     */
    private String leaderPhone;

    /**
     * 开车装置数
     */
    @NotNull(message = "开车装置数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long workNumber;

    /**
     * 停车装置数
     */
    @NotNull(message = "停车装置数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long notWorkNumber;

    /**
     * 检维修套数
     */
    @NotNull(message = "检维修套数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long overhaulNumber;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
