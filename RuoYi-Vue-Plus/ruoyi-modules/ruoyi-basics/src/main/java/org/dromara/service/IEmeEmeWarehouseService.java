package org.dromara.service;

import org.dromara.domain.vo.EmeEmeWarehouseVo;
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急物资仓库Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeWarehouseService {

    /**
     * 查询应急物资仓库
     *
     * @param id 主键
     * @return 应急物资仓库
     */
    EmeEmeWarehouseVo queryById(Long id);

    /**
     * 分页查询应急物资仓库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急物资仓库分页列表
     */
    TableDataInfo<EmeEmeWarehouseVo> queryPageList(EmeEmeWarehouseBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急物资仓库列表
     *
     * @param bo 查询条件
     * @return 应急物资仓库列表
     */
    List<EmeEmeWarehouseVo> queryList(EmeEmeWarehouseBo bo);

    /**
     * 新增应急物资仓库
     *
     * @param bo 应急物资仓库
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeWarehouseBo bo);

    /**
     * 修改应急物资仓库
     *
     * @param bo 应急物资仓库
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeWarehouseBo bo);

    /**
     * 校验并批量删除应急物资仓库信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
