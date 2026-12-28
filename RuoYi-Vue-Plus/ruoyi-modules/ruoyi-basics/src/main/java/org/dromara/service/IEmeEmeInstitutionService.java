package org.dromara.service;

import org.dromara.domain.vo.EmeEmeInstitutionVo;
import org.dromara.domain.bo.EmeEmeInstitutionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急机构Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeInstitutionService {

    /**
     * 查询应急机构
     *
     * @param id 主键
     * @return 应急机构
     */
    EmeEmeInstitutionVo queryById(Long id);

    /**
     * 分页查询应急机构列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急机构分页列表
     */
    TableDataInfo<EmeEmeInstitutionVo> queryPageList(EmeEmeInstitutionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急机构列表
     *
     * @param bo 查询条件
     * @return 应急机构列表
     */
    List<EmeEmeInstitutionVo> queryList(EmeEmeInstitutionBo bo);

    /**
     * 新增应急机构
     *
     * @param bo 应急机构
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeInstitutionBo bo);

    /**
     * 修改应急机构
     *
     * @param bo 应急机构
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeInstitutionBo bo);

    /**
     * 校验并批量删除应急机构信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
