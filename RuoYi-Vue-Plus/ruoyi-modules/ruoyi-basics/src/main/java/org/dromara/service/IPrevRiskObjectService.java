package org.dromara.service;

import org.dromara.domain.vo.PrevRiskObjectVo;
import org.dromara.domain.bo.PrevRiskObjectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风险分析对象Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IPrevRiskObjectService {

    /**
     * 查询风险分析对象
     *
     * @param id 主键
     * @return 风险分析对象
     */
    PrevRiskObjectVo queryById(Long id);

    /**
     * 分页查询风险分析对象列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险分析对象分页列表
     */
    TableDataInfo<PrevRiskObjectVo> queryPageList(PrevRiskObjectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风险分析对象列表
     *
     * @param bo 查询条件
     * @return 风险分析对象列表
     */
    List<PrevRiskObjectVo> queryList(PrevRiskObjectBo bo);

    /**
     * 新增风险分析对象
     *
     * @param bo 风险分析对象
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskObjectBo bo);

    /**
     * 修改风险分析对象
     *
     * @param bo 风险分析对象
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskObjectBo bo);

    /**
     * 校验并批量删除风险分析对象信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevRiskObjectVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevRiskObjectVo vo);
}
