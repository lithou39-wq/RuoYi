package org.dromara.service;

import org.dromara.domain.vo.EmeEmeSdsFeatureInfoRelVo;
import org.dromara.domain.bo.EmeEmeSdsFeatureInfoRelBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 危化品特性信息Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeSdsFeatureInfoRelService {

    /**
     * 查询危化品特性信息
     *
     * @param id 主键
     * @return 危化品特性信息
     */
    EmeEmeSdsFeatureInfoRelVo queryById(Long id);

    /**
     * 分页查询危化品特性信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 危化品特性信息分页列表
     */
    TableDataInfo<EmeEmeSdsFeatureInfoRelVo> queryPageList(EmeEmeSdsFeatureInfoRelBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的危化品特性信息列表
     *
     * @param bo 查询条件
     * @return 危化品特性信息列表
     */
    List<EmeEmeSdsFeatureInfoRelVo> queryList(EmeEmeSdsFeatureInfoRelBo bo);

    /**
     * 新增危化品特性信息
     *
     * @param bo 危化品特性信息
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeSdsFeatureInfoRelBo bo);

    /**
     * 修改危化品特性信息
     *
     * @param bo 危化品特性信息
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeSdsFeatureInfoRelBo bo);

    /**
     * 校验并批量删除危化品特性信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
