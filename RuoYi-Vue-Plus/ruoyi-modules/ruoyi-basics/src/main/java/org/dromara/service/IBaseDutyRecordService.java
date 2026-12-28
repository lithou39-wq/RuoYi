package org.dromara.service;

import org.dromara.domain.vo.BaseDutyRecordVo;
import org.dromara.domain.bo.BaseDutyRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 值班记录Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IBaseDutyRecordService {

    /**
     * 查询值班记录
     *
     * @param id 主键
     * @return 值班记录
     */
    BaseDutyRecordVo queryById(Long id);

    /**
     * 分页查询值班记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班记录分页列表
     */
    TableDataInfo<BaseDutyRecordVo> queryPageList(BaseDutyRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的值班记录列表
     *
     * @param bo 查询条件
     * @return 值班记录列表
     */
    List<BaseDutyRecordVo> queryList(BaseDutyRecordBo bo);

    /**
     * 新增值班记录
     *
     * @param bo 值班记录
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDutyRecordBo bo);

    /**
     * 修改值班记录
     *
     * @param bo 值班记录
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDutyRecordBo bo);

    /**
     * 校验并批量删除值班记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
