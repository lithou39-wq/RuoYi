package org.dromara.service;

import org.dromara.domain.vo.BaseProductionFacilityVo;
import org.dromara.domain.bo.BaseProductionFacilityBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 生产装置Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IBaseProductionFacilityService {

    /**
     * 查询生产装置
     *
     * @param id 主键
     * @return 生产装置
     */
    BaseProductionFacilityVo queryById(Long id);

    /**
     * 分页查询生产装置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 生产装置分页列表
     */
    TableDataInfo<BaseProductionFacilityVo> queryPageList(BaseProductionFacilityBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的生产装置列表
     *
     * @param bo 查询条件
     * @return 生产装置列表
     */
    List<BaseProductionFacilityVo> queryList(BaseProductionFacilityBo bo);

    /**
     * 新增生产装置
     *
     * @param bo 生产装置
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseProductionFacilityBo bo);

    /**
     * 修改生产装置
     *
     * @param bo 生产装置
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseProductionFacilityBo bo);

    /**
     * 校验并批量删除生产装置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
