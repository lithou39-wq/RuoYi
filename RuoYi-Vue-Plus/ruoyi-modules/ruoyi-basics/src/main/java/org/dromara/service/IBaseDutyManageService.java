package org.dromara.service;

import org.dromara.domain.vo.BaseDutyManageExcelVo;
import org.dromara.domain.vo.BaseDutyManageVo;
import org.dromara.domain.bo.BaseDutyManageBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 值班管理Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IBaseDutyManageService {

    /**
     * 查询值班管理
     *
     * @param id 主键
     * @return 值班管理
     */
    BaseDutyManageVo queryById(Long id);

    /**
     * 分页查询值班管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 值班管理分页列表
     */
    TableDataInfo<BaseDutyManageVo> queryPageList(BaseDutyManageBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的值班管理列表
     *
     * @param bo 查询条件
     * @return 值班管理列表
     */
    List<BaseDutyManageVo> queryList(BaseDutyManageBo bo);

    /**
     * 新增值班管理
     *
     * @param bo 值班管理
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDutyManageBo bo);

    /**
     * 修改值班管理
     *
     * @param bo 值班管理
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDutyManageBo bo);

    /**
     * 校验并批量删除值班管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<BaseDutyManageExcelVo> queryListExport(BaseDutyManageBo bo);
}
