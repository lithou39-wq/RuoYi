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
import org.dromara.domain.bo.PrevRiskDistributionMapBo;
import org.dromara.domain.vo.PrevRiskDistributionMapVo;
import org.dromara.domain.PrevRiskDistributionMap;
import org.dromara.mapper.PrevRiskDistributionMapMapper;
import org.dromara.service.IPrevRiskDistributionMapService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 风险分布图Service业务层处理
 *
 * @author xuxiaoshuo
 * @date 2026-04-17
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevRiskDistributionMapServiceImpl implements IPrevRiskDistributionMapService {

    private final PrevRiskDistributionMapMapper baseMapper;

    /**
     * 查询风险分布图
     *
     * @param id 主键
     * @return 风险分布图
     */
    @Override
    public PrevRiskDistributionMapVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询风险分布图列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险分布图分页列表
     */
    @Override
    public TableDataInfo<PrevRiskDistributionMapVo> queryPageList(PrevRiskDistributionMapBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevRiskDistributionMap> lqw = buildQueryWrapper(bo);
        Page<PrevRiskDistributionMapVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风险分布图列表
     *
     * @param bo 查询条件
     * @return 风险分布图列表
     */
    @Override
    public List<PrevRiskDistributionMapVo> queryList(PrevRiskDistributionMapBo bo) {
        LambdaQueryWrapper<PrevRiskDistributionMap> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PrevRiskDistributionMap> buildQueryWrapper(PrevRiskDistributionMapBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevRiskDistributionMap> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevRiskDistributionMap::getId);
        lqw.like(StringUtils.isNotBlank(bo.getDistributionMapName()), PrevRiskDistributionMap::getDistributionMapName, bo.getDistributionMapName());
        lqw.eq(StringUtils.isNotBlank(bo.getDistributionMapPic()), PrevRiskDistributionMap::getDistributionMapPic, bo.getDistributionMapPic());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevRiskDistributionMap::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增风险分布图
     *
     * @param bo 风险分布图
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevRiskDistributionMapBo bo) {
        PrevRiskDistributionMap add = MapstructUtils.convert(bo, PrevRiskDistributionMap.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改风险分布图
     *
     * @param bo 风险分布图
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevRiskDistributionMapBo bo) {
        PrevRiskDistributionMap update = MapstructUtils.convert(bo, PrevRiskDistributionMap.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevRiskDistributionMap entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风险分布图信息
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
