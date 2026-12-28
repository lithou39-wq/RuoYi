package org.dromara.service;

import org.dromara.domain.vo.BaseLoadingPlatformVo;
import org.dromara.domain.bo.BaseLoadingPlatformBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 装卸台信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
public interface IBaseLoadingPlatformService {

    /**
     * 查询装卸台信息
     *
     * @param id 主键
     * @return 装卸台信息
     */
    BaseLoadingPlatformVo queryById(Long id);

    /**
     * 分页查询装卸台信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装卸台信息分页列表
     */
    TableDataInfo<BaseLoadingPlatformVo> queryPageList(BaseLoadingPlatformBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的装卸台信息列表
     *
     * @param bo 查询条件
     * @return 装卸台信息列表
     */
    List<BaseLoadingPlatformVo> queryList(BaseLoadingPlatformBo bo);

    /**
     * 新增装卸台信息
     *
     * @param bo 装卸台信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseLoadingPlatformBo bo);

    /**
     * 修改装卸台信息
     *
     * @param bo 装卸台信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseLoadingPlatformBo bo);

    /**
     * 校验并批量删除装卸台信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
