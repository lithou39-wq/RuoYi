package org.dromara.service;

import org.dromara.domain.vo.TiktTitkFireVo;
import org.dromara.domain.bo.TiktTitkFireBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import jakarta.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;

/**
 * 动火安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-20
 */
public interface ITiktTitkFireService {

    /**
     * 查询动火安全作业票
     *
     * @param id 主键
     * @return 动火安全作业票
     */
    TiktTitkFireVo queryById(Long id);

    /**
     * 分页查询动火安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 动火安全作业票分页列表
     */
    TableDataInfo<TiktTitkFireVo> queryPageList(TiktTitkFireBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的动火安全作业票列表
     *
     * @param bo 查询条件
     * @return 动火安全作业票列表
     */
    List<TiktTitkFireVo> queryList(TiktTitkFireBo bo);

    /**
     * 新增动火安全作业票
     *
     * @param bo 动火安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkFireBo bo);

    /**
     * 修改动火安全作业票
     *
     * @param bo 动火安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkFireBo bo);

    /**
     * 校验并批量删除动火安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出动火安全作业票Word文档
     *
     * @param id      主键
     * @param response HTTP响应
     */
    void exportWord(Long id, HttpServletResponse response);
}
