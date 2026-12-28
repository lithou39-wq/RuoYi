package org.dromara.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.domain.BaseDanger;
import org.dromara.domain.PrevRiskUnit;
import org.dromara.domain.PrevRiskUnitStop;
import org.dromara.domain.bo.PrevRiskUnitStopBo;
import org.dromara.domain.vo.PrevRiskUnitStopVo;
import org.dromara.mapper.BaseDangerMapper;
import org.dromara.mapper.PrevRiskUnitMapper;
import org.dromara.mapper.PrevRiskUnitStopMapper;
import org.dromara.service.IPrevRiskUnitStopService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 停用/检修记录Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskUnitStopServiceImpl implements IPrevRiskUnitStopService {

    private final PrevRiskUnitStopMapper baseMapper;
    private final DeptService deptService;
    private final PrevRiskUnitMapper prevRiskUnitMapper;
    private final BaseDangerMapper baseDangerMapper;

    /**
     * 查询停用/检修记录
     *
     * @param id 主键
     * @return 停用/检修记录
     */
    @Override
    public PrevRiskUnitStopVo queryById(Long id){
        PrevRiskUnitStopVo prevRiskUnitStopVo = baseMapper.selectVoById(id);
        fillExtraFields(prevRiskUnitStopVo);
        return prevRiskUnitStopVo;
    }

    /**
     * 分页查询停用/检修记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 停用/检修记录分页列表
     */
    @Override
    public TableDataInfo<PrevRiskUnitStopVo> queryPageList(PrevRiskUnitStopBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskUnitStop> lqw = buildQueryWrapper(bo);
        Page<PrevRiskUnitStopVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        fillExtraFields(result.getRecords());
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的停用/检修记录列表
     *
     * @param bo 查询条件
     * @return 停用/检修记录列表
     */
    @Override
    public List<PrevRiskUnitStopVo> queryList(PrevRiskUnitStopBo bo) {
        LambdaQueryWrapper<PrevRiskUnitStop> lqw = buildQueryWrapper(bo);
        List<PrevRiskUnitStopVo> list = baseMapper.selectVoList(lqw);
        fillExtraFields(list);
        return list;
    }

    /**
     * 批量填充额外字段
     */
    @Override
    public void fillExtraFields(Collection<PrevRiskUnitStopVo> vos) {
        if (CollUtil.isEmpty(vos)) {
            return;
        }
        Set<Long> deptIds = new HashSet<>();
        Set<Long> unitIds = new HashSet<>();
        Set<Long> dangerIds = new HashSet<>();

        for (PrevRiskUnitStopVo vo : vos) {
            if (vo.getDeptId() != null) deptIds.add(vo.getDeptId());
            if (vo.getRiskUnitId() != null) unitIds.add(vo.getRiskUnitId());
            if (vo.getDangerId() != null) dangerIds.add(vo.getDangerId());
        }

        Map<Long, String> deptMap = deptIds.isEmpty() ? Map.of() : deptService.selectDeptNamesByIds(new ArrayList<>(deptIds));
        Map<Long, PrevRiskUnit> unitMap = unitIds.isEmpty() ? Map.of() :
            prevRiskUnitMapper.selectList(Wrappers.lambdaQuery(PrevRiskUnit.class).in(PrevRiskUnit::getId, unitIds))
                .stream().collect(Collectors.toMap(PrevRiskUnit::getId, u -> u, (k1, k2) -> k1));
        Map<Long, BaseDanger> dangerMap = dangerIds.isEmpty() ? Map.of() :
            baseDangerMapper.selectList(Wrappers.lambdaQuery(BaseDanger.class).in(BaseDanger::getId, dangerIds))
                .stream().collect(Collectors.toMap(BaseDanger::getId, d -> d, (k1, k2) -> k1));

        for (PrevRiskUnitStopVo vo : vos) {
            vo.setDeptName(deptMap.get(vo.getDeptId()));
            PrevRiskUnit unit = unitMap.get(vo.getRiskUnitId());
            if (unit != null) {
                vo.setRiskUnitName(unit.getRiskUnitName());
                vo.setUnitStatus(unit.getStatus());
            }
            BaseDanger danger = dangerMap.get(vo.getDangerId());
            if (danger != null) {
                vo.setHazardCode(danger.getHazardCode());
                vo.setHazardName(danger.getHazardName());
            }
        }
    }

    /**
     * 填充额外字段
     */
    @Override
    public void fillExtraFields(PrevRiskUnitStopVo vo) {
        if (vo != null) {
            fillExtraFields(Collections.singletonList(vo));
        }
    }

    private LambdaQueryWrapper<PrevRiskUnitStop> buildQueryWrapper(PrevRiskUnitStopBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskUnitStop> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskUnitStop::getId);
        lqw.eq(bo.getDangerId() != null, PrevRiskUnitStop::getDangerId, bo.getDangerId());
        lqw.eq(bo.getRiskUnitId() != null, PrevRiskUnitStop::getRiskUnitId, bo.getRiskUnitId());
        lqw.eq(bo.getStopStartTime() != null, PrevRiskUnitStop::getStopStartTime, bo.getStopStartTime());
        lqw.eq(bo.getStopEndTime() != null, PrevRiskUnitStop::getStopEndTime, bo.getStopEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getStopReason()), PrevRiskUnitStop::getStopReason, bo.getStopReason());
        lqw.eq(bo.getDeptId() != null, PrevRiskUnitStop::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskUnitStop::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增停用/检修记录
     *
     * @param bo 停用/检修记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskUnitStopBo bo) {
        PrevRiskUnitStop add = MapstructUtils.convert(bo, PrevRiskUnitStop.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改停用/检修记录
     *
     * @param bo 停用/检修记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskUnitStopBo bo) {
        PrevRiskUnitStop update = MapstructUtils.convert(bo, PrevRiskUnitStop.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskUnitStop entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除停用/检修记录信息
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
