package org.dromara.service;

import org.dromara.domain.vo.UtilitiesInstrumentDataVo;
import org.dromara.domain.bo.UtilitiesInstrumentDataBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公用工程数据在线检测Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IUtilitiesInstrumentDataService {

    /**
     * 查询公用工程数据在线检测
     *
     * @param id 主键
     * @return 公用工程数据在线检测
     */
    UtilitiesInstrumentDataVo queryById(Long id);

    /**
     * 分页查询公用工程数据在线检测列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程数据在线检测分页列表
     */
    TableDataInfo<UtilitiesInstrumentDataVo> queryPageList(UtilitiesInstrumentDataBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公用工程数据在线检测列表
     *
     * @param bo 查询条件
     * @return 公用工程数据在线检测列表
     */
    List<UtilitiesInstrumentDataVo> queryList(UtilitiesInstrumentDataBo bo);

    /**
     * 新增公用工程数据在线检测
     *
     * @param bo 公用工程数据在线检测
     * @return 是否新增成功
     */
    Boolean insertByBo(UtilitiesInstrumentDataBo bo);

    /**
     * 修改公用工程数据在线检测
     *
     * @param bo 公用工程数据在线检测
     * @return 是否修改成功
     */
    Boolean updateByBo(UtilitiesInstrumentDataBo bo);

    /**
     * 校验并批量删除公用工程数据在线检测信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
