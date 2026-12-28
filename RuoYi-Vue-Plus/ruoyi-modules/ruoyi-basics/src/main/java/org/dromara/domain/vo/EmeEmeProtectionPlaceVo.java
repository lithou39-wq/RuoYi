package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeProtectionPlace;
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
 * 重点防护目标视图对象 eme_eme_protection_place
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeProtectionPlace.class)
public class EmeEmeProtectionPlaceVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 防护目标名称编码
     */
    @ExcelProperty(value = "防护目标名称编码")
    private String placeCode;

    /**
     * 防护目标名称名称
     */
    @ExcelProperty(value = "防护目标名称名称")
    private String placeName;

    /**
     * 所属行政区划
     */
    @ExcelProperty(value = "所属行政区划")
    private String areaCode;

    /**
     * 防护目标类型:1=党政机关,2=学校,3=科研机构,4=新闻广播机构,5=公众聚集场所6=居民区7=金融机构8=监测台站9=自然保护区10=通信系统11=公路基础设施12=水利设施13=电力基础设施14=石油天然气设施15=城市基础设施16=其他防护目标
     */
    @ExcelProperty(value = "防护目标类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_protection_place_place_type")
    private Long placeType;

    /**
     * 人口密度1=人数<30;2=30<=人数<100;3=人数≥100
     */
    @ExcelProperty(value = "人口密度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_protection_place_population_density")
    private Long populationDensity;

    /**
     * 是否高敏感场所1=是0否
     */
    @ExcelProperty(value = "是否高敏感场所", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long isKeyPlace;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String leader;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String leaderTel;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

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
