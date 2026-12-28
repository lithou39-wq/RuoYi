package org.dromara.service;

import org.dromara.domain.vo.EmeEmePlanTaskVo;
import org.dromara.domain.bo.EmeEmePlanTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 预案节点任务Service接口
 *
 * @author Lion Li
 * @date 2026-04-27
 */
public interface IEmeEmePlanTaskService {

    /**
     * 查询预案节点任务
     *
     * @param id 主键
     * @return 预案节点任务
     */
    EmeEmePlanTaskVo queryById(Long id);

    /**
     * 分页查询预案节点任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 预案节点任务分页列表
     */
    TableDataInfo<EmeEmePlanTaskVo> queryPageList(EmeEmePlanTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的预案节点任务列表
     *
     * @param bo 查询条件
     * @return 预案节点任务列表
     */
    List<EmeEmePlanTaskVo> queryList(EmeEmePlanTaskBo bo);

    /**
     * 新增预案节点任务
     *
     * @param bo 预案节点任务
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmePlanTaskBo bo);

    /**
     * 修改预案节点任务
     *
     * @param bo 预案节点任务
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmePlanTaskBo bo);

    /**
     * 校验并批量删除预案节点任务信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
