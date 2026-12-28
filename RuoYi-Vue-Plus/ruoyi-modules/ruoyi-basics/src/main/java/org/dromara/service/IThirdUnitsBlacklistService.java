package org.dromara.service;

import org.dromara.domain.vo.ThirdUnitsBlacklistVo;
import org.dromara.domain.bo.ThirdUnitsBlacklistBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 黑名单管理Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IThirdUnitsBlacklistService {

    /**
     * 查询黑名单管理
     *
     * @param id 主键
     * @return 黑名单管理
     */
    ThirdUnitsBlacklistVo queryById(Long id);

    /**
     * 分页查询黑名单管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 黑名单管理分页列表
     */
    TableDataInfo<ThirdUnitsBlacklistVo> queryPageList(ThirdUnitsBlacklistBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的黑名单管理列表
     *
     * @param bo 查询条件
     * @return 黑名单管理列表
     */
    List<ThirdUnitsBlacklistVo> queryList(ThirdUnitsBlacklistBo bo);

    /**
     * 新增黑名单管理
     *
     * @param bo 黑名单管理
     * @return 是否新增成功
     */
    Boolean insertByBo(ThirdUnitsBlacklistBo bo);

    /**
     * 修改黑名单管理
     *
     * @param bo 黑名单管理
     * @return 是否修改成功
     */
    Boolean updateByBo(ThirdUnitsBlacklistBo bo);

    /**
     * 校验并批量删除黑名单管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
