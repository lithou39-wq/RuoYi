package org.dromara.service;

import org.dromara.domain.vo.TiktTiktApprovalRecordVo;
import org.dromara.domain.bo.TiktTiktApprovalRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 审批流转记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface ITiktTiktApprovalRecordService {

    /**
     * 查询审批流转记录
     *
     * @param id 主键
     * @return 审批流转记录
     */
    TiktTiktApprovalRecordVo queryById(Long id);

    /**
     * 分页查询审批流转记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批流转记录分页列表
     */
    TableDataInfo<TiktTiktApprovalRecordVo> queryPageList(TiktTiktApprovalRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的审批流转记录列表
     *
     * @param bo 查询条件
     * @return 审批流转记录列表
     */
    List<TiktTiktApprovalRecordVo> queryList(TiktTiktApprovalRecordBo bo);

    /**
     * 新增审批流转记录
     *
     * @param bo 审批流转记录
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTiktApprovalRecordBo bo);

    /**
     * 修改审批流转记录
     *
     * @param bo 审批流转记录
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTiktApprovalRecordBo bo);

    /**
     * 校验并批量删除审批流转记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean batchAdd(List<TiktTiktApprovalRecordBo> bo);
}
