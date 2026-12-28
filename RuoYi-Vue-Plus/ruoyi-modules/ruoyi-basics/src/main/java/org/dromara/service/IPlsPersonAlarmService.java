package org.dromara.service;

import org.dromara.domain.vo.PlsPersonAlarmVo;
import org.dromara.domain.bo.PlsPersonAlarmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 人员报警数据Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface IPlsPersonAlarmService {

    /**
     * 查询人员报警数据
     *
     * @param id 主键
     * @return 人员报警数据
     */
    PlsPersonAlarmVo queryById(Long id);

    /**
     * 分页查询人员报警数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员报警数据分页列表
     */
    TableDataInfo<PlsPersonAlarmVo> queryPageList(PlsPersonAlarmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的人员报警数据列表
     *
     * @param bo 查询条件
     * @return 人员报警数据列表
     */
    List<PlsPersonAlarmVo> queryList(PlsPersonAlarmBo bo);

    /**
     * 新增人员报警数据
     *
     * @param bo 人员报警数据
     * @return 是否新增成功
     */
    Boolean insertByBo(PlsPersonAlarmBo bo);

    /**
     * 修改人员报警数据
     *
     * @param bo 人员报警数据
     * @return 是否修改成功
     */
    Boolean updateByBo(PlsPersonAlarmBo bo);

    /**
     * 校验并批量删除人员报警数据信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
