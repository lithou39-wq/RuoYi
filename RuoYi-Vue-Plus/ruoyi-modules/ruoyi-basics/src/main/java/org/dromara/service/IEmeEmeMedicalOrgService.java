package org.dromara.service;

import org.dromara.domain.vo.EmeEmeMedicalOrgVo;
import org.dromara.domain.bo.EmeEmeMedicalOrgBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 医疗机构资源Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeMedicalOrgService {

    /**
     * 查询医疗机构资源
     *
     * @param id 主键
     * @return 医疗机构资源
     */
    EmeEmeMedicalOrgVo queryById(Long id);

    /**
     * 分页查询医疗机构资源列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 医疗机构资源分页列表
     */
    TableDataInfo<EmeEmeMedicalOrgVo> queryPageList(EmeEmeMedicalOrgBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的医疗机构资源列表
     *
     * @param bo 查询条件
     * @return 医疗机构资源列表
     */
    List<EmeEmeMedicalOrgVo> queryList(EmeEmeMedicalOrgBo bo);

    /**
     * 新增医疗机构资源
     *
     * @param bo 医疗机构资源
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeMedicalOrgBo bo);

    /**
     * 修改医疗机构资源
     *
     * @param bo 医疗机构资源
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeMedicalOrgBo bo);

    /**
     * 校验并批量删除医疗机构资源信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
