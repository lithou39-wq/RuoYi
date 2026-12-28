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
import org.dromara.domain.BaseTankArea;
import org.dromara.domain.vo.BaseDangerVo;
import org.dromara.domain.vo.BaseSdsVo;
import org.dromara.domain.vo.BaseTankAreaVo;

import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseTankBo;
import org.dromara.domain.vo.BaseTankVo;
import org.dromara.domain.BaseTank;
import org.dromara.mapper.BaseTankMapper;
import org.dromara.service.IBaseTankService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 储罐Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-12
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseTankServiceImpl implements IBaseTankService {

    private final BaseTankMapper baseMapper;
    private final DeptService deptService;
    private final BaseTankAreaServiceImpl baseTankAreaService;
    private final BaseDangerServiceImpl baseDangerService;
    private final BaseSdsServiceImpl baseSdsService;
    /**
     * 查询储罐
     *
     * @param id 主键
     * @return 储罐
     */
    @Override
    public BaseTankVo queryById(Long id){
        BaseTankVo baseTankVo = baseMapper.selectVoById(id);
        if (baseTankVo != null) {
            fillExtraFields(baseTankVo);
        }
        return baseTankVo;
    }

    /**
     * 分页查询储罐列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 储罐分页列表
     */
    @Override
    public TableDataInfo<BaseTankVo> queryPageList(BaseTankBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseTank> lqw = buildQueryWrapper(bo);
        Page<BaseTankVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的储罐列表
     *
     * @param bo 查询条件
     * @return 储罐列表
     */
    @Override
    public List<BaseTankVo> queryList(BaseTankBo bo) {
        LambdaQueryWrapper<BaseTank> lqw = buildQueryWrapper(bo);
        List<BaseTankVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段信息
     * 统一管理返回数据的额外字段补充逻辑
     *
     * @param vo 储罐VO对象
     */
    private void fillExtraFields(BaseTankVo vo) {
        // 填充部门名称
        if (vo.getDeptId() != null) {
            String deptName = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(deptName);
        }
        // 填充罐区名称
        if (vo.getTankAreaId() != null) {
            BaseTankAreaVo baseTankAreaVo = baseTankAreaService.queryById(vo.getTankAreaId());
            if (baseTankAreaVo != null) {
                vo.setTankAreaName(baseTankAreaVo.getTankAreaName());
            }
        }
        // 填充危险源名称
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
        // 填充 SDS 名称
        if (!StringUtils.isEmpty(vo.getSdsId())) {
            String[] split = vo.getSdsId().split(",");
            StringBuilder stringBuilder = new StringBuilder();
            for (String s : split) {
                BaseSdsVo baseSdsVo = baseSdsService.queryById(Long.parseLong(s));
                if (baseSdsVo != null) {
                    stringBuilder.append(baseSdsVo.getSdsName()).append(",");
                }
            }
            if (!stringBuilder.isEmpty()) {
                vo.setSdsName(stringBuilder.substring(0, stringBuilder.length() - 1));
            }
        }
    }

    private LambdaQueryWrapper<BaseTank> buildQueryWrapper(BaseTankBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseTank> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseTank::getId);
        lqw.like(StringUtils.isNotBlank(bo.getTankName()), BaseTank::getTankName, bo.getTankName());
        lqw.eq(StringUtils.isNotBlank(bo.getTankCode()), BaseTank::getTankCode, bo.getTankCode());
        lqw.eq(bo.getTankAreaId() != null, BaseTank::getTankAreaId, bo.getTankAreaId());
        lqw.eq(bo.getTankType() != null, BaseTank::getTankType, bo.getTankType());
        lqw.eq(bo.getTankLocationCategory() != null, BaseTank::getTankLocationCategory, bo.getTankLocationCategory());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkingTemperatureRange()), BaseTank::getWorkingTemperatureRange, bo.getWorkingTemperatureRange());
        lqw.eq(bo.getDangerId() != null, BaseTank::getDangerId, bo.getDangerId());
        lqw.eq(StringUtils.isNotBlank(bo.getLoadingUnloadingMethod()), BaseTank::getLoadingUnloadingMethod, bo.getLoadingUnloadingMethod());
        lqw.eq(bo.getContainmentWallPresent() != null, BaseTank::getContainmentWallPresent, bo.getContainmentWallPresent());
        lqw.eq(bo.getMaterialCategory() != null, BaseTank::getMaterialCategory, bo.getMaterialCategory());
        lqw.eq(bo.getMediumStatus() != null, BaseTank::getMediumStatus, bo.getMediumStatus());
        lqw.eq(bo.getTankForm() != null, BaseTank::getTankForm, bo.getTankForm());
        lqw.eq(bo.getTankCapacity() != null, BaseTank::getTankCapacity, bo.getTankCapacity());
        lqw.eq(bo.getReserves() != null, BaseTank::getReserves, bo.getReserves());
        lqw.eq(bo.getTemperatureMax() != null, BaseTank::getTemperatureMax, bo.getTemperatureMax());
        lqw.eq(bo.getPressureMax() != null, BaseTank::getPressureMax, bo.getPressureMax());
        lqw.eq(bo.getPressureDesign() != null, BaseTank::getPressureDesign, bo.getPressureDesign());
        lqw.eq(bo.getLiquidLevel() != null, BaseTank::getLiquidLevel, bo.getLiquidLevel());
        lqw.eq(bo.getLiquidMaxLevel() != null, BaseTank::getLiquidMaxLevel, bo.getLiquidMaxLevel());
        lqw.eq(bo.getReservesNow() != null, BaseTank::getReservesNow, bo.getReservesNow());
        lqw.eq(bo.getPressureDesignMax() != null, BaseTank::getPressureDesignMax, bo.getPressureDesignMax());
        lqw.eq(bo.getDesignTemperatureMandatory() != null, BaseTank::getDesignTemperatureMandatory, bo.getDesignTemperatureMandatory());
        lqw.eq(bo.getTemperatureMin() != null, BaseTank::getTemperatureMin, bo.getTemperatureMin());
        lqw.eq(bo.getContainmentWallArea() != null, BaseTank::getContainmentWallArea, bo.getContainmentWallArea());
        lqw.eq(bo.getActualOperatingTemperature() != null, BaseTank::getActualOperatingTemperature, bo.getActualOperatingTemperature());
        lqw.eq(bo.getActualOperatingPressure() != null, BaseTank::getActualOperatingPressure, bo.getActualOperatingPressure());
        lqw.eq(bo.getBuildDate() != null, BaseTank::getBuildDate, bo.getBuildDate());
        lqw.eq(bo.getUseDate() != null, BaseTank::getUseDate, bo.getUseDate());
        lqw.eq(bo.getMaintenanceDate() != null, BaseTank::getMaintenanceDate, bo.getMaintenanceDate());
        lqw.eq(bo.getTemperatureType() != null, BaseTank::getTemperatureType, bo.getTemperatureType());
        lqw.eq(bo.getPressureType() != null, BaseTank::getPressureType, bo.getPressureType());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseTank::getGeo, bo.getGeo());
        lqw.eq(bo.getEquipStatus() != null, BaseTank::getEquipStatus, bo.getEquipStatus());
        lqw.eq(bo.getDeptId() != null, BaseTank::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseTank::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增储罐
     *
     * @param bo 储罐
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseTankBo bo) {
        BaseTank add = MapstructUtils.convert(bo, BaseTank.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改储罐
     *
     * @param bo 储罐
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseTankBo bo) {
        BaseTank update = MapstructUtils.convert(bo, BaseTank.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseTank entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除储罐信息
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
