package org.dromara.service;

import org.dromara.domain.vo.ThreeInputTaskCheckItemVo;
import org.dromara.domain.bo.ThreeInputTaskCheckItemBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三录入-检查项信息Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IThreeInputTaskCheckItemService {

    /**
     * 查询三录入-检查项信息
     *
     * @param id 主键
     * @return 三录入-检查项信息
     */
    ThreeInputTaskCheckItemVo queryById(Long id);

    /**
     * 分页查询三录入-检查项信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查项信息分页列表
     */
    TableDataInfo<ThreeInputTaskCheckItemVo> queryPageList(ThreeInputTaskCheckItemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三录入-检查项信息列表
     *
     * @param bo 查询条件
     * @return 三录入-检查项信息列表
     */
    List<ThreeInputTaskCheckItemVo> queryList(ThreeInputTaskCheckItemBo bo);

    /**
     * 新增三录入-检查项信息
     *
     * @param bo 三录入-检查项信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ThreeInputTaskCheckItemBo bo);

    /**
     * 修改三录入-检查项信息
     *
     * @param bo 三录入-检查项信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ThreeInputTaskCheckItemBo bo);

    /**
     * 校验并批量删除三录入-检查项信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
