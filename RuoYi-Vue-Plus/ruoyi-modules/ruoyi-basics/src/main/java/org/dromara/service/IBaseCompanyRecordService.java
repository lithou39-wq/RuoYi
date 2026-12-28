package org.dromara.service;

import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.domain.bo.BaseCompanyRecordBo;
import org.dromara.domain.vo.BaseCompanyRecordVo;

import java.util.Collection;
import java.util.List;

/**
 * 企业信息Service接口
 *
 * @author xuxioashuo
 * @date 2026-04-10
 */
public interface IBaseCompanyRecordService {

    /**
     * 查询企业信息
     *
     * @param id 主键
     * @return 企业信息
     */
    BaseCompanyRecordVo queryById(Long id);

    /**
     * 分页查询企业信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业信息分页列表
     */
    TableDataInfo<BaseCompanyRecordVo> queryPageList(BaseCompanyRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的企业信息列表
     *
     * @param bo 查询条件
     * @return 企业信息列表
     */
    List<BaseCompanyRecordVo> queryList(BaseCompanyRecordBo bo);

    /**
     * 新增企业信息
     *
     * @param bo 企业信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseCompanyRecordBo bo);

    /**
     * 修改企业信息
     *
     * @param bo 企业信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseCompanyRecordBo bo);

    /**
     * 校验并批量删除企业信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据租户ID获取企业名称
     *
     * @param tenantId 租户ID
     * @return 企业名称
     */
    String getCompanyNameByTenantId(String tenantId);
}
