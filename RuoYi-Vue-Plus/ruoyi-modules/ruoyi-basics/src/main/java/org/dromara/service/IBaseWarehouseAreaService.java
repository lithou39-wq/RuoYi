package org.dromara.service;

import org.dromara.domain.vo.BaseWarehouseAreaVo;
import org.dromara.domain.bo.BaseWarehouseAreaBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 库区Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
public interface IBaseWarehouseAreaService {

    /**
     * 查询库区
     *
     * @param id 主键
     * @return 库区
     */
    BaseWarehouseAreaVo queryById(Long id);

    /**
     * 分页查询库区列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 库区分页列表
     */
    TableDataInfo<BaseWarehouseAreaVo> queryPageList(BaseWarehouseAreaBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的库区列表
     *
     * @param bo 查询条件
     * @return 库区列表
     */
    List<BaseWarehouseAreaVo> queryList(BaseWarehouseAreaBo bo);

    /**
     * 新增库区
     *
     * @param bo 库区
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseWarehouseAreaBo bo);

    /**
     * 修改库区
     *
     * @param bo 库区
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseWarehouseAreaBo bo);

    /**
     * 校验并批量删除库区信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
