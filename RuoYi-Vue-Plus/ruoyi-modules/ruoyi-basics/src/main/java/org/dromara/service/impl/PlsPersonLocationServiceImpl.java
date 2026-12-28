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
import org.dromara.domain.bo.PlsPersonLocationBo;
import org.dromara.domain.vo.PlsPersonLocationVo;
import org.dromara.domain.PlsPersonLocation;
import org.dromara.mapper.PlsPersonLocationMapper;
import org.dromara.service.IPlsPersonLocationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 人员实时定位数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsPersonLocationServiceImpl implements IPlsPersonLocationService {

    private final PlsPersonLocationMapper baseMapper;

    /**
     * 查询人员实时定位数据
     *
     * @param id 主键
     * @return 人员实时定位数据
     */
    @Override
    public PlsPersonLocationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询人员实时定位数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 人员实时定位数据分页列表
     */
    @Override
    public TableDataInfo<PlsPersonLocationVo> queryPageList(PlsPersonLocationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsPersonLocation> lqw = buildQueryWrapper(bo);
        Page<PlsPersonLocationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的人员实时定位数据列表
     *
     * @param bo 查询条件
     * @return 人员实时定位数据列表
     */
    @Override
    public List<PlsPersonLocationVo> queryList(PlsPersonLocationBo bo) {
        LambdaQueryWrapper<PlsPersonLocation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PlsPersonLocation> buildQueryWrapper(PlsPersonLocationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsPersonLocation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsPersonLocation::getId);
        lqw.eq(bo.getPersonId() != null, PlsPersonLocation::getPersonId, bo.getPersonId());
        lqw.like(StringUtils.isNotBlank(bo.getPersonName()), PlsPersonLocation::getPersonName, bo.getPersonName());
        lqw.eq(bo.getPersonType() != null, PlsPersonLocation::getPersonType, bo.getPersonType());
        lqw.eq(bo.getTime() != null, PlsPersonLocation::getTime, bo.getTime());
        lqw.eq(bo.getFloorNo() != null, PlsPersonLocation::getFloorNo, bo.getFloorNo());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsPersonLocation::getGeo, bo.getGeo());
        lqw.eq(bo.getAltitude() != null, PlsPersonLocation::getAltitude, bo.getAltitude());
        lqw.eq(bo.getSpeed() != null, PlsPersonLocation::getSpeed, bo.getSpeed());
        lqw.eq(StringUtils.isNotBlank(bo.getDirection()), PlsPersonLocation::getDirection, bo.getDirection());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsPersonLocation::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增人员实时定位数据
     *
     * @param bo 人员实时定位数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsPersonLocationBo bo) {
        PlsPersonLocation add = MapstructUtils.convert(bo, PlsPersonLocation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改人员实时定位数据
     *
     * @param bo 人员实时定位数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsPersonLocationBo bo) {
        PlsPersonLocation update = MapstructUtils.convert(bo, PlsPersonLocation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsPersonLocation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除人员实时定位数据信息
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
