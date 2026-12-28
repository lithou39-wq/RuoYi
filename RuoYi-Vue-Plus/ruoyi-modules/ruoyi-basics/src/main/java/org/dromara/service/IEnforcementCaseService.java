package org.dromara.service;

import org.dromara.domain.vo.EnforcementCaseVo;
import org.dromara.domain.bo.EnforcementCaseBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 执法案件管理Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IEnforcementCaseService {

    /**
     * 查询执法案件管理
     *
     * @param id 主键
     * @return 执法案件管理
     */
    EnforcementCaseVo queryById(Long id);

    /**
     * 分页查询执法案件管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法案件管理分页列表
     */
    TableDataInfo<EnforcementCaseVo> queryPageList(EnforcementCaseBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的执法案件管理列表
     *
     * @param bo 查询条件
     * @return 执法案件管理列表
     */
    List<EnforcementCaseVo> queryList(EnforcementCaseBo bo);

    /**
     * 新增执法案件管理
     *
     * @param bo 执法案件管理
     * @return 是否新增成功
     */
    Boolean insertByBo(EnforcementCaseBo bo);

    /**
     * 修改执法案件管理
     *
     * @param bo 执法案件管理
     * @return 是否修改成功
     */
    Boolean updateByBo(EnforcementCaseBo bo);

    /**
     * 校验并批量删除执法案件管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
