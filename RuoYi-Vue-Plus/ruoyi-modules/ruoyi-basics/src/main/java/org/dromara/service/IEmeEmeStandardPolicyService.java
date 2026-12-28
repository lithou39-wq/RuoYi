package org.dromara.service;

import org.dromara.domain.vo.EmeEmeStandardPolicyVo;
import org.dromara.domain.bo.EmeEmeStandardPolicyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 政策文件Service接口
 *
 * @author Lion Li
 * @date 2026-04-26
 */
public interface IEmeEmeStandardPolicyService {

    /**
     * 查询政策文件
     *
     * @param id 主键
     * @return 政策文件
     */
    EmeEmeStandardPolicyVo queryById(Long id);

    /**
     * 分页查询政策文件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 政策文件分页列表
     */
    TableDataInfo<EmeEmeStandardPolicyVo> queryPageList(EmeEmeStandardPolicyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的政策文件列表
     *
     * @param bo 查询条件
     * @return 政策文件列表
     */
    List<EmeEmeStandardPolicyVo> queryList(EmeEmeStandardPolicyBo bo);

    /**
     * 新增政策文件
     *
     * @param bo 政策文件
     * @return 是否新增成功
     */
    Boolean insertByBo(EmeEmeStandardPolicyBo bo);

    /**
     * 修改政策文件
     *
     * @param bo 政策文件
     * @return 是否修改成功
     */
    Boolean updateByBo(EmeEmeStandardPolicyBo bo);

    /**
     * 校验并批量删除政策文件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
