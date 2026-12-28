package org.dromara.service.impl;

import org.dromara.common.core.service.DictService;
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
import org.dromara.domain.bo.UtilitiesStatisticsBo;
import org.dromara.domain.vo.UtilitiesStatisticsVo;
import org.dromara.domain.UtilitiesStatistics;
import org.dromara.mapper.UtilitiesStatisticsMapper;
import org.dromara.service.IUtilitiesStatisticsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 公用工程汇总统计数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UtilitiesStatisticsServiceImpl implements IUtilitiesStatisticsService {

    private final UtilitiesStatisticsMapper baseMapper;
    private final DictService dictService;

    /**
     * 查询公用工程汇总统计数据
     *
     * @param id 主键
     * @return 公用工程汇总统计数据
     */
    @Override
    public UtilitiesStatisticsVo queryById(Long id){
        UtilitiesStatisticsVo vo = baseMapper.selectVoById(id);
        fillSCucleName(vo);
        return vo;
    }

    /**
     * 分页查询公用工程汇总统计数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公用工程汇总统计数据分页列表
     */
    @Override
    public TableDataInfo<UtilitiesStatisticsVo> queryPageList(UtilitiesStatisticsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UtilitiesStatistics> lqw = buildQueryWrapper(bo);
        Page<UtilitiesStatisticsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(this::fillSCucleName);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的公用工程汇总统计数据列表
     *
     * @param bo 查询条件
     * @return 公用工程汇总统计数据列表
     */
    @Override
    public List<UtilitiesStatisticsVo> queryList(UtilitiesStatisticsBo bo) {
        LambdaQueryWrapper<UtilitiesStatistics> lqw = buildQueryWrapper(bo);
        List<UtilitiesStatisticsVo> list = baseMapper.selectVoList(lqw);
        list.forEach(this::fillSCucleName);
        return list;
    }

    private void fillSCucleName(UtilitiesStatisticsVo vo) {
        if (vo != null && vo.getSCucle() != null) {
            vo.setSCucleName(dictService.getDictLabel("utilities_statistics_s_cucle", String.valueOf(vo.getSCucle())));
        }
    }

    private LambdaQueryWrapper<UtilitiesStatistics> buildQueryWrapper(UtilitiesStatisticsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UtilitiesStatistics> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UtilitiesStatistics::getId);
        lqw.eq(bo.getStatisticsDate() != null, UtilitiesStatistics::getStatisticsDate, bo.getStatisticsDate());
        lqw.eq(StringUtils.isNotBlank(bo.getConsumptionCode()), UtilitiesStatistics::getConsumptionCode, bo.getConsumptionCode());
        lqw.eq(bo.getSCucle() != null, UtilitiesStatistics::getSCucle, bo.getSCucle());
        lqw.eq(bo.getConsumptionWater() != null, UtilitiesStatistics::getConsumptionWater, bo.getConsumptionWater());
        lqw.eq(bo.getConsumptionWire() != null, UtilitiesStatistics::getConsumptionWire, bo.getConsumptionWire());
        lqw.eq(bo.getConsumptionCoal() != null, UtilitiesStatistics::getConsumptionCoal, bo.getConsumptionCoal());
        lqw.eq(bo.getConsumptionGas() != null, UtilitiesStatistics::getConsumptionGas, bo.getConsumptionGas());
        lqw.eq(bo.getConsumptionHeat() != null, UtilitiesStatistics::getConsumptionHeat, bo.getConsumptionHeat());
        lqw.eq(bo.getConsumptionEc() != null, UtilitiesStatistics::getConsumptionEc, bo.getConsumptionEc());
        lqw.eq(bo.getConsumptionRwater() != null, UtilitiesStatistics::getConsumptionRwater, bo.getConsumptionRwater());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), UtilitiesStatistics::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增公用工程汇总统计数据
     *
     * @param bo 公用工程汇总统计数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UtilitiesStatisticsBo bo) {
        UtilitiesStatistics add = MapstructUtils.convert(bo, UtilitiesStatistics.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改公用工程汇总统计数据
     *
     * @param bo 公用工程汇总统计数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UtilitiesStatisticsBo bo) {
        UtilitiesStatistics update = MapstructUtils.convert(bo, UtilitiesStatistics.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UtilitiesStatistics entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除公用工程汇总统计数据信息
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
