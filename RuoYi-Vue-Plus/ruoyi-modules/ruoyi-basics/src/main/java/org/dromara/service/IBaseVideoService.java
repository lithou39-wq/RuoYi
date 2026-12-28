package org.dromara.service;

import org.dromara.domain.vo.BaseVideoVo;
import org.dromara.domain.bo.BaseVideoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 视频监控设备信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
public interface IBaseVideoService {

    /**
     * 查询视频监控设备信息
     *
     * @param id 主键
     * @return 视频监控设备信息
     */
    BaseVideoVo queryById(Long id);

    /**
     * 分页查询视频监控设备信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 视频监控设备信息分页列表
     */
    TableDataInfo<BaseVideoVo> queryPageList(BaseVideoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的视频监控设备信息列表
     *
     * @param bo 查询条件
     * @return 视频监控设备信息列表
     */
    List<BaseVideoVo> queryList(BaseVideoBo bo);

    /**
     * 新增视频监控设备信息
     *
     * @param bo 视频监控设备信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseVideoBo bo);

    /**
     * 修改视频监控设备信息
     *
     * @param bo 视频监控设备信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseVideoBo bo);

    /**
     * 校验并批量删除视频监控设备信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
