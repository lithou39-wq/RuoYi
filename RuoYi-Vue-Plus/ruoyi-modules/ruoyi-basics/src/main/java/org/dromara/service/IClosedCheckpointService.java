package org.dromara.service;

import org.dromara.domain.vo.ClosedCheckpointVo;
import org.dromara.domain.bo.ClosedCheckpointBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 卡口管理Service接口
 *
 * @author Lion Li
 * @date 2026-06-18
 */
public interface IClosedCheckpointService {

    /**
     * 查询卡口管理
     *
     * @param id 主键
     * @return 卡口管理
     */
    ClosedCheckpointVo queryById(Long id);

    /**
     * 分页查询卡口管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 卡口管理分页列表
     */
    TableDataInfo<ClosedCheckpointVo> queryPageList(ClosedCheckpointBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的卡口管理列表
     *
     * @param bo 查询条件
     * @return 卡口管理列表
     */
    List<ClosedCheckpointVo> queryList(ClosedCheckpointBo bo);

    /**
     * 新增卡口管理
     *
     * @param bo 卡口管理
     * @return 是否新增成功
     */
    Boolean insertByBo(ClosedCheckpointBo bo);

    /**
     * 修改卡口管理
     *
     * @param bo 卡口管理
     * @return 是否修改成功
     */
    Boolean updateByBo(ClosedCheckpointBo bo);

    /**
     * 校验并批量删除卡口管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
