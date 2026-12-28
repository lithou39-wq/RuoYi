package org.dromara.service;

import org.dromara.domain.vo.PrevGovCheckRecordVo;
import org.dromara.domain.bo.PrevGovCheckRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 专项检查记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IPrevGovCheckRecordService {

    /**
     * 查询专项检查记录
     *
     * @param id 主键
     * @return 专项检查记录
     */
    PrevGovCheckRecordVo queryById(Long id);

    /**
     * 分页查询专项检查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 专项检查记录分页列表
     */
    TableDataInfo<PrevGovCheckRecordVo> queryPageList(PrevGovCheckRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的专项检查记录列表
     *
     * @param bo 查询条件
     * @return 专项检查记录列表
     */
    List<PrevGovCheckRecordVo> queryList(PrevGovCheckRecordBo bo);

    /**
     * 新增专项检查记录
     *
     * @param bo 专项检查记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevGovCheckRecordBo bo);

    /**
     * 修改专项检查记录
     *
     * @param bo 专项检查记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevGovCheckRecordBo bo);

    /**
     * 校验并批量删除专项检查记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
