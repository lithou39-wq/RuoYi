package org.dromara.service;

import org.dromara.domain.vo.ClosePersonAccessRecordVo;
import org.dromara.domain.bo.ClosePersonAccessRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 人员通行记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface IClosePersonAccessRecordService {

    /**
     * 查询人员通行记录
     *
     * @param id 主键
     * @return 人员通行记录
     */
    ClosePersonAccessRecordVo queryById(Long id);

    /**
     * 分页查询人员通行记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员通行记录分页列表
     */
    TableDataInfo<ClosePersonAccessRecordVo> queryPageList(ClosePersonAccessRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的人员通行记录列表
     *
     * @param bo 查询条件
     * @return 人员通行记录列表
     */
    List<ClosePersonAccessRecordVo> queryList(ClosePersonAccessRecordBo bo);

    /**
     * 新增人员通行记录
     *
     * @param bo 人员通行记录
     * @return 是否新增成功
     */
    Boolean insertByBo(ClosePersonAccessRecordBo bo);

    /**
     * 修改人员通行记录
     *
     * @param bo 人员通行记录
     * @return 是否修改成功
     */
    Boolean updateByBo(ClosePersonAccessRecordBo bo);

    /**
     * 校验并批量删除人员通行记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
