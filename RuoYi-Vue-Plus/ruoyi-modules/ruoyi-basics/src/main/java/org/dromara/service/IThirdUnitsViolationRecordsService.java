package org.dromara.service;

import org.dromara.domain.vo.ThirdUnitsViolationRecordsVo;
import org.dromara.domain.bo.ThirdUnitsViolationRecordsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 第三方违规记录登记Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-15
 */
public interface IThirdUnitsViolationRecordsService {

    /**
     * 查询第三方违规记录登记
     *
     * @param id 主键
     * @return 第三方违规记录登记
     */
    ThirdUnitsViolationRecordsVo queryById(Long id);

    /**
     * 分页查询第三方违规记录登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 第三方违规记录登记分页列表
     */
    TableDataInfo<ThirdUnitsViolationRecordsVo> queryPageList(ThirdUnitsViolationRecordsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的第三方违规记录登记列表
     *
     * @param bo 查询条件
     * @return 第三方违规记录登记列表
     */
    List<ThirdUnitsViolationRecordsVo> queryList(ThirdUnitsViolationRecordsBo bo);

    /**
     * 新增第三方违规记录登记
     *
     * @param bo 第三方违规记录登记
     * @return 是否新增成功
     */
    Boolean insertByBo(ThirdUnitsViolationRecordsBo bo);

    /**
     * 修改第三方违规记录登记
     *
     * @param bo 第三方违规记录登记
     * @return 是否修改成功
     */
    Boolean updateByBo(ThirdUnitsViolationRecordsBo bo);

    /**
     * 校验并批量删除第三方违规记录登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
