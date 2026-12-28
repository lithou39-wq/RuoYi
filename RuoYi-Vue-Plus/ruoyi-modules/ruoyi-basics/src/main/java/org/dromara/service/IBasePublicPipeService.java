package org.dromara.service;

import org.dromara.domain.vo.BasePublicPipeVo;
import org.dromara.domain.bo.BasePublicPipeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公共管廊基础信息Service接口
 *
 * @author Lion Li
 * @date 2026-04-28
 */
public interface IBasePublicPipeService {

    /**
     * 查询公共管廊基础信息
     *
     * @param id 主键
     * @return 公共管廊基础信息
     */
    BasePublicPipeVo queryById(Long id);

    /**
     * 分页查询公共管廊基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共管廊基础信息分页列表
     */
    TableDataInfo<BasePublicPipeVo> queryPageList(BasePublicPipeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公共管廊基础信息列表
     *
     * @param bo 查询条件
     * @return 公共管廊基础信息列表
     */
    List<BasePublicPipeVo> queryList(BasePublicPipeBo bo);

    /**
     * 新增公共管廊基础信息
     *
     * @param bo 公共管廊基础信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BasePublicPipeBo bo);

    /**
     * 修改公共管廊基础信息
     *
     * @param bo 公共管廊基础信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BasePublicPipeBo bo);

    /**
     * 校验并批量删除公共管廊基础信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
