package org.dromara.service;

import org.dromara.domain.vo.PrevDangerInvestigationVo;
import org.dromara.domain.bo.PrevDangerInvestigationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 隐患信息数据Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
public interface IPrevDangerInvestigationService {

    /**
     * 查询隐患信息数据
     *
     * @param id 主键
     * @return 隐患信息数据
     */
    PrevDangerInvestigationVo queryById(Long id);

    /**
     * 分页查询隐患信息数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 隐患信息数据分页列表
     */
    TableDataInfo<PrevDangerInvestigationVo> queryPageList(PrevDangerInvestigationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的隐患信息数据列表
     *
     * @param bo 查询条件
     * @return 隐患信息数据列表
     */
    List<PrevDangerInvestigationVo> queryList(PrevDangerInvestigationBo bo);

    /**
     * 新增隐患信息数据
     *
     * @param bo 隐患信息数据
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevDangerInvestigationBo bo);

    /**
     * 修改隐患信息数据
     *
     * @param bo 隐患信息数据
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevDangerInvestigationBo bo);

    /**
     * 校验并批量删除隐患信息数据信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevDangerInvestigationVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevDangerInvestigationVo vo);
}
