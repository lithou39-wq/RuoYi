package org.dromara.service;

import org.dromara.domain.vo.ClosedCarBlackVo;
import org.dromara.domain.bo.ClosedCarBlackBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 车辆黑名单信息Service接口
 *
 * @author Lion Li
 * @date 2026-06-23
 */
public interface IClosedCarBlackService {

    /**
     * 查询车辆黑名单信息
     *
     * @param id 主键
     * @return 车辆黑名单信息
     */
    ClosedCarBlackVo queryById(Long id);

    /**
     * 分页查询车辆黑名单信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 车辆黑名单信息分页列表
     */
    TableDataInfo<ClosedCarBlackVo> queryPageList(ClosedCarBlackBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的车辆黑名单信息列表
     *
     * @param bo 查询条件
     * @return 车辆黑名单信息列表
     */
    List<ClosedCarBlackVo> queryList(ClosedCarBlackBo bo);

    /**
     * 新增车辆黑名单信息
     *
     * @param bo 车辆黑名单信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ClosedCarBlackBo bo);

    /**
     * 修改车辆黑名单信息
     *
     * @param bo 车辆黑名单信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ClosedCarBlackBo bo);

    /**
     * 校验并批量删除车辆黑名单信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
