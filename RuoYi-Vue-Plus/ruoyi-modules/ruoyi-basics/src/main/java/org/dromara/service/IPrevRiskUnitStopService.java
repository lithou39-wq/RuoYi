package org.dromara.service;

import org.dromara.domain.vo.PrevRiskUnitStopVo;
import org.dromara.domain.bo.PrevRiskUnitStopBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 停用/检修记录Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
public interface IPrevRiskUnitStopService {

    /**
     * 查询停用/检修记录
     *
     * @param id 主键
     * @return 停用/检修记录
     */
    PrevRiskUnitStopVo queryById(Long id);

    /**
     * 分页查询停用/检修记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 停用/检修记录分页列表
     */
    TableDataInfo<PrevRiskUnitStopVo> queryPageList(PrevRiskUnitStopBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的停用/检修记录列表
     *
     * @param bo 查询条件
     * @return 停用/检修记录列表
     */
    List<PrevRiskUnitStopVo> queryList(PrevRiskUnitStopBo bo);

    /**
     * 新增停用/检修记录
     *
     * @param bo 停用/检修记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskUnitStopBo bo);

    /**
     * 修改停用/检修记录
     *
     * @param bo 停用/检修记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskUnitStopBo bo);

    /**
     * 校验并批量删除停用/检修记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevRiskUnitStopVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevRiskUnitStopVo vo);
}
