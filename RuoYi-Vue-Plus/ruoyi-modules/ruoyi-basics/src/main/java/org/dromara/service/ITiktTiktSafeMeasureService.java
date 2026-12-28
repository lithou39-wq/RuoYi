package org.dromara.service;

import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 安全措施清单Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface ITiktTiktSafeMeasureService {

    /**
     * 查询安全措施清单
     *
     * @param id 主键
     * @return 安全措施清单
     */
    TiktTiktSafeMeasureVo queryById(Long id);

    /**
     * 分页查询安全措施清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全措施清单分页列表
     */
    TableDataInfo<TiktTiktSafeMeasureVo> queryPageList(TiktTiktSafeMeasureBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的安全措施清单列表
     *
     * @param bo 查询条件
     * @return 安全措施清单列表
     */
    List<TiktTiktSafeMeasureVo> queryList(TiktTiktSafeMeasureBo bo);

    /**
     * 新增安全措施清单
     *
     * @param bo 安全措施清单
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTiktSafeMeasureBo bo);

    /**
     * 修改安全措施清单
     *
     * @param bo 安全措施清单
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTiktSafeMeasureBo bo);

    /**
     * 校验并批量删除安全措施清单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean batchAdd(List<TiktTiktSafeMeasureBo> bo);
}
