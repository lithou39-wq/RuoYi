package org.dromara.service;

import org.dromara.domain.vo.TiktTitkBreakerVo;
import org.dromara.domain.bo.TiktTitkBreakerBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 断路安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface ITiktTitkBreakerService {

    /**
     * 查询断路安全作业票
     *
     * @param id 主键
     * @return 断路安全作业票
     */
    TiktTitkBreakerVo queryById(Long id);

    /**
     * 分页查询断路安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 断路安全作业票分页列表
     */
    TableDataInfo<TiktTitkBreakerVo> queryPageList(TiktTitkBreakerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的断路安全作业票列表
     *
     * @param bo 查询条件
     * @return 断路安全作业票列表
     */
    List<TiktTitkBreakerVo> queryList(TiktTitkBreakerBo bo);

    /**
     * 新增断路安全作业票
     *
     * @param bo 断路安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkBreakerBo bo);

    /**
     * 修改断路安全作业票
     *
     * @param bo 断路安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkBreakerBo bo);

    /**
     * 校验并批量删除断路安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出断路安全作业票Word文档
     *
     * @param id       主键
     * @param response 响应对象
     */
    void exportWord(Long id, jakarta.servlet.http.HttpServletResponse response);
}
