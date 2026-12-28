package org.dromara.service;

import org.dromara.domain.vo.AlarmSensorAlarmRecordVo;
import org.dromara.domain.bo.AlarmSensorAlarmRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 传感器报警记录Service接口
 *
 * @author Lion Li
 * @date 2026-05-20
 */
public interface IAlarmSensorAlarmRecordService {

    /**
     * 查询传感器报警记录
     *
     * @param id 主键
     * @return 传感器报警记录
     */
    AlarmSensorAlarmRecordVo queryById(Long id);

    /**
     * 分页查询传感器报警记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 传感器报警记录分页列表
     */
    TableDataInfo<AlarmSensorAlarmRecordVo> queryPageList(AlarmSensorAlarmRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的传感器报警记录列表
     *
     * @param bo 查询条件
     * @return 传感器报警记录列表
     */
    List<AlarmSensorAlarmRecordVo> queryList(AlarmSensorAlarmRecordBo bo);

    /**
     * 新增传感器报警记录
     *
     * @param bo 传感器报警记录
     * @return 是否新增成功
     */
    Boolean insertByBo(AlarmSensorAlarmRecordBo bo);

    /**
     * 修改传感器报警记录
     *
     * @param bo 传感器报警记录
     * @return 是否修改成功
     */
    Boolean updateByBo(AlarmSensorAlarmRecordBo bo);

    /**
     * 校验并批量删除传感器报警记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
