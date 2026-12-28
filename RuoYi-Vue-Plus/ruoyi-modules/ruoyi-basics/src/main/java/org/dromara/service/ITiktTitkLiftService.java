package org.dromara.service;

import org.dromara.domain.vo.TiktTitkLiftVo;
import org.dromara.domain.bo.TiktTitkLiftBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Collection;
import java.util.List;

/**
 * 吊装安全作业票Service接口
 *
 * @author Lion Li
 * @date 2026-04-23
 */
public interface ITiktTitkLiftService {

    /**
     * 查询吊装安全作业票
     *
     * @param id 主键
     * @return 吊装安全作业票
     */
    TiktTitkLiftVo queryById(Long id);

    /**
     * 分页查询吊装安全作业票列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 吊装安全作业票分页列表
     */
    TableDataInfo<TiktTitkLiftVo> queryPageList(TiktTitkLiftBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的吊装安全作业票列表
     *
     * @param bo 查询条件
     * @return 吊装安全作业票列表
     */
    List<TiktTitkLiftVo> queryList(TiktTitkLiftBo bo);

    /**
     * 新增吊装安全作业票
     *
     * @param bo 吊装安全作业票
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTitkLiftBo bo);

    /**
     * 修改吊装安全作业票
     *
     * @param bo 吊装安全作业票
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTitkLiftBo bo);

    /**
     * 校验并批量删除吊装安全作业票信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 导出吊装安全作业票Word文档
     *
     * @param id 作业票ID
     * @param response 响应对象
     */
    void exportWord(Long id, HttpServletResponse response);
}
