package org.dromara.service;

import org.dromara.domain.vo.EmeEmeStandardLawsVo;
import org.dromara.domain.bo.EmeEmeStandardLawsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 法律法规Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeStandardLawsService {

    /**
     * 查询法律法规
     *
     * @param id 主键
     * @return 法律法规
     */
    EmeEmeStandardLawsVo queryById(Long id);

    /**
     * 分页查询法律法规列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 法律法规分页列表
     */
    TableDataInfo<EmeEmeStandardLawsVo> queryPageList(EmeEmeStandardLawsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的法律法规列表
     *
     * @param bo 查询条件
     * @return 法律法规列表
     */
    List<EmeEmeStandardLawsVo> queryList(EmeEmeStandardLawsBo bo);

    /**
     * 新增法律法规
     *
     * @param bo 法律法规
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeStandardLawsBo bo);

    /**
     * 修改法律法规
     *
     * @param bo 法律法规
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeStandardLawsBo bo);

    /**
     * 校验并批量删除法律法规信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
