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
import org.dromara.domain.bo.EmeEmeProtectionPlaceBo;
import org.dromara.domain.vo.EmeEmeProtectionPlaceVo;
import org.dromara.domain.EmeEmeProtectionPlace;
import org.dromara.mapper.EmeEmeProtectionPlaceMapper;
import org.dromara.service.IEmeEmeProtectionPlaceService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 重点防护目标Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeProtectionPlaceServiceImpl implements IEmeEmeProtectionPlaceService {

    private final EmeEmeProtectionPlaceMapper baseMapper;

    /**
     * 查询重点防护目标
     *
     * @param id 主键
     * @return 重点防护目标
     */
    @Override
    public EmeEmeProtectionPlaceVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询重点防护目标列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 重点防护目标分页列表
     */
    @Override
    public TableDataInfo<EmeEmeProtectionPlaceVo> queryPageList(EmeEmeProtectionPlaceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeProtectionPlace> lqw = buildQueryWrapper(bo);
        Page<EmeEmeProtectionPlaceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的重点防护目标列表
     *
     * @param bo 查询条件
     * @return 重点防护目标列表
     */
    @Override
    public List<EmeEmeProtectionPlaceVo> queryList(EmeEmeProtectionPlaceBo bo) {
        LambdaQueryWrapper<EmeEmeProtectionPlace> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeProtectionPlace> buildQueryWrapper(EmeEmeProtectionPlaceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeProtectionPlace> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeProtectionPlace::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getPlaceCode()), EmeEmeProtectionPlace::getPlaceCode, bo.getPlaceCode());
        lqw.like(StringUtils.isNotBlank(bo.getPlaceName()), EmeEmeProtectionPlace::getPlaceName, bo.getPlaceName());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeProtectionPlace::getAreaCode, bo.getAreaCode());
        lqw.eq(bo.getPlaceType() != null, EmeEmeProtectionPlace::getPlaceType, bo.getPlaceType());
        lqw.eq(bo.getPopulationDensity() != null, EmeEmeProtectionPlace::getPopulationDensity, bo.getPopulationDensity());
        lqw.eq(bo.getIsKeyPlace() != null, EmeEmeProtectionPlace::getIsKeyPlace, bo.getIsKeyPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeProtectionPlace::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeProtectionPlace::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeProtectionPlace::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeProtectionPlace::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeProtectionPlace::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增重点防护目标
     *
     * @param bo 重点防护目标
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeProtectionPlaceBo bo) {
        EmeEmeProtectionPlace add = MapstructUtils.convert(bo, EmeEmeProtectionPlace.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改重点防护目标
     *
     * @param bo 重点防护目标
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeProtectionPlaceBo bo) {
        EmeEmeProtectionPlace update = MapstructUtils.convert(bo, EmeEmeProtectionPlace.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeProtectionPlace entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除重点防护目标信息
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
