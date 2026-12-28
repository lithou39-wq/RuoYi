package org.dromara.domain.vo;

import org.dromara.domain.EmeEmeMaterial;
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
 * 应急物资信息视图对象 eme_eme_material
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EmeEmeMaterial.class)
public class EmeEmeMaterialVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 物资名称
     */
    @ExcelProperty(value = "物资名称")
    private String materialName;

    /**
     * 物资编码
     */
    @ExcelProperty(value = "物资编码")
    private String materialCode;

    /**
     * 所属行政区划
     */
    @ExcelProperty(value = "所属行政区划")
    private String areaCode;

    /**
     * 物资大类。参考物资在GB/T 38565 中的分类信息。
     */
    @ExcelProperty(value = "物资大类。参考物资在GB/T 38565 中的分类信息。", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_material_material_one_type")
    private String materialOneType;

    /**
     * 物资小类。参考物资在GB/T 38565 中的分类信息。
     */
    @ExcelProperty(value = "物资小类。参考物资在GB/T 38565 中的分类信息。", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_material_material_two_type")
    private String materialTwoType;

    /**
     * 用途1=自然灾害2=事故灾难3=公共卫生事件4=社会安全事件
     */
    @ExcelProperty(value = "用途", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_material_material_use")
    private Long materialUse;

    /**
     * 物资状态1=在用2=闲置3=维修中4=报废5=过期6=调拨中7=短缺8=盘点中
     */
    @ExcelProperty(value = "物资状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "eme_eme_material_material_status")
    private Long materialStatus;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    private Long number;

    /**
     * 物资仓库ID
     */
    private Long emeWarehouseId;

    @ExcelProperty(value = "物资仓库")
    private String emeWarehouseName;

    /**
     * 应急队伍ID
     */
    private Long emeTeamId;

    @ExcelProperty(value = "应急队伍")
    private String emeTeamName;

    /**
     * 部门ID
     */
    private Long deptId;

    /**
     * 存储和运输要求
     */
    @ExcelProperty(value = "存储和运输要求")
    private String storageTransportRequirement;

    /**
     * 存放位置。物资存放位置信息描述。
     */
    @ExcelProperty(value = "存放位置。物资存放位置信息描述。")
    private String address;

    /**
     * 坐标点
     */
    private String geo;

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
     * 租户ID
     */
    private String tenantId;

    /**
     * 公司名称
     */
    @org.dromara.common.translation.annotation.Translation(type = org.dromara.common.translation.constant.TransConstant.TENANT_ID_TO_COMPANY_NAME, mapper = "tenantId")
    private String companyName;

}
