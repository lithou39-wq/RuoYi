package org.dromara.service;

import org.dromara.domain.vo.TiktTiktSpaceEquipmentRecordVo;
import org.dromara.domain.bo.TiktTiktSpaceEquipmentRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 受限空间器具记录Service接口
 *
 * @author Lion Li
 * @date 2026-04-24
 */
public interface ITiktTiktSpaceEquipmentRecordService {

    /**
     * 查询受限空间器具记录
     *
     * @param id 主键
     * @return 受限空间器具记录
     */
    TiktTiktSpaceEquipmentRecordVo queryById(Long id);

    /**
     * 分页查询受限空间器具记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 受限空间器具记录分页列表
     */
    TableDataInfo<TiktTiktSpaceEquipmentRecordVo> queryPageList(TiktTiktSpaceEquipmentRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的受限空间器具记录列表
     *
     * @param bo 查询条件
     * @return 受限空间器具记录列表
     */
    List<TiktTiktSpaceEquipmentRecordVo> queryList(TiktTiktSpaceEquipmentRecordBo bo);

    /**
     * 新增受限空间器具记录
     *
     * @param bo 受限空间器具记录
     * @return 是否新增成功
     */
    Boolean insertByBo(TiktTiktSpaceEquipmentRecordBo bo);

    /**
     * 修改受限空间器具记录
     *
     * @param bo 受限空间器具记录
     * @return 是否修改成功
     */
    Boolean updateByBo(TiktTiktSpaceEquipmentRecordBo bo);

    /**
     * 校验并批量删除受限空间器具记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean batchAdd(List<TiktTiktSpaceEquipmentRecordBo> bo);
}
