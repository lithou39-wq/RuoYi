package org.dromara.service;

import org.dromara.domain.vo.ThreeInputTaskVo;
import org.dromara.domain.bo.ThreeInputTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三录入-检查任务Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IThreeInputTaskService {

    /**
     * 查询三录入-检查任务
     *
     * @param id 主键
     * @return 三录入-检查任务
     */
    ThreeInputTaskVo queryById(Long id);

    /**
     * 分页查询三录入-检查任务列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查任务分页列表
     */
    TableDataInfo<ThreeInputTaskVo> queryPageList(ThreeInputTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三录入-检查任务列表
     *
     * @param bo 查询条件
     * @return 三录入-检查任务列表
     */
    List<ThreeInputTaskVo> queryList(ThreeInputTaskBo bo);

    /**
     * 新增三录入-检查任务
     *
     * @param bo 三录入-检查任务
     * @return 是否新增成功
     */
    Boolean insertByBo(ThreeInputTaskBo bo);

    /**
     * 修改三录入-检查任务
     *
     * @param bo 三录入-检查任务
     * @return 是否修改成功
     */
    Boolean updateByBo(ThreeInputTaskBo bo);

    /**
     * 校验并批量删除三录入-检查任务信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
