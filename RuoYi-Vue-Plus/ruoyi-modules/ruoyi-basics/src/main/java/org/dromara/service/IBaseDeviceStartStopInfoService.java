package org.dromara.service;

import org.dromara.domain.vo.BaseDeviceStartStopInfoVo;
import org.dromara.domain.bo.BaseDeviceStartStopInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 装置开停车管理Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IBaseDeviceStartStopInfoService {

    /**
     * 查询装置开停车管理
     *
     * @param id 主键
     * @return 装置开停车管理
     */
    BaseDeviceStartStopInfoVo queryById(Long id);

    /**
     * 分页查询装置开停车管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装置开停车管理分页列表
     */
    TableDataInfo<BaseDeviceStartStopInfoVo> queryPageList(BaseDeviceStartStopInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的装置开停车管理列表
     *
     * @param bo 查询条件
     * @return 装置开停车管理列表
     */
    List<BaseDeviceStartStopInfoVo> queryList(BaseDeviceStartStopInfoBo bo);

    /**
     * 新增装置开停车管理
     *
     * @param bo 装置开停车管理
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDeviceStartStopInfoBo bo);

    /**
     * 修改装置开停车管理
     *
     * @param bo 装置开停车管理
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDeviceStartStopInfoBo bo);

    /**
     * 校验并批量删除装置开停车管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
