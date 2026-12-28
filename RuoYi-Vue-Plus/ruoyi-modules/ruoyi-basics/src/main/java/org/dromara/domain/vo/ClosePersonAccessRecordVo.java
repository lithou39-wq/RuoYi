package org.dromara.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.domain.ClosePersonAccessRecord;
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
 * 人员通行记录视图对象 close_person_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ClosePersonAccessRecord.class)
public class ClosePersonAccessRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long id;

    /**
     * 卡口名称
     */
    @ExcelProperty(value = "卡口名称")
    private String barriergateName;

    /**
     * 人员名称
     */
    @ExcelProperty(value = "人员名称")
    private String personName;

    /**
     * 工作单位
     */
    @ExcelProperty(value = "工作单位")
    private String workOrg;

    /**
     * 进出类型1=进2出
     */
    @ExcelProperty(value = "进出类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "close_car_access_record_in_or_out")
    private Long inOrOut;

    /**
     * 进出时间
     */
    @ExcelProperty(value = "进出时间")
    private Date time;

    /**
     * 进出图片
     */
    private String pic;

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
