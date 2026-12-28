package org.dromara.service;

import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.domain.bo.AlarmSensorPushSmsBo;
import org.dromara.domain.vo.AlarmSensorPushSmsVo;

import java.util.Collection;
import java.util.List;

/**
 * 感知报警推送记录Service接口
 *
 * @author Lion Li
 * @date 2026-06-11
 */
public interface IAlarmSensorPushSmsService {

    /**
     * 查询感知报警推送记录
     *
     * @param id 主键
     * @return 感知报警推送记录
     */
    AlarmSensorPushSmsVo queryById(Long id);

    /**
     * 分页查询感知报警推送记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 感知报警推送记录分页列表
     */
    TableDataInfo<AlarmSensorPushSmsVo> queryPageList(AlarmSensorPushSmsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的感知报警推送记录列表
     *
     * @param bo 查询条件
     * @return 感知报警推送记录列表
     */
    List<AlarmSensorPushSmsVo> queryList(AlarmSensorPushSmsBo bo);

    /**
     * 新增感知报警推送记录
     *
     * @param bo 感知报警推送记录
     * @return 是否新增成功
     */
    Boolean insertByBo(AlarmSensorPushSmsBo bo);

    /**
     * 修改感知报警推送记录
     *
     * @param bo 感知报警推送记录
     * @return 是否修改成功
     */
    Boolean updateByBo(AlarmSensorPushSmsBo bo);

    /**
     * 校验并批量删除感知报警推送记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
