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
import org.dromara.domain.bo.EmeEmeWarehouseBo;
import org.dromara.domain.vo.EmeEmeWarehouseVo;
import org.dromara.domain.EmeEmeWarehouse;
import org.dromara.mapper.EmeEmeWarehouseMapper;
import org.dromara.service.IEmeEmeWarehouseService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急物资仓库Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeWarehouseServiceImpl implements IEmeEmeWarehouseService {

    private final EmeEmeWarehouseMapper baseMapper;

    /**
     * 查询应急物资仓库
     *
     * @param id 主键
     * @return 应急物资仓库
     */
    @Override
    public EmeEmeWarehouseVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急物资仓库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急物资仓库分页列表
     */
    @Override
    public TableDataInfo<EmeEmeWarehouseVo> queryPageList(EmeEmeWarehouseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeWarehouse> lqw = buildQueryWrapper(bo);
        Page<EmeEmeWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急物资仓库列表
     *
     * @param bo 查询条件
     * @return 应急物资仓库列表
     */
    @Override
    public List<EmeEmeWarehouseVo> queryList(EmeEmeWarehouseBo bo) {
        LambdaQueryWrapper<EmeEmeWarehouse> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeWarehouse> buildQueryWrapper(EmeEmeWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeWarehouse::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseCode()), EmeEmeWarehouse::getWarehouseCode, bo.getWarehouseCode());
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), EmeEmeWarehouse::getWarehouseName, bo.getWarehouseName());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeWarehouse::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getFireRisk() != null, EmeEmeWarehouse::getFireRisk, bo.getFireRisk());
        lqw.eq(bo.getCapacity() != null, EmeEmeWarehouse::getCapacity, bo.getCapacity());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeWarehouse::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeWarehouse::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeWarehouse::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeWarehouse::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeWarehouse::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急物资仓库
     *
     * @param bo 应急物资仓库
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeWarehouseBo bo) {
        EmeEmeWarehouse add = MapstructUtils.convert(bo, EmeEmeWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急物资仓库
     *
     * @param bo 应急物资仓库
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeWarehouseBo bo) {
        EmeEmeWarehouse update = MapstructUtils.convert(bo, EmeEmeWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急物资仓库信息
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
