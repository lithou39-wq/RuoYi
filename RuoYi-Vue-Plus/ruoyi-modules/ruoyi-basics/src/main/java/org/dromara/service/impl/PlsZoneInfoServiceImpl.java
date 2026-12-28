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
import org.dromara.domain.bo.PlsZoneInfoBo;
import org.dromara.domain.vo.PlsZoneInfoVo;
import org.dromara.domain.PlsZoneInfo;
import org.dromara.mapper.PlsZoneInfoMapper;
import org.dromara.service.IPlsZoneInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 区域边界信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-30
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PlsZoneInfoServiceImpl implements IPlsZoneInfoService {

    private final PlsZoneInfoMapper baseMapper;

    /**
     * 查询区域边界信息
     *
     * @param id 主键
     * @return 区域边界信息
     */
    @Override
    public PlsZoneInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询区域边界信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 区域边界信息分页列表
     */
    @Override
    public TableDataInfo<PlsZoneInfoVo> queryPageList(PlsZoneInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PlsZoneInfo> lqw = buildQueryWrapper(bo);
        Page<PlsZoneInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的区域边界信息列表
     *
     * @param bo 查询条件
     * @return 区域边界信息列表
     */
    @Override
    public List<PlsZoneInfoVo> queryList(PlsZoneInfoBo bo) {
        LambdaQueryWrapper<PlsZoneInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PlsZoneInfo> buildQueryWrapper(PlsZoneInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PlsZoneInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PlsZoneInfo::getId);
        lqw.like(StringUtils.isNotBlank(bo.getZoneName()), PlsZoneInfo::getZoneName, bo.getZoneName());
        lqw.eq(bo.getZoneType() != null, PlsZoneInfo::getZoneType, bo.getZoneType());
        lqw.eq(StringUtils.isNotBlank(bo.getLeader()), PlsZoneInfo::getLeader, bo.getLeader());
        lqw.eq(StringUtils.isNotBlank(bo.getLeaderTel()), PlsZoneInfo::getLeaderTel, bo.getLeaderTel());
        lqw.eq(StringUtils.isNotBlank(bo.getGeo()), PlsZoneInfo::getGeo, bo.getGeo());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PlsZoneInfo::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增区域边界信息
     *
     * @param bo 区域边界信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PlsZoneInfoBo bo) {
        PlsZoneInfo add = MapstructUtils.convert(bo, PlsZoneInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改区域边界信息
     *
     * @param bo 区域边界信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PlsZoneInfoBo bo) {
        PlsZoneInfo update = MapstructUtils.convert(bo, PlsZoneInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PlsZoneInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除区域边界信息信息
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
