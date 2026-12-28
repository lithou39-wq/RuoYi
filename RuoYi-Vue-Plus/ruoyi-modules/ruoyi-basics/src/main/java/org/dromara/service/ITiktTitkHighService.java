package org.dromara.service;

import org.dromara.domain.vo.TiktTitkHighVo;
import org.dromara.domain.bo.TiktTitkHighBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Collection;
import java.util.List;

/**
 * 高处安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-23
 */
public interface ITiktTitkHighService {

    /**
     * 查询高处安全作业票
     *
     * @param id 主键
     * @return 高处安全作业票
     */
    TiktTitkHighVo queryById(Long id);

    /**
     * 分页查询高处安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 高处安全作业票分页列表
     */
    TableDataInfo<TiktTitkHighVo> queryPageList(TiktTitkHighBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的高处安全作业票列表
     *
     * @param bo 查询条件
     * @return 高处安全作业票列表
     */
    List<TiktTitkHighVo> queryList(TiktTitkHighBo bo);

    /**
     * 新增高处安全作业票
     *
     * @param bo 高处安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkHighBo bo);

    /**
     * 修改高处安全作业票
     *
     * @param bo 高处安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkHighBo bo);

    /**
     * 校验并批量删除高处安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出高处安全作业票Word文档
     *
     * @param id 作业票ID
     * @param response 响应对象
     */
    void exportWord(Long id, HttpServletResponse response);
}
