package org.dromara.service;

import org.dromara.domain.vo.EmeEmeDrillProcessVo;
import org.dromara.domain.bo.EmeEmeDrillProcessBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急演练实施过程记录信息Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IEmeEmeDrillProcessService {

    /**
     * 查询应急演练实施过程记录信息
     *
     * @param id 主键
     * @return 应急演练实施过程记录信息
     */
    EmeEmeDrillProcessVo queryById(Long id);

    /**
     * 分页查询应急演练实施过程记录信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急演练实施过程记录信息分页列表
     */
    TableDataInfo<EmeEmeDrillProcessVo> queryPageList(EmeEmeDrillProcessBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急演练实施过程记录信息列表
     *
     * @param bo 查询条件
     * @return 应急演练实施过程记录信息列表
     */
    List<EmeEmeDrillProcessVo> queryList(EmeEmeDrillProcessBo bo);

    /**
     * 新增应急演练实施过程记录信息
     *
     * @param bo 应急演练实施过程记录信息
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeDrillProcessBo bo);

    /**
     * 修改应急演练实施过程记录信息
     *
     * @param bo 应急演练实施过程记录信息
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeDrillProcessBo bo);

    /**
     * 校验并批量删除应急演练实施过程记录信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
