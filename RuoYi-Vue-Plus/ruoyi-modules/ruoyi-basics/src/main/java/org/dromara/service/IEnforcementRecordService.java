package org.dromara.service;

import org.dromara.domain.vo.EnforcementRecordVo;
import org.dromara.domain.bo.EnforcementRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 执法检查记录内容Service接口
 *
 * @author Lion Li
 * @date 2026-04-29
 */
public interface IEnforcementRecordService {

    /**
     * 查询执法检查记录内容
     *
     * @param id 主键
     * @return 执法检查记录内容
     */
    EnforcementRecordVo queryById(Long id);

    /**
     * 分页查询执法检查记录内容列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 执法检查记录内容分页列表
     */
    TableDataInfo<EnforcementRecordVo> queryPageList(EnforcementRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的执法检查记录内容列表
     *
     * @param bo 查询条件
     * @return 执法检查记录内容列表
     */
    List<EnforcementRecordVo> queryList(EnforcementRecordBo bo);

    /**
     * 新增执法检查记录内容
     *
     * @param bo 执法检查记录内容
     * @return 是否新增成功
     */
    Boolean insertByBo(EnforcementRecordBo bo);

    /**
     * 修改执法检查记录内容
     *
     * @param bo 执法检查记录内容
     * @return 是否修改成功
     */
    Boolean updateByBo(EnforcementRecordBo bo);

    /**
     * 校验并批量删除执法检查记录内容信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
