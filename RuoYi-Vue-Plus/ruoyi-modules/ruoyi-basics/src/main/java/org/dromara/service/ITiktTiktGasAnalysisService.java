package org.dromara.service;

import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 气体分析数据Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface ITiktTiktGasAnalysisService {

    /**
     * 查询气体分析数据
     *
     * @param id 主键
     * @return 气体分析数据
     */
    TiktTiktGasAnalysisVo queryById(Long id);

    /**
     * 分页查询气体分析数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 气体分析数据分页列表
     */
    TableDataInfo<TiktTiktGasAnalysisVo> queryPageList(TiktTiktGasAnalysisBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的气体分析数据列表
     *
     * @param bo 查询条件
     * @return 气体分析数据列表
     */
    List<TiktTiktGasAnalysisVo> queryList(TiktTiktGasAnalysisBo bo);

    /**
     * 新增气体分析数据
     *
     * @param bo 气体分析数据
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTiktGasAnalysisBo bo);

    /**
     * 修改气体分析数据
     *
     * @param bo 气体分析数据
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTiktGasAnalysisBo bo);

    /**
     * 校验并批量删除气体分析数据信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean batchAdd(List<TiktTiktGasAnalysisBo> bo);
}
