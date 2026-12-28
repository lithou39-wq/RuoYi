package org.dromara.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.PlsGatherAlarmPersonBo;
import org.dromara.domain.vo.PlsGatherAlarmPersonVo;
import org.dromara.domain.PlsGatherAlarmPerson;
import org.dromara.mapper.PlsGatherAlarmPersonMapper;
import org.dromara.service.IPlsGatherAlarmPersonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 聚集报警人员Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsGatherAlarmPersonServiceImpl implements IPlsGatherAlarmPersonService {

    private final PlsGatherAlarmPersonMapper baseMapper;

    /**
     * 查询聚集报警人员
     *
     * @param id 主键
     * @return 聚集报警人员
     */
    @Override
    public PlsGatherAlarmPersonVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询聚集报警人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 聚集报警人员分页列表
     */
    @Override
    public TableDataInfo<PlsGatherAlarmPersonVo> queryPageList(PlsGatherAlarmPersonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsGatherAlarmPerson> lqw = buildQueryWrapper(bo);
        Page<PlsGatherAlarmPersonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的聚集报警人员列表
     *
     * @param bo 查询条件
     * @return 聚集报警人员列表
     */
    @Override
    public List<PlsGatherAlarmPersonVo> queryList(PlsGatherAlarmPersonBo bo) {
        LambdaQueryWrapper<PlsGatherAlarmPerson> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PlsGatherAlarmPerson> buildQueryWrapper(PlsGatherAlarmPersonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsGatherAlarmPerson> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsGatherAlarmPerson::getId);
        lqw.eq(bo.getPersonId() != null, PlsGatherAlarmPerson::getPersonId, bo.getPersonId());
        lqw.eq(bo.getGatherAlarmId() != null, PlsGatherAlarmPerson::getGatherAlarmId, bo.getGatherAlarmId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), PlsGatherAlarmPerson::getPersonName, bo.getPersonName());
        lqw.eq(bo.getPersonType() != null, PlsGatherAlarmPerson::getPersonType, bo.getPersonType());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsGatherAlarmPerson::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsGatherAlarmPerson::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增聚集报警人员
     *
     * @param bo 聚集报警人员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsGatherAlarmPersonBo bo) {
        PlsGatherAlarmPerson add = MapstructUtils.convert(bo, PlsGatherAlarmPerson.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改聚集报警人员
     *
     * @param bo 聚集报警人员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsGatherAlarmPersonBo bo) {
        PlsGatherAlarmPerson update = MapstructUtils.convert(bo, PlsGatherAlarmPerson.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsGatherAlarmPerson entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除聚集报警人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
