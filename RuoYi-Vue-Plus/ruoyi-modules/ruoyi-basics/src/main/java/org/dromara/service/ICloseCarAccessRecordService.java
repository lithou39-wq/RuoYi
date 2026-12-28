package org.dromara.service;

import org.dromara.domain.vo.CloseCarAccessRecordVo;
import org.dromara.domain.bo.CloseCarAccessRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 车辆通行记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface ICloseCarAccessRecordService {

    /**
     * 查询车辆通行记录
     *
     * @param id 主键
     * @return 车辆通行记录
     */
    CloseCarAccessRecordVo queryById(Long id);

    /**
     * 分页查询车辆通行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆通行记录分页列表
     */
    TableDataInfo<CloseCarAccessRecordVo> queryPageList(CloseCarAccessRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的车辆通行记录列表
     *
     * @param bo 查询条件
     * @return 车辆通行记录列表
     */
    List<CloseCarAccessRecordVo> queryList(CloseCarAccessRecordBo bo);

    /**
     * 新增车辆通行记录
     *
     * @param bo 车辆通行记录
     * @return 是否新增成功
     */
    Boolean insertByBo(CloseCarAccessRecordBo bo);

    /**
     * 修改车辆通行记录
     *
     * @param bo 车辆通行记录
     * @return 是否修改成功
     */
    Boolean updateByBo(CloseCarAccessRecordBo bo);

    /**
     * 校验并批量删除车辆通行记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
