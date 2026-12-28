package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeInstitution;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 应急机构视图对象 eme_eme_org
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeInstitution.class)
public class EmeEmeInstitutionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 机构编码
     */
    @ExcelProperty(value = "机构编码")
    private String institutionCode;

    /**
     * 机构名称
     */
    @ExcelProperty(value = "机构名称")
    private String institutionName;

    /**
     * 机构类型1=市应急委2=市应急办3=专项应急指挥部4=区县应急办5=专家顾问6=宣传机构7=消防机构8=安防机构9=通讯保障10=交通保障11=医疗救护12=专业处置13=综合保障14=应急抢险15=其他
     */
    @ExcelProperty(value = "机构类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_org_type")
    private Long type;

    /**
     * 机构级别1=国家级2=省级3=市级4=县级5=企业
     */
    @ExcelProperty(value = "机构级别", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_expert_export_level")
    private Long leve;

    /**
     * 应急组织职责
     */
    @ExcelProperty(value = "应急组织职责")
    private String duty;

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
