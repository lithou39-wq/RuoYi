package org.dromara.service;

import org.dromara.domain.vo.EmeEmeShelterVo;
import org.dromara.domain.bo.EmeEmeShelterBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急避难场所Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeShelterService {

    /**
     * 查询应急避难场所
     *
     * @param id 主键
     * @return 应急避难场所
     */
    EmeEmeShelterVo queryById(Long id);

    /**
     * 分页查询应急避难场所列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急避难场所分页列表
     */
    TableDataInfo<EmeEmeShelterVo> queryPageList(EmeEmeShelterBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急避难场所列表
     *
     * @param bo 查询条件
     * @return 应急避难场所列表
     */
    List<EmeEmeShelterVo> queryList(EmeEmeShelterBo bo);

    /**
     * 新增应急避难场所
     *
     * @param bo 应急避难场所
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeShelterBo bo);

    /**
     * 修改应急避难场所
     *
     * @param bo 应急避难场所
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeShelterBo bo);

    /**
     * 校验并批量删除应急避难场所信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
