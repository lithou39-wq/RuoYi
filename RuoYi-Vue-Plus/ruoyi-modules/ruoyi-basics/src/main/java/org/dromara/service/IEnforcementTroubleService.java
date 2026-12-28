package org.dromara.service;

import org.dromara.domain.vo.EnforcementTroubleVo;
import org.dromara.domain.bo.EnforcementTroubleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 执法检查隐患Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IEnforcementTroubleService {

    /**
     * 查询执法检查隐患
     *
     * @param id 主键
     * @return 执法检查隐患
     */
    EnforcementTroubleVo queryById(Long id);

    /**
     * 分页查询执法检查隐患列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查隐患分页列表
     */
    TableDataInfo<EnforcementTroubleVo> queryPageList(EnforcementTroubleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的执法检查隐患列表
     *
     * @param bo 查询条件
     * @return 执法检查隐患列表
     */
    List<EnforcementTroubleVo> queryList(EnforcementTroubleBo bo);

    /**
     * 新增执法检查隐患
     *
     * @param bo 执法检查隐患
     * @return 是否新增成功
     */
    Boolean insertByBo(EnforcementTroubleBo bo);

    /**
     * 修改执法检查隐患
     *
     * @param bo 执法检查隐患
     * @return 是否修改成功
     */
    Boolean updateByBo(EnforcementTroubleBo bo);

    /**
     * 校验并批量删除执法检查隐患信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
