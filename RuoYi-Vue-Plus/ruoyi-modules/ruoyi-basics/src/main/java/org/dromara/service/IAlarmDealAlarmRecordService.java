package org.dromara.service;

import org.dromara.domain.vo.AlarmDealAlarmRecordVo;
import org.dromara.domain.bo.AlarmDealAlarmRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 报警处理记录Service接口
 *
 * @author Lion Li
 * @date 2026-05-20
 */
public interface IAlarmDealAlarmRecordService {

    /**
     * 查询报警处理记录
     *
     * @param id 主键
     * @return 报警处理记录
     */
    AlarmDealAlarmRecordVo queryById(Long id);

    /**
     * 根据类型和关联alarmId查询报警处理记录
     *
     * @param alarmType 类型
     * @param alarmId   报警ID
     * @return 报警处理记录
     */
    AlarmDealAlarmRecordVo queryByAlarmId(Long alarmType, Long alarmId);

    /**
     * 分页查询报警处理记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报警处理记录分页列表
     */
    TableDataInfo<AlarmDealAlarmRecordVo> queryPageList(AlarmDealAlarmRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的报警处理记录列表
     *
     * @param bo 查询条件
     * @return 报警处理记录列表
     */
    List<AlarmDealAlarmRecordVo> queryList(AlarmDealAlarmRecordBo bo);

    /**
     * 新增报警处理记录
     *
     * @param bo 报警处理记录
     * @return 是否新增成功
     */
    Boolean insertByBo(AlarmDealAlarmRecordBo bo);

    /**
     * 修改报警处理记录
     *
     * @param bo 报警处理记录
     * @return 是否修改成功
     */
    Boolean updateByBo(AlarmDealAlarmRecordBo bo);

    /**
     * 校验并批量删除报警处理记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
