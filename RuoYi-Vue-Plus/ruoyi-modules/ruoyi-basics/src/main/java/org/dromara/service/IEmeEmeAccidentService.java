package org.dromara.service;

import org.dromara.domain.vo.EmeEmeAccidentVo;
import org.dromara.domain.bo.EmeEmeAccidentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 事故事件信息Service接口
 *
 * @author Lion Li
 * @date 2026-04-28
 */
public interface IEmeEmeAccidentService {

    /**
     * 查询事故事件信息
     *
     * @param id 主键
     * @return 事故事件信息
     */
    EmeEmeAccidentVo queryById(Long id);

    /**
     * 分页查询事故事件信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 事故事件信息分页列表
     */
    TableDataInfo<EmeEmeAccidentVo> queryPageList(EmeEmeAccidentBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的事故事件信息列表
     *
     * @param bo 查询条件
     * @return 事故事件信息列表
     */
    List<EmeEmeAccidentVo> queryList(EmeEmeAccidentBo bo);

    /**
     * 新增事故事件信息
     *
     * @param bo 事故事件信息
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeAccidentBo bo);

    /**
     * 修改事故事件信息
     *
     * @param bo 事故事件信息
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeAccidentBo bo);

    /**
     * 校验并批量删除事故事件信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
