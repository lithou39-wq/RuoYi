package org.dromara.service;

import org.dromara.domain.vo.PrevOperationEffectVo;
import org.dromara.domain.bo.PrevOperationEffectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 双重预防机制运行效果得分Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-18
 */
public interface IPrevOperationEffectService {

    /**
     * 查询双重预防机制运行效果得分
     *
     * @param id 主键
     * @return 双重预防机制运行效果得分
     */
    PrevOperationEffectVo queryById(Long id);

    /**
     * 获取大屏实时动态分析数据（无关每周快照）
     */
    org.dromara.domain.vo.DashboardOperationVo getRealTimeDashboard(String tenantId);

    /**
     * 分页查询双重预防机制运行效果得分列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 双重预防机制运行效果得分分页列表
     */
    TableDataInfo<PrevOperationEffectVo> queryPageList(PrevOperationEffectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的双重预防机制运行效果得分列表
     *
     * @param bo 查询条件
     * @return 双重预防机制运行效果得分列表
     */
    List<PrevOperationEffectVo> queryList(PrevOperationEffectBo bo);

    /**
     * 新增双重预防机制运行效果得分
     *
     * @param bo 双重预防机制运行效果得分
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevOperationEffectBo bo);

    /**
     * 修改双重预防机制运行效果得分
     *
     * @param bo 双重预防机制运行效果得分
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevOperationEffectBo bo);

    /**
     * 校验并批量删除双重预防机制运行效果得分信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
