package org.dromara.service;

import org.dromara.domain.vo.EmeEmePlanInfoVo;
import org.dromara.domain.bo.EmeEmePlanInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急预案管理Service接口
 *
 * @author Lion Li
 * @date 2026-04-27
 */
public interface IEmeEmePlanInfoService {

    /**
     * 查询应急预案管理
     *
     * @param id 主键
     * @return 应急预案管理
     */
    EmeEmePlanInfoVo queryById(Long id);

    /**
     * 分页查询应急预案管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急预案管理分页列表
     */
    TableDataInfo<EmeEmePlanInfoVo> queryPageList(EmeEmePlanInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急预案管理列表
     *
     * @param bo 查询条件
     * @return 应急预案管理列表
     */
    List<EmeEmePlanInfoVo> queryList(EmeEmePlanInfoBo bo);

    /**
     * 新增应急预案管理
     *
     * @param bo 应急预案管理
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmePlanInfoBo bo);

    /**
     * 修改应急预案管理
     *
     * @param bo 应急预案管理
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmePlanInfoBo bo);

    /**
     * 校验并批量删除应急预案管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
