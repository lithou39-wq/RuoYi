package org.dromara.service;

import org.dromara.domain.vo.BaseSensorVo;
import org.dromara.domain.bo.BaseSensorBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 传感器基础Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
public interface IBaseSensorService {

    /**
     * 查询传感器基础
     *
     * @param id 主键
     * @return 传感器基础
     */
    BaseSensorVo queryById(Long id);

    /**
     * 分页查询传感器基础列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 传感器基础分页列表
     */
    TableDataInfo<BaseSensorVo> queryPageList(BaseSensorBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的传感器基础列表
     *
     * @param bo 查询条件
     * @return 传感器基础列表
     */
    List<BaseSensorVo> queryList(BaseSensorBo bo);

    /**
     * 新增传感器基础
     *
     * @param bo 传感器基础
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseSensorBo bo);

    /**
     * 修改传感器基础
     *
     * @param bo 传感器基础
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseSensorBo bo);

    /**
     * 校验并批量删除传感器基础信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
