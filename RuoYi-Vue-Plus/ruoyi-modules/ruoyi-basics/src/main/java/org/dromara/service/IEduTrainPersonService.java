package org.dromara.service;

import org.dromara.domain.vo.EduTrainPersonVo;
import org.dromara.domain.bo.EduTrainPersonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 安全培训人员考试记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface IEduTrainPersonService {

    /**
     * 查询安全培训人员考试记录
     *
     * @param id 主键
     * @return 安全培训人员考试记录
     */
    EduTrainPersonVo queryById(Long id);

    /**
     * 分页查询安全培训人员考试记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全培训人员考试记录分页列表
     */
    TableDataInfo<EduTrainPersonVo> queryPageList(EduTrainPersonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的安全培训人员考试记录列表
     *
     * @param bo 查询条件
     * @return 安全培训人员考试记录列表
     */
    List<EduTrainPersonVo> queryList(EduTrainPersonBo bo);

    /**
     * 新增安全培训人员考试记录
     *
     * @param bo 安全培训人员考试记录
     * @return 是否新增成功
     */
    Boolean insertByBo(EduTrainPersonBo bo);

    /**
     * 修改安全培训人员考试记录
     *
     * @param bo 安全培训人员考试记录
     * @return 是否修改成功
     */
    Boolean updateByBo(EduTrainPersonBo bo);

    /**
     * 校验并批量删除安全培训人员考试记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
