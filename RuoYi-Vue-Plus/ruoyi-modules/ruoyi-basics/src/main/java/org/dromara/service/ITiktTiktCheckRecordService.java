package org.dromara.service;

import org.dromara.domain.vo.TiktTiktCheckRecordVo;
import org.dromara.domain.bo.TiktTiktCheckRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 作业票抽查记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-24
 */
public interface ITiktTiktCheckRecordService {

    /**
     * 查询作业票抽查记录
     *
     * @param id 主键
     * @return 作业票抽查记录
     */
    TiktTiktCheckRecordVo queryById(Long id);

    /**
     * 分页查询作业票抽查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 作业票抽查记录分页列表
     */
    TableDataInfo<TiktTiktCheckRecordVo> queryPageList(TiktTiktCheckRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的作业票抽查记录列表
     *
     * @param bo 查询条件
     * @return 作业票抽查记录列表
     */
    List<TiktTiktCheckRecordVo> queryList(TiktTiktCheckRecordBo bo);

    /**
     * 新增作业票抽查记录
     *
     * @param bo 作业票抽查记录
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTiktCheckRecordBo bo);

    /**
     * 修改作业票抽查记录
     *
     * @param bo 作业票抽查记录
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTiktCheckRecordBo bo);

    /**
     * 校验并批量删除作业票抽查记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
