package org.dromara.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员通行记录对象 close_person_access_record
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("close_person_access_record")
public class ClosePersonAccessRecord extends TenantEntity {
    /**
     * 外部第三方系统的关联ID (OpenAPI 专用防重锚点)
     */
    private String externalId;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 卡口名称
     */
    private String barriergateName;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 工作单位
     */
    private String workOrg;

    /**
     * 进出类型1=进2出
     */
    private Long inOrOut;

    /**
     * 进出时间
     */
    private Date time;

    /**
     * 进出图片
     */
    private String pic;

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
