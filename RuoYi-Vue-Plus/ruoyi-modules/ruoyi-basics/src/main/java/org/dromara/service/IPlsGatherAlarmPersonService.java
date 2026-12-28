package org.dromara.service;

import org.dromara.domain.vo.PlsGatherAlarmPersonVo;
import org.dromara.domain.bo.PlsGatherAlarmPersonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 聚集报警人员Service接口
 *
 * @author Lion Li
 * @date 2026-04-30
 */
public interface IPlsGatherAlarmPersonService {

    /**
     * 查询聚集报警人员
     *
     * @param id 主键
     * @return 聚集报警人员
     */
    PlsGatherAlarmPersonVo queryById(Long id);

    /**
     * 分页查询聚集报警人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 聚集报警人员分页列表
     */
    TableDataInfo<PlsGatherAlarmPersonVo> queryPageList(PlsGatherAlarmPersonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的聚集报警人员列表
     *
     * @param bo 查询条件
     * @return 聚集报警人员列表
     */
    List<PlsGatherAlarmPersonVo> queryList(PlsGatherAlarmPersonBo bo);

    /**
     * 新增聚集报警人员
     *
     * @param bo 聚集报警人员
     * @return 是否新增成功
     */
    Boolean insertByBo(PlsGatherAlarmPersonBo bo);

    /**
     * 修改聚集报警人员
     *
     * @param bo 聚集报警人员
     * @return 是否修改成功
     */
    Boolean updateByBo(PlsGatherAlarmPersonBo bo);

    /**
     * 校验并批量删除聚集报警人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
