package org.dromara.service;

import org.dromara.domain.vo.TiktTitkSpaceVo;
import org.dromara.domain.bo.TiktTitkSpaceBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 受限空间安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-23
 */
public interface ITiktTitkSpaceService {

    /**
     * 查询受限空间安全作业票
     *
     * @param id 主键
     * @return 受限空间安全作业票
     */
    TiktTitkSpaceVo queryById(Long id);

    /**
     * 分页查询受限空间安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 受限空间安全作业票分页列表
     */
    TableDataInfo<TiktTitkSpaceVo> queryPageList(TiktTitkSpaceBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的受限空间安全作业票列表
     *
     * @param bo 查询条件
     * @return 受限空间安全作业票列表
     */
    List<TiktTitkSpaceVo> queryList(TiktTitkSpaceBo bo);

    /**
     * 新增受限空间安全作业票
     *
     * @param bo 受限空间安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkSpaceBo bo);

    /**
     * 修改受限空间安全作业票
     *
     * @param bo 受限空间安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkSpaceBo bo);

    /**
     * 校验并批量删除受限空间安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出受限空间安全作业票Word文档
     */
    void exportWord(Long id, jakarta.servlet.http.HttpServletResponse response);
}
