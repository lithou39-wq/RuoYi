package org.dromara.service;

import org.dromara.domain.vo.PrevKnowCardVo;
import org.dromara.domain.bo.PrevKnowCardBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三卡信息-应知卡Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IPrevKnowCardService {

    /**
     * 查询三卡信息-应知卡
     *
     * @param id 主键
     * @return 三卡信息-应知卡
     */
    PrevKnowCardVo queryById(Long id);

    /**
     * 分页查询三卡信息-应知卡列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三卡信息-应知卡分页列表
     */
    TableDataInfo<PrevKnowCardVo> queryPageList(PrevKnowCardBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三卡信息-应知卡列表
     *
     * @param bo 查询条件
     * @return 三卡信息-应知卡列表
     */
    List<PrevKnowCardVo> queryList(PrevKnowCardBo bo);

    /**
     * 新增三卡信息-应知卡
     *
     * @param bo 三卡信息-应知卡
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevKnowCardBo bo);

    /**
     * 修改三卡信息-应知卡
     *
     * @param bo 三卡信息-应知卡
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevKnowCardBo bo);

    /**
     * 校验并批量删除三卡信息-应知卡信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
