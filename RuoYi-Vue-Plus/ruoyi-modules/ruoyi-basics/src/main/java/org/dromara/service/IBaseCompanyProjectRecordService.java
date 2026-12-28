package org.dromara.service;

import org.dromara.domain.vo.BaseCompanyProjectRecordVo;
import org.dromara.domain.bo.BaseCompanyProjectRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 三同时Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
public interface IBaseCompanyProjectRecordService {

    /**
     * 查询三同时
     *
     * @param id 主键
     * @return 三同时
     */
    BaseCompanyProjectRecordVo queryById(Long id);

    /**
     * 分页查询三同时列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 三同时分页列表
     */
    TableDataInfo<BaseCompanyProjectRecordVo> queryPageList(BaseCompanyProjectRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的三同时列表
     *
     * @param bo 查询条件
     * @return 三同时列表
     */
    List<BaseCompanyProjectRecordVo> queryList(BaseCompanyProjectRecordBo bo);

    /**
     * 新增三同时
     *
     * @param bo 三同时
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseCompanyProjectRecordBo bo);

    /**
     * 修改三同时
     *
     * @param bo 三同时
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseCompanyProjectRecordBo bo);

    /**
     * 校验并批量删除三同时信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
