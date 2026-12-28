package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.EmeEmeTeam;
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
 * 应急救援队伍视图对象 eme_eme_team
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeTeam.class)
public class EmeEmeTeamVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 队伍所属行政区划
     */
    @ExcelProperty(value = "队伍所属行政区划")
    private String areaCode;

    /**
     * 队伍编码
     */
    @ExcelProperty(value = "队伍编码")
    private String unitCode;

    /**
     * 队伍名称
     */
    @ExcelProperty(value = "队伍名称")
    private String unitName;

    /**
     * 队伍分类1=专业应急救援力量;2=社会应急力量;3=基层应急救援力量;4=企业队伍
     */
    @ExcelProperty(value = "队伍分类", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_team_unit_type")
    private Long unitType;

    /**
     * 队伍建制1=大队2=支队3=中队4=独立中队5=小队
     */
    @ExcelProperty(value = "队伍建制", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_team_unit_size")
    private Long unitSize;

    /**
     * 擅长事故1=爆炸事故2=火灾事故3=灼烫事故4=中毒和窒息事故5=泄漏事故6=大范围停电事故7=特种设备事故8=有限空间事故9=其他事故
     */
    @ExcelProperty(value = "擅长事故", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_team_good_accident_type")
    private Long goodAccidentType;

    /**
     * 标准化等级1=一级2=二级3=三级4=特级5=其他
     */
    @ExcelProperty(value = "标准化等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_team_standard_level")
    private Long standardLevel;

    /**
     * 成立日期
     */
    @ExcelProperty(value = "成立日期")
    private Date establishDate;

    /**
     * 值班室电话
     */
    @ExcelProperty(value = "值班室电话")
    private String dutyTel;

    /**
     * 总人数
     */
    @ExcelProperty(value = "总人数")
    private Long total;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String leader;

    /**
     * 负责人手机号
     */
    @ExcelProperty(value = "负责人手机号")
    private String leaderTel;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

    /**
     * 主要装备描述
     */
    @ExcelProperty(value = "主要装备描述")
    private String mainEquipment;

    /**
     * 专长描述
     */
    @ExcelProperty(value = "专长描述")
    private String specialtyDescription;

    /**
     * 救援经历
     */
    @ExcelProperty(value = "救援经历")
    private String rescueExperience;

    /**
     * 坐标点
     */
    private String geo;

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
