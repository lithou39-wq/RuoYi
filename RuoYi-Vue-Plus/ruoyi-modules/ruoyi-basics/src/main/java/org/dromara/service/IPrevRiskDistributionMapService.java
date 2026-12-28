package org.dromara.service;

import org.dromara.domain.vo.PrevRiskDistributionMapVo;
import org.dromara.domain.bo.PrevRiskDistributionMapBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风险分布图Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
public interface IPrevRiskDistributionMapService {

    /**
     * 查询风险分布图
     *
     * @param id 主键
     * @return 风险分布图
     */
    PrevRiskDistributionMapVo queryById(Long id);

    /**
     * 分页查询风险分布图列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险分布图分页列表
     */
    TableDataInfo<PrevRiskDistributionMapVo> queryPageList(PrevRiskDistributionMapBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风险分布图列表
     *
     * @param bo 查询条件
     * @return 风险分布图列表
     */
    List<PrevRiskDistributionMapVo> queryList(PrevRiskDistributionMapBo bo);

    /**
     * 新增风险分布图
     *
     * @param bo 风险分布图
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskDistributionMapBo bo);

    /**
     * 修改风险分布图
     *
     * @param bo 风险分布图
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskDistributionMapBo bo);

    /**
     * 校验并批量删除风险分布图信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
