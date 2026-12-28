package org.dromara.service;

import org.dromara.domain.vo.TiktTitkBlindVo;
import org.dromara.domain.bo.TiktTitkBlindBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Collection;
import java.util.List;

/**
 * 盲板抽堵安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface ITiktTitkBlindService {

    /**
     * 查询盲板抽堵安全作业票
     *
     * @param id 主键
     * @return 盲板抽堵安全作业票
     */
    TiktTitkBlindVo queryById(Long id);

    /**
     * 分页查询盲板抽堵安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 盲板抽堵安全作业票分页列表
     */
    TableDataInfo<TiktTitkBlindVo> queryPageList(TiktTitkBlindBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的盲板抽堵安全作业票列表
     *
     * @param bo 查询条件
     * @return 盲板抽堵安全作业票列表
     */
    List<TiktTitkBlindVo> queryList(TiktTitkBlindBo bo);

    /**
     * 新增盲板抽堵安全作业票
     *
     * @param bo 盲板抽堵安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkBlindBo bo);

    /**
     * 修改盲板抽堵安全作业票
     *
     * @param bo 盲板抽堵安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkBlindBo bo);

    /**
     * 校验并批量删除盲板抽堵安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出盲板抽堵安全作业票Word文档
     *
     * @param id 作业票ID
     * @param response 响应对象
     */
    void exportWord(Long id, HttpServletResponse response);
}
