package org.dromara.service;

import org.dromara.domain.vo.BasePersonRecordVo;
import org.dromara.domain.bo.BasePersonRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 人员基础信息Service接口
 *
 * @author xuxioashuo
 * @date 2026-04-12
 */
public interface IBasePersonRecordService {

    /**
     * 查询人员基础信息
     *
     * @param id 主键
     * @return 人员基础信息
     */
    BasePersonRecordVo queryById(Long id);

    /**
     * 分页查询人员基础信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员基础信息分页列表
     */
    TableDataInfo<BasePersonRecordVo> queryPageList(BasePersonRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的人员基础信息列表
     *
     * @param bo 查询条件
     * @return 人员基础信息列表
     */
    List<BasePersonRecordVo> queryList(BasePersonRecordBo bo);

    /**
     * 新增人员基础信息
     *
     * @param bo 人员基础信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BasePersonRecordBo bo);

    /**
     * 修改人员基础信息
     *
     * @param bo 人员基础信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BasePersonRecordBo bo);

    /**
     * 校验并批量删除人员基础信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<BasePersonRecordVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(BasePersonRecordVo vo);
}
