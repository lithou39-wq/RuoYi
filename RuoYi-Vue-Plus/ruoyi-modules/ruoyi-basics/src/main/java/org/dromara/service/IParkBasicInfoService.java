package org.dromara.service;

import org.dromara.domain.vo.ParkBasicInfoVo;
import org.dromara.domain.bo.ParkBasicInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 园区基础信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
public interface IParkBasicInfoService {

    /**
     * 查询园区基础信息
     *
     * @return 园区基础信息
     */
    ParkBasicInfoVo queryById();

    /**
     * 分页查询园区基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 园区基础信息分页列表
     */
    TableDataInfo<ParkBasicInfoVo> queryPageList(ParkBasicInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的园区基础信息列表
     *
     * @param bo 查询条件
     * @return 园区基础信息列表
     */
    List<ParkBasicInfoVo> queryList(ParkBasicInfoBo bo);

    /**
     * 新增园区基础信息
     *
     * @param bo 园区基础信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ParkBasicInfoBo bo);

    /**
     * 修改园区基础信息
     *
     * @param bo 园区基础信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ParkBasicInfoBo bo);

    /**
     * 校验并批量删除园区基础信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
