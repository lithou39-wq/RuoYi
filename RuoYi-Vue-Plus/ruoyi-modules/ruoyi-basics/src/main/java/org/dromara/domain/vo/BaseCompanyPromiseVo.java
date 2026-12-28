package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.BaseCompanyPromise;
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
 * 企业承诺视图对象 base_company_promise
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseCompanyPromise.class)
public class BaseCompanyPromiseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 生产装置套数
     */
    @ExcelProperty(value = "生产装置套数")
    private Long unitsNum;

    /**
     * 运行装置套数
     */
    @ExcelProperty(value = "运行装置套数")
    private Long runNum;

    /**
     * 停产装置套数
     */
    @ExcelProperty(value = "停产装置套数")
    private Long parkNum;

    /**
     * 重点监管工艺种类
     */
    @ExcelProperty(value = "重点监管工艺种类")
    private Long processNum;

    /**
     * 重点监管危化品种类
     */
    @ExcelProperty(value = "重点监管危化品种类")
    private Long dangerNum;

    /**
     * 断路用电数量
     */
    @ExcelProperty(value = "断路用电数量")
    private Long roadWorkNum;

    /**
     * 动土作业数量
     */
    @ExcelProperty(value = "动土作业数量")
    private Long soilWorkNum;

    /**
     * 高处作业数量
     */
    @ExcelProperty(value = "高处作业数量")
    private Long highWorkNum;

    /**
     * 临时用电作业数量
     */
    @ExcelProperty(value = "临时用电作业数量")
    private Long electricityWorkNum;

    /**
     * 吊装作业数量
     */
    @ExcelProperty(value = "吊装作业数量")
    private Long liftingWorkNum;

    /**
     * 盲板作业数量
     */
    @ExcelProperty(value = "盲板作业数量")
    private Long blindplateWorkNum;

    /**
     * 特级动火作业数量
     */
    @ExcelProperty(value = "特级动火作业数量")
    private Long firesWorkNum;

    /**
     * 二级动火作业数量
     */
    @ExcelProperty(value = "二级动火作业数量")
    private Long fire2WorkNum;

    /**
     * 一级动火作业数量
     */
    @ExcelProperty(value = "一级动火作业数量")
    private Long fire1WorkNum;

    /**
     * 受限空间作业数量
     */
    @ExcelProperty(value = "受限空间作业数量")
    private Long spaceWorkNum;

    /**
     * 检维修作业数量
     */
    @ExcelProperty(value = "检维修作业数量")
    private Long inspectionWorkNum;

    /**
     * 是否承包商作业，0=否1=是
     */
    @ExcelProperty(value = "是否承包商作业", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long contractor;

    /**
     * 是否处于开停车状态，0停车，1开车
     */
    @ExcelProperty(value = "是否处于开停车状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_device_start_stop_info_start_stop_type")
    private Long openParking;

    /**
     * 正在开停车装置数
     */
    @ExcelProperty(value = "正在开停车装置数")
    private Long openParkingNum;

    /**
     * 是否处于试生产期，0否，1是
     */
    @ExcelProperty(value = "是否处于试生产期", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long trialProduction;

    /**
     * 有无重大隐患，0否，1是
     */
    @ExcelProperty(value = "有无重大隐患", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long hasHazards;

    /**
     * 一级危险源数量
     */
    @ExcelProperty(value = "一级危险源数量")
    private Long hazardRank1;

    /**
     * 二级危险源数量
     */
    @ExcelProperty(value = "二级危险源数量")
    private Long hazardRank2;

    /**
     * 三级危险源数量
     */
    @ExcelProperty(value = "三级危险源数量")
    private Long hazardRank3;

    /**
     * 四级危险源数量
     */
    @ExcelProperty(value = "四级危险源数量")
    private Long hazardRank4;

    /**
     * 非重大危险源数量
     */
    @ExcelProperty(value = "非重大危险源数量")
    private Long hazardRank5;

    /**
     * 是否处于开展中，0否，1是
     */
    @ExcelProperty(value = "是否处于开展中", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isLaunch;

    /**
     * 风险级别 0未填报 4低风险 3一般风险 2较大风险 1重大风险
     */
    @ExcelProperty(value = "风险级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_promise_risk_grade")
    private Long riskGrade;

    /**
     * 承诺日期
     */
    @ExcelProperty(value = "承诺日期")
    private Date createDate;

    /**
     * 承诺时间
     */
    @ExcelProperty(value = "承诺时间")
    private Date promiseTime;

    /**
     * 承诺人
     */
    @ExcelProperty(value = "承诺人")
    private String commitment;

    /**
     * 承诺公告
     */
    @ExcelProperty(value = "承诺公告")
    private String promiseNotice;

    /**
     * 承诺状态 0待承诺 1已承诺 2同步省平台成功 3同步失败
     */
    @ExcelProperty(value = "承诺状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_company_promise_status")
    private Long status;

    /**
     * 倒灌作业数量
     */
    @ExcelProperty(value = "倒灌作业数量")
    private Long backflowNum;

    /**
     * 清灌作业数量
     */
    @ExcelProperty(value = "清灌作业数量")
    private Long cleanupNum;

    /**
     * 切水作业数量
     */
    @ExcelProperty(value = "切水作业数量")
    private Long cutWaterNum;

    /**
     * 变更作业数量
     */
    @ExcelProperty(value = "变更作业数量")
    private Long changeNum;

    /**
     * 试生产数量
     */
    @ExcelProperty(value = "试生产数量")
    private Long trialProductionNum;

    /**
     * 承包商作业数量
     */
    @ExcelProperty(value = "承包商作业数量")
    private Long contractorNum;

    /**
     * 值班领导
     */
    @ExcelProperty(value = "值班领导")
    private String leader;

    /**
     * 值班领导电话
     */
    @ExcelProperty(value = "值班领导电话")
    private String leaderPhone;

    /**
     * 开车装置数
     */
    @ExcelProperty(value = "开车装置数")
    private Long workNumber;

    /**
     * 停车装置数
     */
    @ExcelProperty(value = "停车装置数")
    private Long notWorkNumber;

    /**
     * 检维修套数
     */
    @ExcelProperty(value = "检维修套数")
    private Long overhaulNumber;



    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;
}
