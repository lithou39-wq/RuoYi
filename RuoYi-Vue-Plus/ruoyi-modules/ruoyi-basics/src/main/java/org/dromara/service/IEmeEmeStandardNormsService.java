package org.dromara.service;

import org.dromara.domain.vo.EmeEmeStandardNormsVo;
import org.dromara.domain.bo.EmeEmeStandardNormsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 标准规范Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeStandardNormsService {

    /**
     * 查询标准规范
     *
     * @param id 主键
     * @return 标准规范
     */
    EmeEmeStandardNormsVo queryById(Long id);

    /**
     * 分页查询标准规范列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 标准规范分页列表
     */
    TableDataInfo<EmeEmeStandardNormsVo> queryPageList(EmeEmeStandardNormsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的标准规范列表
     *
     * @param bo 查询条件
     * @return 标准规范列表
     */
    List<EmeEmeStandardNormsVo> queryList(EmeEmeStandardNormsBo bo);

    /**
     * 新增标准规范
     *
     * @param bo 标准规范
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeStandardNormsBo bo);

    /**
     * 修改标准规范
     *
     * @param bo 标准规范
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeStandardNormsBo bo);

    /**
     * 校验并批量删除标准规范信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
