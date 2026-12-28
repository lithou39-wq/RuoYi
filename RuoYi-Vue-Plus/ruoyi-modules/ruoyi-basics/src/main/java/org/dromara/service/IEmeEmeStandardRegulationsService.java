package org.dromara.service;

import org.dromara.domain.vo.EmeEmeStandardRegulationsVo;
import org.dromara.domain.bo.EmeEmeStandardRegulationsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 规章制度Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeStandardRegulationsService {

    /**
     * 查询规章制度
     *
     * @param id 主键
     * @return 规章制度
     */
    EmeEmeStandardRegulationsVo queryById(Long id);

    /**
     * 分页查询规章制度列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 规章制度分页列表
     */
    TableDataInfo<EmeEmeStandardRegulationsVo> queryPageList(EmeEmeStandardRegulationsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的规章制度列表
     *
     * @param bo 查询条件
     * @return 规章制度列表
     */
    List<EmeEmeStandardRegulationsVo> queryList(EmeEmeStandardRegulationsBo bo);

    /**
     * 新增规章制度
     *
     * @param bo 规章制度
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeStandardRegulationsBo bo);

    /**
     * 修改规章制度
     *
     * @param bo 规章制度
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeStandardRegulationsBo bo);

    /**
     * 校验并批量删除规章制度信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
