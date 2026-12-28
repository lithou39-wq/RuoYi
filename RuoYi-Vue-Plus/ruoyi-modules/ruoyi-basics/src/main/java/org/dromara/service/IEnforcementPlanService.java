package org.dromara.service;

import org.dromara.domain.vo.EnforcementPlanVo;
import org.dromara.domain.bo.EnforcementPlanBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 执法检查计划Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IEnforcementPlanService {

    /**
     * 查询执法检查计划
     *
     * @param id 主键
     * @return 执法检查计划
     */
    EnforcementPlanVo queryById(Long id);

    /**
     * 分页查询执法检查计划列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查计划分页列表
     */
    TableDataInfo<EnforcementPlanVo> queryPageList(EnforcementPlanBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的执法检查计划列表
     *
     * @param bo 查询条件
     * @return 执法检查计划列表
     */
    List<EnforcementPlanVo> queryList(EnforcementPlanBo bo);

    /**
     * 新增执法检查计划
     *
     * @param bo 执法检查计划
     * @return 是否新增成功
     */
    Boolean insertByBo(EnforcementPlanBo bo);

    /**
     * 修改执法检查计划
     *
     * @param bo 执法检查计划
     * @return 是否修改成功
     */
    Boolean updateByBo(EnforcementPlanBo bo);

    /**
     * 校验并批量删除执法检查计划信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
