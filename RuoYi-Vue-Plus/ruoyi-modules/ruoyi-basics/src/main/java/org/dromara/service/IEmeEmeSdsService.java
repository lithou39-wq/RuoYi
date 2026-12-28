package org.dromara.service;

import org.dromara.domain.vo.EmeEmeSdsVo;
import org.dromara.domain.bo.EmeEmeSdsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急危化品库Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeSdsService {

    /**
     * 查询应急危化品库
     *
     * @param id 主键
     * @return 应急危化品库
     */
    EmeEmeSdsVo queryById(Long id);

    /**
     * 分页查询应急危化品库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急危化品库分页列表
     */
    TableDataInfo<EmeEmeSdsVo> queryPageList(EmeEmeSdsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急危化品库列表
     *
     * @param bo 查询条件
     * @return 应急危化品库列表
     */
    List<EmeEmeSdsVo> queryList(EmeEmeSdsBo bo);

    /**
     * 新增应急危化品库
     *
     * @param bo 应急危化品库
     * @return 是否新增成功
     */
    Long insertByBo(EmeEmeSdsBo bo);

    /**
     * 修改应急危化品库
     *
     * @param bo 应急危化品库
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeSdsBo bo);

    /**
     * 校验并批量删除应急危化品库信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
