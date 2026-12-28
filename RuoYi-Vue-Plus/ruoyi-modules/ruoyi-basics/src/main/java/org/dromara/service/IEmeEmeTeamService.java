package org.dromara.service;

import org.dromara.domain.vo.EmeEmeTeamVo;
import org.dromara.domain.bo.EmeEmeTeamBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 应急救援队伍Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeTeamService {

    /**
     * 查询应急救援队伍
     *
     * @param id 主键
     * @return 应急救援队伍
     */
    EmeEmeTeamVo queryById(Long id);

    /**
     * 分页查询应急救援队伍列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急救援队伍分页列表
     */
    TableDataInfo<EmeEmeTeamVo> queryPageList(EmeEmeTeamBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的应急救援队伍列表
     *
     * @param bo 查询条件
     * @return 应急救援队伍列表
     */
    List<EmeEmeTeamVo> queryList(EmeEmeTeamBo bo);

    /**
     * 新增应急救援队伍
     *
     * @param bo 应急救援队伍
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeTeamBo bo);

    /**
     * 修改应急救援队伍
     *
     * @param bo 应急救援队伍
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeTeamBo bo);

    /**
     * 校验并批量删除应急救援队伍信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
