package org.dromara.service;

import org.dromara.domain.vo.PrevPromiseCardVo;
import org.dromara.domain.bo.PrevPromiseCardBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三卡信息-承诺卡Service接口
 *
 * @author Lion Li
 * @date 2026-05-05
 */
public interface IPrevPromiseCardService {

    /**
     * 查询三卡信息-承诺卡
     *
     * @param id 主键
     * @return 三卡信息-承诺卡
     */
    PrevPromiseCardVo queryById(Long id);

    /**
     * 分页查询三卡信息-承诺卡列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三卡信息-承诺卡分页列表
     */
    TableDataInfo<PrevPromiseCardVo> queryPageList(PrevPromiseCardBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三卡信息-承诺卡列表
     *
     * @param bo 查询条件
     * @return 三卡信息-承诺卡列表
     */
    List<PrevPromiseCardVo> queryList(PrevPromiseCardBo bo);

    /**
     * 新增三卡信息-承诺卡
     *
     * @param bo 三卡信息-承诺卡
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevPromiseCardBo bo);

    /**
     * 修改三卡信息-承诺卡
     *
     * @param bo 三卡信息-承诺卡
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevPromiseCardBo bo);

    /**
     * 校验并批量删除三卡信息-承诺卡信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
