package org.dromara.service;

import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.bo.BaseDangerBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 重大危险源信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
public interface IBaseDangerService {

    /**
     * 查询重大危险源信息
     *
     * @param id 主键
     * @return 重大危险源信息
     */
    BaseDangerVo queryById(Long id);

    /**
     * 分页查询重大危险源信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源信息分页列表
     */
    TableDataInfo<BaseDangerVo> queryPageList(BaseDangerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的重大危险源信息列表
     *
     * @param bo 查询条件
     * @return 重大危险源信息列表
     */
    List<BaseDangerVo> queryList(BaseDangerBo bo);

    /**
     * 新增重大危险源信息
     *
     * @param bo 重大危险源信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDangerBo bo);

    /**
     * 修改重大危险源信息
     *
     * @param bo 重大危险源信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDangerBo bo);

    /**
     * 校验并批量删除重大危险源信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
