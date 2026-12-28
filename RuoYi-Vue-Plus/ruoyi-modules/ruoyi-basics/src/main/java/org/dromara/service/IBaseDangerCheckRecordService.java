package org.dromara.service;

import org.dromara.domain.vo.BaseDangerCheckRecordVo;
import org.dromara.domain.bo.BaseDangerCheckRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 重大危险源抽查记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-21
 */
public interface IBaseDangerCheckRecordService {

    /**
     * 查询重大危险源抽查记录
     *
     * @param id 主键
     * @return 重大危险源抽查记录
     */
    BaseDangerCheckRecordVo queryById(Long id);

    /**
     * 分页查询重大危险源抽查记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重大危险源抽查记录分页列表
     */
    TableDataInfo<BaseDangerCheckRecordVo> queryPageList(BaseDangerCheckRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的重大危险源抽查记录列表
     *
     * @param bo 查询条件
     * @return 重大危险源抽查记录列表
     */
    List<BaseDangerCheckRecordVo> queryList(BaseDangerCheckRecordBo bo);

    /**
     * 新增重大危险源抽查记录
     *
     * @param bo 重大危险源抽查记录
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseDangerCheckRecordBo bo);

    /**
     * 修改重大危险源抽查记录
     *
     * @param bo 重大危险源抽查记录
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseDangerCheckRecordBo bo);

    /**
     * 校验并批量删除重大危险源抽查记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
