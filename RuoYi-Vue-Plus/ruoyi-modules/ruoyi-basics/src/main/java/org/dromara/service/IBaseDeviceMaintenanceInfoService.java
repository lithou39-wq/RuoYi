package org.dromara.service;

import org.dromara.domain.vo.BaseDeviceMaintenanceInfoVo;
import org.dromara.domain.bo.BaseDeviceMaintenanceInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 装置大检修备案信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IBaseDeviceMaintenanceInfoService {

    /**
     * 查询装置大检修备案信息
     *
     * @param id 主键
     * @return 装置大检修备案信息
     */
    BaseDeviceMaintenanceInfoVo queryById(Long id);

    /**
     * 分页查询装置大检修备案信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 装置大检修备案信息分页列表
     */
    TableDataInfo<BaseDeviceMaintenanceInfoVo> queryPageList(BaseDeviceMaintenanceInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的装置大检修备案信息列表
     *
     * @param bo 查询条件
     * @return 装置大检修备案信息列表
     */
    List<BaseDeviceMaintenanceInfoVo> queryList(BaseDeviceMaintenanceInfoBo bo);

    /**
     * 新增装置大检修备案信息
     *
     * @param bo 装置大检修备案信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDeviceMaintenanceInfoBo bo);

    /**
     * 修改装置大检修备案信息
     *
     * @param bo 装置大检修备案信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDeviceMaintenanceInfoBo bo);

    /**
     * 校验并批量删除装置大检修备案信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
