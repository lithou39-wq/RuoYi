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

import org.springframework.stereotype.Service;
import org.dromara.domain.bo.BaseWarehouseAreaBo;
import org.dromara.domain.vo.BaseWarehouseAreaVo;
import org.dromara.domain.BaseWarehouseArea;
import org.dromara.mapper.BaseWarehouseAreaMapper;
import org.dromara.service.IBaseWarehouseAreaService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 库区Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseWarehouseAreaServiceImpl implements IBaseWarehouseAreaService {

    private final BaseWarehouseAreaMapper baseMapper;
    private final DeptService deptService;
    private final BaseDangerServiceImpl baseDangerService;

    /**
     * 查询库区
     *
     * @param id 主键
     * @return 库区
     */
    @Override
    public BaseWarehouseAreaVo queryById(Long id){
        BaseWarehouseAreaVo baseWarehouseAreaVo = baseMapper.selectVoById(id);
        if (baseWarehouseAreaVo != null) {
            fillExtraFields(baseWarehouseAreaVo);
        }
        return baseWarehouseAreaVo;
    }

    /**
     * 分页查询库区列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 库区分页列表
     */
    @Override
    public TableDataInfo<BaseWarehouseAreaVo> queryPageList(BaseWarehouseAreaBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BaseWarehouseArea> lqw = buildQueryWrapper(bo);
        Page<BaseWarehouseAreaVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillExtraFields);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的库区列表
     *
     * @param bo 查询条件
     * @return 库区列表
     */
    @Override
    public List<BaseWarehouseAreaVo> queryList(BaseWarehouseAreaBo bo) {
        LambdaQueryWrapper<BaseWarehouseArea> lqw = buildQueryWrapper(bo);
        List<BaseWarehouseAreaVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillExtraFields);
        return list;
    }

    /**
     * 填充额外字段信息
     * 统一管理返回数据的额外字段补充逻辑
     *
     * @param vo 库区VO对象
     */
    private void fillExtraFields(BaseWarehouseAreaVo vo) {
        // 填充部门名称
        if (vo.getDeptId() != null) {
            String deptName = deptService.selectDeptNameByIds(vo.getDeptId().toString());
            vo.setDeptName(deptName);
        }
        // 填充危险源名称
        if (vo.getDangerId() != null) {
            BaseDangerVo baseDangerVo = baseDangerService.queryById(vo.getDangerId());
            if (baseDangerVo != null) {
                vo.setHazardName(baseDangerVo.getHazardName());
            }
        }
    }

    private LambdaQueryWrapper<BaseWarehouseArea> buildQueryWrapper(BaseWarehouseAreaBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BaseWarehouseArea> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(BaseWarehouseArea::getId);
        lqw.eq(bo.getDangerId() != null, BaseWarehouseArea::getDangerId, bo.getDangerId());
        lqw.eq(bo.getMinDistance() != null, BaseWarehouseArea::getMinDistance, bo.getMinDistance());
        lqw.eq(bo.getWarehouseHouseCount() != null, BaseWarehouseArea::getWarehouseHouseCount, bo.getWarehouseHouseCount());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), BaseWarehouseArea::getGeo, bo.getGeo());
        lqw.eq(bo.getWarehouseAreaSize() != null, BaseWarehouseArea::getWarehouseAreaSize, bo.getWarehouseAreaSize());
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseAreaName()), BaseWarehouseArea::getWarehouseAreaName, bo.getWarehouseAreaName());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseAreaFunctional()), BaseWarehouseArea::getWarehouseAreaFunctional, bo.getWarehouseAreaFunctional());
        lqw.eq(bo.getWarehouseAreaCode() != null, BaseWarehouseArea::getWarehouseAreaCode, bo.getWarehouseAreaCode());
        lqw.eq(bo.getFireRisk() != null, BaseWarehouseArea::getFireRisk, bo.getFireRisk());
        lqw.eq(bo.getRiskLevel() != null, BaseWarehouseArea::getRiskLevel, bo.getRiskLevel());
        lqw.eq(bo.getDeptId() != null, BaseWarehouseArea::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), BaseWarehouseArea::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增库区
     *
     * @param bo 库区
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BaseWarehouseAreaBo bo) {
        BaseWarehouseArea add = MapstructUtils.convert(bo, BaseWarehouseArea.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改库区
     *
     * @param bo 库区
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BaseWarehouseAreaBo bo) {
        BaseWarehouseArea update = MapstructUtils.convert(bo, BaseWarehouseArea.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BaseWarehouseArea entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除库区信息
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
