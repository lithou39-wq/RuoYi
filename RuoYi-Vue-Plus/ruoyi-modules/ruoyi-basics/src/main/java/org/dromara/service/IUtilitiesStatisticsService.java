package org.dromara.service;

import org.dromara.domain.vo.UtilitiesStatisticsVo;
import org.dromara.domain.bo.UtilitiesStatisticsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公用工程汇总统计数据Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IUtilitiesStatisticsService {

    /**
     * 查询公用工程汇总统计数据
     *
     * @param id 主键
     * @return 公用工程汇总统计数据
     */
    UtilitiesStatisticsVo queryById(Long id);

    /**
     * 分页查询公用工程汇总统计数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程汇总统计数据分页列表
     */
    TableDataInfo<UtilitiesStatisticsVo> queryPageList(UtilitiesStatisticsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公用工程汇总统计数据列表
     *
     * @param bo 查询条件
     * @return 公用工程汇总统计数据列表
     */
    List<UtilitiesStatisticsVo> queryList(UtilitiesStatisticsBo bo);

    /**
     * 新增公用工程汇总统计数据
     *
     * @param bo 公用工程汇总统计数据
     * @return 是否新增成功
     */
    Boolean insertByBo(UtilitiesStatisticsBo bo);

    /**
     * 修改公用工程汇总统计数据
     *
     * @param bo 公用工程汇总统计数据
     * @return 是否修改成功
     */
    Boolean updateByBo(UtilitiesStatisticsBo bo);

    /**
     * 校验并批量删除公用工程汇总统计数据信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
