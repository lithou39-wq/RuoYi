package org.dromara.service;

import org.dromara.domain.vo.BaseDutyPersonVo;
import org.dromara.domain.bo.BaseDutyPersonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 值班人员Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IBaseDutyPersonService {

    /**
     * 查询值班人员
     *
     * @param id 主键
     * @return 值班人员
     */
    BaseDutyPersonVo queryById(Long id);

    /**
     * 分页查询值班人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班人员分页列表
     */
    TableDataInfo<BaseDutyPersonVo> queryPageList(BaseDutyPersonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的值班人员列表
     *
     * @param bo 查询条件
     * @return 值班人员列表
     */
    List<BaseDutyPersonVo> queryList(BaseDutyPersonBo bo);

    /**
     * 新增值班人员
     *
     * @param bo 值班人员
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDutyPersonBo bo);

    /**
     * 修改值班人员
     *
     * @param bo 值班人员
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDutyPersonBo bo);

    /**
     * 校验并批量删除值班人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
