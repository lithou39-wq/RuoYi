package org.dromara.service;

import org.dromara.domain.vo.EduTrainPlanVo;
import org.dromara.domain.bo.EduTrainPlanBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 安全教育培训Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface IEduTrainPlanService {

    /**
     * 查询安全教育培训
     *
     * @param id 主键
     * @return 安全教育培训
     */
    EduTrainPlanVo queryById(Long id);

    /**
     * 分页查询安全教育培训列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全教育培训分页列表
     */
    TableDataInfo<EduTrainPlanVo> queryPageList(EduTrainPlanBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的安全教育培训列表
     *
     * @param bo 查询条件
     * @return 安全教育培训列表
     */
    List<EduTrainPlanVo> queryList(EduTrainPlanBo bo);

    /**
     * 新增安全教育培训
     *
     * @param bo 安全教育培训
     * @return 是否新增成功
     */
    Boolean insertByBo(EduTrainPlanBo bo);

    /**
     * 修改安全教育培训
     *
     * @param bo 安全教育培训
     * @return 是否修改成功
     */
    Boolean updateByBo(EduTrainPlanBo bo);

    /**
     * 校验并批量删除安全教育培训信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
