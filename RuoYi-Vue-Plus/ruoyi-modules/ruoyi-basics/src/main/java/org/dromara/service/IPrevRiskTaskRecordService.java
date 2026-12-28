package org.dromara.service;

import jakarta.validation.constraints.NotEmpty;
import org.dromara.domain.vo.PrevRiskTaskRecordVo;
import org.dromara.domain.bo.PrevRiskTaskRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 隐患排查记录Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-16
 */
public interface IPrevRiskTaskRecordService {

    /**
     * 查询隐患排查记录
     *
     * @param id 主键
     * @return 隐患排查记录
     */
    PrevRiskTaskRecordVo queryById(Long id);

    /**
     * 分页查询隐患排查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 隐患排查记录分页列表
     */
    TableDataInfo<PrevRiskTaskRecordVo> queryPageList(PrevRiskTaskRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的隐患排查记录列表
     *
     * @param bo 查询条件
     * @return 隐患排查记录列表
     */
    List<PrevRiskTaskRecordVo> queryList(PrevRiskTaskRecordBo bo);

    /**
     * 新增隐患排查记录
     *
     * @param bo 隐患排查记录
     * @return 是否新增成功
     */
    Boolean insertByBo(PrevRiskTaskRecordBo bo);

    /**
     * 修改隐患排查记录
     *
     * @param bo 隐患排查记录
     * @return 是否修改成功
     */
    Boolean updateByBo(PrevRiskTaskRecordBo bo);

    /**
     * 校验并批量删除隐患排查记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量填充额外字段
     */
    void fillExtraFields(Collection<PrevRiskTaskRecordVo> vos);

    /**
     * 填充单个额外字段
     */
    void fillExtraFields(PrevRiskTaskRecordVo vo);
}
