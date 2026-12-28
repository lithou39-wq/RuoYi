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
import org.dromara.domain.bo.EmeEmeMaterialBo;
import org.dromara.domain.vo.EmeEmeMaterialVo;
import org.dromara.domain.EmeEmeMaterial;
import org.dromara.mapper.EmeEmeMaterialMapper;
import org.dromara.service.IEmeEmeMaterialService;

import java.util.*;
import java.util.stream.Collectors;
import cn.hutool.core.collection.CollUtil;
import org.dromara.common.core.service.DeptService;
import org.dromara.mapper.EmeEmeWarehouseMapper;
import org.dromara.mapper.EmeEmeTeamMapper;
import org.dromara.domain.EmeEmeWarehouse;
import org.dromara.domain.EmeEmeTeam;

/**
 * 应急物资信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeMaterialServiceImpl implements IEmeEmeMaterialService {

    private final EmeEmeMaterialMapper baseMapper;
    private final EmeEmeWarehouseMapper warehouseMapper;
    private final EmeEmeTeamMapper teamMapper;

    /**
     * 查询应急物资信息
     *
     * @param id 主键
     * @return 应急物资信息
     */
    @Override
    public EmeEmeMaterialVo queryById(Long id){
        EmeEmeMaterialVo vo = baseMapper.selectVoById(id);
        fillExtraFields(vo);
        return vo;
    }

    /**
     * 分页查询应急物资信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急物资信息分页列表
     */
    @Override
    public TableDataInfo<EmeEmeMaterialVo> queryPageList(EmeEmeMaterialBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeMaterial> lqw = buildQueryWrapper(bo);
        Page<EmeEmeMaterialVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急物资信息列表
     *
     * @param bo 查询条件
     * @return 应急物资信息列表
     */
    @Override
    public List<EmeEmeMaterialVo> queryList(EmeEmeMaterialBo bo) {
        LambdaQueryWrapper<EmeEmeMaterial> lqw = buildQueryWrapper(bo);
        List<EmeEmeMaterialVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    public void fillExtraFields(Collection<EmeEmeMaterialVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> warehouseIds = new HashSet<>();
        Set<Long> teamIds = new HashSet<>();
        Set<Long> deptIds = new HashSet<>();

        for (EmeEmeMaterialVo vo : vos) {
            if (vo.getEmeWarehouseId() != null) warehouseIds.add(vo.getEmeWarehouseId());
            if (vo.getEmeTeamId() != null) teamIds.add(vo.getEmeTeamId());
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
        }

        Map<Long, String> warehouseMap = warehouseIds.isEmpty() ? Map.of() :
            warehouseMapper.selectList(Wrappers.lambdaQuery(EmeEmeWarehouse.class).in(EmeEmeWarehouse::getId, warehouseIds))
                .stream().collect(Collectors.toMap(EmeEmeWarehouse::getId, EmeEmeWarehouse::getWarehouseName, (k1, k2) -> k1));

        Map<Long, String> teamMap = teamIds.isEmpty() ? Map.of() :
            teamMapper.selectList(Wrappers.lambdaQuery(EmeEmeTeam.class).in(EmeEmeTeam::getId, teamIds))
                .stream().collect(Collectors.toMap(EmeEmeTeam::getId, EmeEmeTeam::getUnitName, (k1, k2) -> k1));

        for (EmeEmeMaterialVo vo : vos) {
            vo.setEmeWarehouseName(warehouseMap.get(vo.getEmeWarehouseId()));
            vo.setEmeTeamName(teamMap.get(vo.getEmeTeamId()));
        }
    }

    public void fillExtraFields(EmeEmeMaterialVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<EmeEmeMaterial> buildQueryWrapper(EmeEmeMaterialBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeMaterial> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeMaterial::getId);
        lqw.like(StringUtils.isNotBlank(bo.getMaterialName()), EmeEmeMaterial::getMaterialName, bo.getMaterialName());
        lqw.eq(StringUtils.isNotBlank(bo.getMaterialCode()), EmeEmeMaterial::getMaterialCode, bo.getMaterialCode());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeMaterial::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getMaterialOneType() != null, EmeEmeMaterial::getMaterialOneType, bo.getMaterialOneType());
        lqw.eq(bo.getMaterialTwoType() != null, EmeEmeMaterial::getMaterialTwoType, bo.getMaterialTwoType());
        lqw.eq(bo.getMaterialUse() != null, EmeEmeMaterial::getMaterialUse, bo.getMaterialUse());
        lqw.eq(bo.getMaterialStatus() != null, EmeEmeMaterial::getMaterialStatus, bo.getMaterialStatus());
        lqw.eq(bo.getNumber() != null, EmeEmeMaterial::getNumber, bo.getNumber());
        lqw.eq(bo.getEmeWarehouseId() != null, EmeEmeMaterial::getEmeWarehouseId, bo.getEmeWarehouseId());
        lqw.eq(bo.getEmeTeamId() != null, EmeEmeMaterial::getEmeTeamId, bo.getEmeTeamId());
        lqw.eq(StringUtils.isNotBlank(bo.getStorageTransportRequirement()), EmeEmeMaterial::getStorageTransportRequirement, bo.getStorageTransportRequirement());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeMaterial::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeMaterial::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeMaterial::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeMaterial::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeMaterial::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急物资信息
     *
     * @param bo 应急物资信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeMaterialBo bo) {
        EmeEmeMaterial add = MapstructUtils.convert(bo, EmeEmeMaterial.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急物资信息
     *
     * @param bo 应急物资信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeMaterialBo bo) {
        EmeEmeMaterial update = MapstructUtils.convert(bo, EmeEmeMaterial.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeMaterial entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急物资信息信息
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
