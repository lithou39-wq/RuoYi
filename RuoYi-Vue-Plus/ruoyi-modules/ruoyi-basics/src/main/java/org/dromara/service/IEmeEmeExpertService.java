package org.dromara.service;

import org.dromara.domain.vo.EmeEmeExpertVo;
import org.dromara.domain.bo.EmeEmeExpertBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急专家Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeExpertService {

    /**
     * 查询应急专家
     *
     * @param id 主键
     * @return 应急专家
     */
    EmeEmeExpertVo queryById(Long id);

    /**
     * 分页查询应急专家列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急专家分页列表
     */
    TableDataInfo<EmeEmeExpertVo> queryPageList(EmeEmeExpertBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急专家列表
     *
     * @param bo 查询条件
     * @return 应急专家列表
     */
    List<EmeEmeExpertVo> queryList(EmeEmeExpertBo bo);

    /**
     * 新增应急专家
     *
     * @param bo 应急专家
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeExpertBo bo);

    /**
     * 修改应急专家
     *
     * @param bo 应急专家
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeExpertBo bo);

    /**
     * 校验并批量删除应急专家信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
