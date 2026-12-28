package org.dromara.service;

import org.dromara.domain.vo.EmeEmeProtectionPlaceVo;
import org.dromara.domain.bo.EmeEmeProtectionPlaceBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 重点防护目标Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IEmeEmeProtectionPlaceService {

    /**
     * 查询重点防护目标
     *
     * @param id 主键
     * @return 重点防护目标
     */
    EmeEmeProtectionPlaceVo queryById(Long id);

    /**
     * 分页查询重点防护目标列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重点防护目标分页列表
     */
    TableDataInfo<EmeEmeProtectionPlaceVo> queryPageList(EmeEmeProtectionPlaceBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的重点防护目标列表
     *
     * @param bo 查询条件
     * @return 重点防护目标列表
     */
    List<EmeEmeProtectionPlaceVo> queryList(EmeEmeProtectionPlaceBo bo);

    /**
     * 新增重点防护目标
     *
     * @param bo 重点防护目标
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeProtectionPlaceBo bo);

    /**
     * 修改重点防护目标
     *
     * @param bo 重点防护目标
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeProtectionPlaceBo bo);

    /**
     * 校验并批量删除重点防护目标信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
