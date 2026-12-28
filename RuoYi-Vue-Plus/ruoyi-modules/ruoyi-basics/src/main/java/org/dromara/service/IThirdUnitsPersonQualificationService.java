package org.dromara.service;

import org.dromara.domain.vo.ThirdUnitsPersonQualificationVo;
import org.dromara.domain.bo.ThirdUnitsPersonQualificationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 第三方人员资质Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IThirdUnitsPersonQualificationService {

    /**
     * 查询第三方人员资质
     *
     * @param id 主键
     * @return 第三方人员资质
     */
    ThirdUnitsPersonQualificationVo queryById(Long id);

    /**
     * 分页查询第三方人员资质列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方人员资质分页列表
     */
    TableDataInfo<ThirdUnitsPersonQualificationVo> queryPageList(ThirdUnitsPersonQualificationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的第三方人员资质列表
     *
     * @param bo 查询条件
     * @return 第三方人员资质列表
     */
    List<ThirdUnitsPersonQualificationVo> queryList(ThirdUnitsPersonQualificationBo bo);

    /**
     * 新增第三方人员资质
     *
     * @param bo 第三方人员资质
     * @return 是否新增成功
     */
    Boolean insertByBo(ThirdUnitsPersonQualificationBo bo);

    /**
     * 修改第三方人员资质
     *
     * @param bo 第三方人员资质
     * @return 是否修改成功
     */
    Boolean updateByBo(ThirdUnitsPersonQualificationBo bo);

    /**
     * 校验并批量删除第三方人员资质信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
