package org.dromara.service;

import org.dromara.domain.vo.ThreeInputTaskCheckScoreVo;
import org.dromara.domain.bo.ThreeInputTaskCheckScoreBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三录入-检查项评分细则信息Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IThreeInputTaskCheckScoreService {

    /**
     * 查询三录入-检查项评分细则信息
     *
     * @param id 主键
     * @return 三录入-检查项评分细则信息
     */
    ThreeInputTaskCheckScoreVo queryById(Long id);

    /**
     * 分页查询三录入-检查项评分细则信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三录入-检查项评分细则信息分页列表
     */
    TableDataInfo<ThreeInputTaskCheckScoreVo> queryPageList(ThreeInputTaskCheckScoreBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三录入-检查项评分细则信息列表
     *
     * @param bo 查询条件
     * @return 三录入-检查项评分细则信息列表
     */
    List<ThreeInputTaskCheckScoreVo> queryList(ThreeInputTaskCheckScoreBo bo);

    /**
     * 新增三录入-检查项评分细则信息
     *
     * @param bo 三录入-检查项评分细则信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ThreeInputTaskCheckScoreBo bo);

    /**
     * 修改三录入-检查项评分细则信息
     *
     * @param bo 三录入-检查项评分细则信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ThreeInputTaskCheckScoreBo bo);

    /**
     * 校验并批量删除三录入-检查项评分细则信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
