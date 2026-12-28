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
import org.dromara.domain.vo.BaseSdsVo;
import org.dromara.domain.vo.BaseWarehouseAreaVo;

import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseWarehouseBo;
import org.dromara.domain.vo.BaseWarehouseVo;
import org.dromara.domain.BaseWarehouse;
import org.dromara.mapper.BaseWarehouseMapper;
import org.dromara.service.IBaseWarehouseService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 仓库Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseWarehouseServiceImpl implements IBaseWarehouseService {

    private final BaseWarehouseMapper baseMapper;
    private final DeptService deptService;
    private final BaseDangerServiceImpl baseDangerService;
    private final BaseWarehouseAreaServiceImpl baseWarehouseAreaService;
    private final BaseSdsServiceImpl baseSdsService;
    /**
     * 查询仓库
     *
     * @param id 主键
     * @return 仓库
     */
    @Override
    public BaseWarehouseVo queryById(Long id){
        BaseWarehouseVo baseWarehouseVo = baseMapper.selectVoById(id);
        fillExtraFields(baseWarehouseVo);
        return baseWarehouseVo;
    }

    /**
     * 分页查询仓库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 仓库分页列表
     */
    @Override
    public TableDataInfo<BaseWarehouseVo> queryPageList(BaseWarehouseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseWarehouse> lqw = buildQueryWrapper(bo);
        Page<BaseWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的仓库列表
     *
     * @param bo 查询条件
     * @return 仓库列表
     */
    @Override
    public List<BaseWarehouseVo> queryList(BaseWarehouseBo bo) {
        LambdaQueryWrapper<BaseWarehouse> lqw = buildQueryWrapper(bo);
        List<BaseWarehouseVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段
     */
    private void fillExtraFields(BaseWarehouseVo vo) {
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
        if (vo.getWarehouseAreaId() != null) {
            BaseWarehouseAreaVo baseWarehouseAreaVo = baseWarehouseAreaService.queryById(vo.getWarehouseAreaId());
            if (baseWarehouseAreaVo != null) {
                vo.setWarehouseAreaName(baseWarehouseAreaVo.getWarehouseAreaName());
            }
        }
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

    private LambdaQueryWrapper<BaseWarehouse> buildQueryWrapper(BaseWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseWarehouse::getId);
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), BaseWarehouse::getWarehouseName, bo.getWarehouseName());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseNo()), BaseWarehouse::getWarehouseNo, bo.getWarehouseNo());
        lqw.eq(bo.getWarehouseAreaId() != null, BaseWarehouse::getWarehouseAreaId, bo.getWarehouseAreaId());
        lqw.eq(bo.getDangerId() != null, BaseWarehouse::getDangerId, bo.getDangerId());
        lqw.eq(bo.getBuildDate() != null, BaseWarehouse::getBuildDate, bo.getBuildDate());
        lqw.eq(bo.getStartDate() != null, BaseWarehouse::getStartDate, bo.getStartDate());
        lqw.eq(bo.getDesignCapacity() != null, BaseWarehouse::getDesignCapacity, bo.getDesignCapacity());
        lqw.eq(bo.getStorageArea() != null, BaseWarehouse::getStorageArea, bo.getStorageArea());
        lqw.eq(bo.getRunningStatus() != null, BaseWarehouse::getRunningStatus, bo.getRunningStatus());
        lqw.eq(bo.getFirewallStatus() != null, BaseWarehouse::getFirewallStatus, bo.getFirewallStatus());
        lqw.eq(bo.getFloorNum() != null, BaseWarehouse::getFloorNum, bo.getFloorNum());
        lqw.eq(bo.getWarehouseForm() != null, BaseWarehouse::getWarehouseForm, bo.getWarehouseForm());
        lqw.eq(bo.getWarehouseStructure() != null, BaseWarehouse::getWarehouseStructure, bo.getWarehouseStructure());
        lqw.eq(StringUtils.isNotBlank(bo.getUseType()), BaseWarehouse::getUseType, bo.getUseType());
        lqw.eq(StringUtils.isNotBlank(bo.getManager()), BaseWarehouse::getManager, bo.getManager());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), BaseWarehouse::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseWarehouse::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getLocation()), BaseWarehouse::getLocation, bo.getLocation());
        lqw.eq(bo.getDeptId() != null, BaseWarehouse::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseWarehouse::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增仓库
     *
     * @param bo 仓库
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseWarehouseBo bo) {
        BaseWarehouse add = MapstructUtils.convert(bo, BaseWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改仓库
     *
     * @param bo 仓库
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseWarehouseBo bo) {
        BaseWarehouse update = MapstructUtils.convert(bo, BaseWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除仓库信息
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
