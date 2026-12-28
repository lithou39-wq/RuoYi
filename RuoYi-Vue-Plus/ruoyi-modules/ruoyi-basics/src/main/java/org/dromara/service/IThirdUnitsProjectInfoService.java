package org.dromara.service;

import org.dromara.domain.vo.ThirdUnitsProjectInfoVo;
import org.dromara.domain.bo.ThirdUnitsProjectInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 第三方单位项目基本信息Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IThirdUnitsProjectInfoService {

    /**
     * 查询第三方单位项目基本信息
     *
     * @param id 主键
     * @return 第三方单位项目基本信息
     */
    ThirdUnitsProjectInfoVo queryById(Long id);

    /**
     * 分页查询第三方单位项目基本信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方单位项目基本信息分页列表
     */
    TableDataInfo<ThirdUnitsProjectInfoVo> queryPageList(ThirdUnitsProjectInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的第三方单位项目基本信息列表
     *
     * @param bo 查询条件
     * @return 第三方单位项目基本信息列表
     */
    List<ThirdUnitsProjectInfoVo> queryList(ThirdUnitsProjectInfoBo bo);

    /**
     * 新增第三方单位项目基本信息
     *
     * @param bo 第三方单位项目基本信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ThirdUnitsProjectInfoBo bo);

    /**
     * 修改第三方单位项目基本信息
     *
     * @param bo 第三方单位项目基本信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ThirdUnitsProjectInfoBo bo);

    /**
     * 校验并批量删除第三方单位项目基本信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
