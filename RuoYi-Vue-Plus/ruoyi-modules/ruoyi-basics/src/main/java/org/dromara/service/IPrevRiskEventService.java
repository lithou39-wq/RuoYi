package org.dromara.service;

import org.dromara.domain.vo.PrevRiskEventVo;
import org.dromara.domain.bo.PrevRiskEventBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风险事件信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
public interface IPrevRiskEventService {

    /**
     * 查询风险事件信息
     *
     * @param id 主键
     * @return 风险事件信息
     */
    PrevRiskEventVo queryById(Long id);

    /**
     * 分页查询风险事件信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险事件信息分页列表
     */
    TableDataInfo<PrevRiskEventVo> queryPageList(PrevRiskEventBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风险事件信息列表
     *
     * @param bo 查询条件
     * @return 风险事件信息列表
     */
    List<PrevRiskEventVo> queryList(PrevRiskEventBo bo);

    /**
     * 新增风险事件信息
     *
     * @param bo 风险事件信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskEventBo bo);

    /**
     * 修改风险事件信息
     *
     * @param bo 风险事件信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskEventBo bo);

    /**
     * 校验并批量删除风险事件信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevRiskEventVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevRiskEventVo vo);
}
