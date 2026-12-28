package org.dromara.service;

import org.dromara.domain.vo.PrevRiskEventMeasuresVo;
import org.dromara.domain.bo.PrevRiskEventMeasuresBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风险管控措施数据Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
public interface IPrevRiskEventMeasuresService {

    /**
     * 查询风险管控措施数据
     *
     * @param id 主键
     * @return 风险管控措施数据
     */
    PrevRiskEventMeasuresVo queryById(Long id);

    /**
     * 分页查询风险管控措施数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险管控措施数据分页列表
     */
    TableDataInfo<PrevRiskEventMeasuresVo> queryPageList(PrevRiskEventMeasuresBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风险管控措施数据列表
     *
     * @param bo 查询条件
     * @return 风险管控措施数据列表
     */
    List<PrevRiskEventMeasuresVo> queryList(PrevRiskEventMeasuresBo bo);

    /**
     * 新增风险管控措施数据
     *
     * @param bo 风险管控措施数据
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskEventMeasuresBo bo);

    /**
     * 修改风险管控措施数据
     *
     * @param bo 风险管控措施数据
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskEventMeasuresBo bo);

    /**
     * 校验并批量删除风险管控措施数据信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevRiskEventMeasuresVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevRiskEventMeasuresVo vo);
}
