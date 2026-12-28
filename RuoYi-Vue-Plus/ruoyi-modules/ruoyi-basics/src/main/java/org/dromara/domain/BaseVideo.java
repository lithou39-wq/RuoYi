package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 视频监控设备信息对象 base_video
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_video")
public class BaseVideo extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 摄像头名称
     */
    private String videoName;

    /**
     * 摄像头编码
     */
    private String videoCode;

    /**
     * 所属重大危险源
     */
    private Long dangerId;

    /**
     * 设备类型1=储罐2=仓库3=生产装置4=设备设施
     */
    private Long poiType;

    /**
     * 所属设备ID
     */
    private Long poiId;

    /**
     * 设备名称
     */
    private String poiName;

    /**
     * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
     */
    private Long videoType;

    /**
     * 拍摄像素
     */
    private String picturePixel;

    /**
     * 图像分辨率
     */
    private String resolutionRatio;

    /**
     * 布控区域
     */
    private String distributionControlArea;

    /**
     * 生产厂家
     */
    private String manufacturer;

    /**
     * 主要技术参数
     */
    private String mainTechnicalParameters;

    /**
     * 视频设备ip地址
     */
    private String videoIpAddr;

    /**
     * 视频播放地址
     */
    private String serverAddr;

    /**
     * 硬盘刻录机地址
     */
    private String nvrAddr;

    /**
     * 信号类型1=模拟信号（CVBS）2=网络信号（IP）3=SDI 信号（HD-SDI/3G-SDI）4=AHD / CVI / TVI（同轴高清）5=其他
     */
    private Long signalTypes;

    /**
     * 是否高清 0:否 1：是
     */
    private Long highDefinition;

    /**
     * 通道地址
     */
    private String channelNo;

    /**
     * 是否在线，0:离线 1:在线
     */
    private Long onLine;

    /**
     * 坐标点
     */
    private String geo;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
