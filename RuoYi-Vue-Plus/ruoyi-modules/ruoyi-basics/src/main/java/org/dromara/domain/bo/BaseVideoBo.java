package org.dromara.domain.bo;

import org.dromara.domain.BaseVideo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 视频监控设备信息业务对象 base_video
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BaseVideo.class, reverseConvertGenerate = false)
public class BaseVideoBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 摄像头名称
     */
    @NotBlank(message = "摄像头名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String videoName;

    /**
     * 摄像头编码
     */
    @NotBlank(message = "摄像头编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String videoCode;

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
     * 重大危险源id
     */
    private Long dangerId;

    /**
     * 摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他
     */
    @NotNull(message = "摄像头类型1= 中控室,2=办公室,3=装置区,4=罐区,5=库区,6=装卸区,7=固定动火区,99=其他不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "布控区域不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "是否在线，0:离线 1:在线不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long onLine;

    /**
     * 坐标点
     */
    @NotBlank(message = "坐标点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String geo;

    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;



    /**
     * 租户编号
     */
    private String tenantId;
    /** 外部ID */
    private String externalId;
}
