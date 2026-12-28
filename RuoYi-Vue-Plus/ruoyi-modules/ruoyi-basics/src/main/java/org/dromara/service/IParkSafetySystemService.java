package org.dromara.service;

import org.dromara.domain.vo.ParkSafetySystemVo;
import org.dromara.domain.bo.ParkSafetySystemBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 园区安全管理体系Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
public interface IParkSafetySystemService {

    /**
     * 查询园区安全管理体系
     *
     * @param id 主键
     * @return 园区安全管理体系
     */
    ParkSafetySystemVo queryById(Long id);

    /**
     * 分页查询园区安全管理体系列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 园区安全管理体系分页列表
     */
    TableDataInfo<ParkSafetySystemVo> queryPageList(ParkSafetySystemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的园区安全管理体系列表
     *
     * @param bo 查询条件
     * @return 园区安全管理体系列表
     */
    List<ParkSafetySystemVo> queryList(ParkSafetySystemBo bo);

    /**
     * 新增园区安全管理体系
     *
     * @param bo 园区安全管理体系
     * @return 是否新增成功
     */
    Boolean insertByBo(ParkSafetySystemBo bo);

    /**
     * 修改园区安全管理体系
     *
     * @param bo 园区安全管理体系
     * @return 是否修改成功
     */
    Boolean updateByBo(ParkSafetySystemBo bo);

    /**
     * 校验并批量删除园区安全管理体系信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
