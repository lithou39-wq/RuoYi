package org.dromara.service.impl;

import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.BaseTankVo;

import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseTankAreaBo;
import org.dromara.domain.vo.BaseTankAreaVo;
import org.dromara.domain.BaseTankArea;
import org.dromara.mapper.BaseTankAreaMapper;
import org.dromara.service.IBaseTankAreaService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 罐区Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseTankAreaServiceImpl implements IBaseTankAreaService {

    private final BaseTankAreaMapper baseMapper;
    private final DeptService deptService;
    private final BaseDangerServiceImpl baseDangerService;

    /**
     * 查询罐区
     *
     * @param id 主键
     * @return 罐区
     */
    @Override
    public BaseTankAreaVo queryById(Long id){
        BaseTankAreaVo baseTankAreaVo = baseMapper.selectVoById(id);
        fillExtraFields(baseTankAreaVo);
        return baseTankAreaVo;
    }

    /**
     * 分页查询罐区列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 罐区分页列表
     */
    @Override
    public TableDataInfo<BaseTankAreaVo> queryPageList(BaseTankAreaBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseTankArea> lqw = buildQueryWrapper(bo);
        Page<BaseTankAreaVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的罐区列表
     *
     * @param bo 查询条件
     * @return 罐区列表
     */
    @Override
    public List<BaseTankAreaVo> queryList(BaseTankAreaBo bo) {
        LambdaQueryWrapper<BaseTankArea> lqw = buildQueryWrapper(bo);
        List<BaseTankAreaVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseTankAreaVo vo) {
        if (vo == null) {
            return;
        }
        if (vo.getDeptId() != null) {
            String s = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(s);
        }
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
    }

    private LambdaQueryWrapper<BaseTankArea> buildQueryWrapper(BaseTankAreaBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseTankArea> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseTankArea::getId);
        lqw.eq(bo.getDangerId() != null, BaseTankArea::getDangerId, bo.getDangerId());
        lqw.eq(StringUtils.isNotBlank(bo.getTankAreaCode()), BaseTankArea::getTankAreaCode, bo.getTankAreaCode());
        lqw.like(StringUtils.isNotBlank(bo.getTankAreaName()), BaseTankArea::getTankAreaName, bo.getTankAreaName());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseTankArea::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getEnvironmentFunctionZone()), BaseTankArea::getEnvironmentFunctionZone, bo.getEnvironmentFunctionZone());
        lqw.eq(bo.getLoadingUnloadingMethod() != null, BaseTankArea::getLoadingUnloadingMethod, bo.getLoadingUnloadingMethod());
        lqw.eq(bo.getFireAccessPathPresent() != null, BaseTankArea::getFireAccessPathPresent, bo.getFireAccessPathPresent());
        lqw.eq(bo.getContainmentWallPresent() != null, BaseTankArea::getContainmentWallPresent, bo.getContainmentWallPresent());
        lqw.eq(bo.getStorageAreaNum() != null, BaseTankArea::getStorageAreaNum, bo.getStorageAreaNum());
        lqw.eq(bo.getTotalTankCapacity() != null, BaseTankArea::getTotalTankCapacity, bo.getTotalTankCapacity());
        lqw.eq(bo.getStorageAreaSize() != null, BaseTankArea::getStorageAreaSize, bo.getStorageAreaSize());
        lqw.eq(bo.getRegularStorageAmount() != null, BaseTankArea::getRegularStorageAmount, bo.getRegularStorageAmount());
        lqw.eq(bo.getMinimumTankSpacing() != null, BaseTankArea::getMinimumTankSpacing, bo.getMinimumTankSpacing());
        lqw.eq(bo.getContainmentWallArea() != null, BaseTankArea::getContainmentWallArea, bo.getContainmentWallArea());
        lqw.eq(bo.getContainmentWallLength() != null, BaseTankArea::getContainmentWallLength, bo.getContainmentWallLength());
        lqw.eq(bo.getContainmentWallHeight() != null, BaseTankArea::getContainmentWallHeight, bo.getContainmentWallHeight());
        lqw.eq(bo.getFireRisk() != null, BaseTankArea::getFireRisk, bo.getFireRisk());
        lqw.eq(bo.getRiskLevel() != null, BaseTankArea::getRiskLevel, bo.getRiskLevel());
        lqw.eq(bo.getDeptId() != null, BaseTankArea::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseTankArea::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增罐区
     *
     * @param bo 罐区
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseTankAreaBo bo) {
        BaseTankArea add = MapstructUtils.convert(bo, BaseTankArea.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改罐区
     *
     * @param bo 罐区
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseTankAreaBo bo) {
        BaseTankArea update = MapstructUtils.convert(bo, BaseTankArea.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseTankArea entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除罐区信息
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
