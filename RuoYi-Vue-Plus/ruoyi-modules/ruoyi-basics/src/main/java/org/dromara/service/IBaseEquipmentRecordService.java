package org.dromara.service;

import org.dromara.domain.vo.BaseEquipmentRecordVo;
import org.dromara.domain.bo.BaseEquipmentRecordBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 设备台账管理Service接口
 *
 * @author xuxiaoshuo
 * @date 2026-04-14
 */
public interface IBaseEquipmentRecordService {

    /**
     * 查询设备台账管理
     *
     * @param id 主键
     * @return 设备台账管理
     */
    BaseEquipmentRecordVo queryById(Long id);

    /**
     * 分页查询设备台账管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 设备台账管理分页列表
     */
    TableDataInfo<BaseEquipmentRecordVo> queryPageList(BaseEquipmentRecordBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的设备台账管理列表
     *
     * @param bo 查询条件
     * @return 设备台账管理列表
     */
    List<BaseEquipmentRecordVo> queryList(BaseEquipmentRecordBo bo);

    /**
     * 新增设备台账管理
     *
     * @param bo 设备台账管理
     * @return 是否新增成功
     */
    Boolean insertByBo(BaseEquipmentRecordBo bo);

    /**
     * 修改设备台账管理
     *
     * @param bo 设备台账管理
     * @return 是否修改成功
     */
    Boolean updateByBo(BaseEquipmentRecordBo bo);

    /**
     * 校验并批量删除设备台账管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
