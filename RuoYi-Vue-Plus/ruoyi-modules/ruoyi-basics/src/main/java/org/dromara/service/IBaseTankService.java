package org.dromara.service;

import org.dromara.domain.vo.BaseTankVo;
import org.dromara.domain.bo.BaseTankBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 储罐Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
public interface IBaseTankService {

    /**
     * 查询储罐
     *
     * @param id 主键
     * @return 储罐
     */
    BaseTankVo queryById(Long id);

    /**
     * 分页查询储罐列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 储罐分页列表
     */
    TableDataInfo<BaseTankVo> queryPageList(BaseTankBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的储罐列表
     *
     * @param bo 查询条件
     * @return 储罐列表
     */
    List<BaseTankVo> queryList(BaseTankBo bo);

    /**
     * 新增储罐
     *
     * @param bo 储罐
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseTankBo bo);

    /**
     * 修改储罐
     *
     * @param bo 储罐
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseTankBo bo);

    /**
     * 校验并批量删除储罐信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
