package org.dromara.service;

import org.dromara.domain.vo.BaseCompanyCertificateVo;
import org.dromara.domain.bo.BaseCompanyCertificateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 企业资质信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
public interface IBaseCompanyCertificateService {

    /**
     * 查询企业资质信息
     *
     * @param id 主键
     * @return 企业资质信息
     */
    BaseCompanyCertificateVo queryById(Long id);

    /**
     * 分页查询企业资质信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业资质信息分页列表
     */
    TableDataInfo<BaseCompanyCertificateVo> queryPageList(BaseCompanyCertificateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的企业资质信息列表
     *
     * @param bo 查询条件
     * @return 企业资质信息列表
     */
    List<BaseCompanyCertificateVo> queryList(BaseCompanyCertificateBo bo);

    /**
     * 新增企业资质信息
     *
     * @param bo 企业资质信息
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseCompanyCertificateBo bo);

    /**
     * 修改企业资质信息
     *
     * @param bo 企业资质信息
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseCompanyCertificateBo bo);

    /**
     * 校验并批量删除企业资质信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
