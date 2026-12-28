package org.dromara.service;

import org.dromara.domain.vo.VTiktVo;
import java.util.Collection;
import java.util.List;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 特殊作业票视图Service接口
 *
 * @author Lion Li
 * @date 2026-04-25
 */
public interface IVTiktService {

    /**
     * 根据主键查询视图详情
     */
    VTiktVo queryById(Long id);

    /**
     * 查询视图列表
     */
    List<VTiktVo> queryList(VTiktVo vo);

    /**
     * 查询视图分页列表
     */
    TableDataInfo<VTiktVo> queryPageList(VTiktVo vo, PageQuery pageQuery);

    /**
     * 批量填充额外字段（名称等）
     */
    void fillExtraFields(Collection<VTiktVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(VTiktVo vo);
}
