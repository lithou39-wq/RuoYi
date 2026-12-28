package org.dromara.service;

import org.dromara.domain.vo.BaseDangerEvaluationVo;
import org.dromara.domain.bo.BaseDangerEvaluationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 重大危险源评价/评估报告Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IBaseDangerEvaluationService {

    /**
     * 查询重大危险源评价/评估报告
     *
     * @param id 主键
     * @return 重大危险源评价/评估报告
     */
    BaseDangerEvaluationVo queryById(Long id);

    /**
     * 分页查询重大危险源评价/评估报告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源评价/评估报告分页列表
     */
    TableDataInfo<BaseDangerEvaluationVo> queryPageList(BaseDangerEvaluationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的重大危险源评价/评估报告列表
     *
     * @param bo 查询条件
     * @return 重大危险源评价/评估报告列表
     */
    List<BaseDangerEvaluationVo> queryList(BaseDangerEvaluationBo bo);

    /**
     * 新增重大危险源评价/评估报告
     *
     * @param bo 重大危险源评价/评估报告
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDangerEvaluationBo bo);

    /**
     * 修改重大危险源评价/评估报告
     *
     * @param bo 重大危险源评价/评估报告
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDangerEvaluationBo bo);

    /**
     * 校验并批量删除重大危险源评价/评估报告信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
