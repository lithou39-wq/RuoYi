package org.dromara.domain.vo;

import org.dromara.domain.BaseVideo;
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
 * 视频监控设备信息视图对象 base_video
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BaseVideo.class)
public class BaseVideoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 摄像头名称
     */
    @ExcelProperty(value = "摄像头名称")
    private String videoName;

    /**
     * 摄像头编码
     */
    @ExcelProperty(value = "摄像头编码")
    private String videoCode;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    @ExcelProperty(value = "设备类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_poi_type")
    private Long poiType;

    /**
     * 所属设备ID
     */
    private Long poiId;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String poiName;

    /**
     * 重大危险源id
     */
    private Long dangerId;
    @ExcelProperty(value = "所属重大危险源")
    private String hazardName;

    /**
     * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
     */
    @ExcelProperty(value = "摄像头类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_video_video_type")
    private Long videoType;

    /**
     * 拍摄像素
     */
    @ExcelProperty(value = "拍摄像素")
    private String picturePixel;

    /**
     * 图像分辨率
     */
    @ExcelProperty(value = "图像分辨率")
    private String resolutionRatio;

    /**
     * 布控区域
     */
    @ExcelProperty(value = "布控区域")
    private String distributionControlArea;

    /**
     * 生产厂家
     */
    @ExcelProperty(value = "生产厂家")
    private String manufacturer;

    /**
     * 主要技术参数
     */
    @ExcelProperty(value = "主要技术参数")
    private String mainTechnicalParameters;

    /**
     * 视频设备ip地址
     */
    @ExcelProperty(value = "视频设备ip地址")
    private String videoIpAddr;

    /**
     * 视频播放地址
     */
    @ExcelProperty(value = "视频播放地址")
    private String serverAddr;

    /**
     * 硬盘刻录机地址
     */
    @ExcelProperty(value = "硬盘刻录机地址")
    private String nvrAddr;

    /**
     * 信号类型1=模拟信号（CVBS）2=网络信号（IP）3=SDI 信号（HD-SDI/3G-SDI）4=AHD / CVI / TVI（同轴高清）5=其他
     */
    @ExcelProperty(value = "信号类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_video_signal_types")
    private Long signalTypes;

    /**
     * 是否高清 0:否 1：是
     */
    @ExcelProperty(value = "是否高清", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "bus_yes_no")
    private Long highDefinition;

    /**
     * 通道地址
     */
    @ExcelProperty(value = "通道地址")
    private String channelNo;

    /**
     * 是否在线，0:离线 1:在线
     */
    @ExcelProperty(value = "是否在线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "base_sensor_running_status")
    private Long onLine;

    /**
     * 坐标点
     */
    private String geo;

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
