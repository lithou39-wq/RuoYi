package org.dromara.service;

import org.dromara.domain.vo.AlarmVideoAlarmRecordVo;
import org.dromara.domain.bo.AlarmVideoAlarmRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 视频报警记录Service接口
 *
 * @author Lion Li
 * @date 2026-05-20
 */
public interface IAlarmVideoAlarmRecordService {

    /**
     * 查询视频报警记录
     *
     * @param id 主键
     * @return 视频报警记录
     */
    AlarmVideoAlarmRecordVo queryById(Long id);

    /**
     * 分页查询视频报警记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 视频报警记录分页列表
     */
    TableDataInfo<AlarmVideoAlarmRecordVo> queryPageList(AlarmVideoAlarmRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的视频报警记录列表
     *
     * @param bo 查询条件
     * @return 视频报警记录列表
     */
    List<AlarmVideoAlarmRecordVo> queryList(AlarmVideoAlarmRecordBo bo);

    /**
     * 新增视频报警记录
     *
     * @param bo 视频报警记录
     * @return 是否新增成功
     */
    Boolean insertByBo(AlarmVideoAlarmRecordBo bo);

    /**
     * 修改视频报警记录
     *
     * @param bo 视频报警记录
     * @return 是否修改成功
     */
    Boolean updateByBo(AlarmVideoAlarmRecordBo bo);

    /**
     * 校验并批量删除视频报警记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
