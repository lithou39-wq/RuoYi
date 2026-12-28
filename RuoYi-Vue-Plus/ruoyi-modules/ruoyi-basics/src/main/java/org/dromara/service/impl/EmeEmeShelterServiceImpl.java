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
import org.dromara.domain.bo.EmeEmeShelterBo;
import org.dromara.domain.vo.EmeEmeShelterVo;
import org.dromara.domain.EmeEmeShelter;
import org.dromara.mapper.EmeEmeShelterMapper;
import org.dromara.service.IEmeEmeShelterService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 应急避难场所Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-25
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeShelterServiceImpl implements IEmeEmeShelterService {

    private final EmeEmeShelterMapper baseMapper;

    /**
     * 查询应急避难场所
     *
     * @param id 主键
     * @return 应急避难场所
     */
    @Override
    public EmeEmeShelterVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询应急避难场所列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 应急避难场所分页列表
     */
    @Override
    public TableDataInfo<EmeEmeShelterVo> queryPageList(EmeEmeShelterBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeShelter> lqw = buildQueryWrapper(bo);
        Page<EmeEmeShelterVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的应急避难场所列表
     *
     * @param bo 查询条件
     * @return 应急避难场所列表
     */
    @Override
    public List<EmeEmeShelterVo> queryList(EmeEmeShelterBo bo) {
        LambdaQueryWrapper<EmeEmeShelter> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeShelter> buildQueryWrapper(EmeEmeShelterBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeShelter> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeShelter::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), EmeEmeShelter::getAreaCode, bo.getAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getShelterCode()), EmeEmeShelter::getShelterCode, bo.getShelterCode());
        lqw.like(StringUtils.isNotBlank(bo.getShelterName()), EmeEmeShelter::getShelterName, bo.getShelterName());
        lqw.eq(bo.getShelterLevel() != null, EmeEmeShelter::getShelterLevel, bo.getShelterLevel());
        lqw.eq(bo.getShelterType() != null, EmeEmeShelter::getShelterType, bo.getShelterType());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), EmeEmeShelter::getAddress, bo.getAddress());
        lqw.eq(bo.getCapacity() != null, EmeEmeShelter::getCapacity, bo.getCapacity());
        lqw.eq(bo.getArea() != null, EmeEmeShelter::getArea, bo.getArea());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), EmeEmeShelter::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), EmeEmeShelter::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), EmeEmeShelter::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeShelter::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增应急避难场所
     *
     * @param bo 应急避难场所
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeShelterBo bo) {
        EmeEmeShelter add = MapstructUtils.convert(bo, EmeEmeShelter.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改应急避难场所
     *
     * @param bo 应急避难场所
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeShelterBo bo) {
        EmeEmeShelter update = MapstructUtils.convert(bo, EmeEmeShelter.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeShelter entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除应急避难场所信息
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
