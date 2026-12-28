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
import org.dromara.domain.bo.TiktTiktGasAnalysisBo;
import org.dromara.domain.vo.TiktTiktGasAnalysisVo;
import org.dromara.domain.TiktTiktGasAnalysis;
import org.dromara.mapper.TiktTiktGasAnalysisMapper;
import org.dromara.service.ITiktTiktGasAnalysisService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 气体分析数据Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktGasAnalysisServiceImpl implements ITiktTiktGasAnalysisService {

    private final TiktTiktGasAnalysisMapper baseMapper;

    /**
     * 查询气体分析数据
     *
     * @param id 主键
     * @return 气体分析数据
     */
    @Override
    public TiktTiktGasAnalysisVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询气体分析数据列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 气体分析数据分页列表
     */
    @Override
    public TableDataInfo<TiktTiktGasAnalysisVo> queryPageList(TiktTiktGasAnalysisBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktGasAnalysis> lqw = buildQueryWrapper(bo);
        Page<TiktTiktGasAnalysisVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的气体分析数据列表
     *
     * @param bo 查询条件
     * @return 气体分析数据列表
     */
    @Override
    public List<TiktTiktGasAnalysisVo> queryList(TiktTiktGasAnalysisBo bo) {
        LambdaQueryWrapper<TiktTiktGasAnalysis> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TiktTiktGasAnalysis> buildQueryWrapper(TiktTiktGasAnalysisBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktGasAnalysis> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktGasAnalysis::getId);
        lqw.eq(bo.getTicketType() != null, TiktTiktGasAnalysis::getTicketType, bo.getTicketType());
        lqw.eq(bo.getTicketId() != null, TiktTiktGasAnalysis::getTicketId, bo.getTicketId());
        lqw.eq(bo.getAnalysisSite() != null, TiktTiktGasAnalysis::getAnalysisSite, bo.getAnalysisSite());
        lqw.eq(StringUtils.isNotBlank(bo.getSampPosition()), TiktTiktGasAnalysis::getSampPosition, bo.getSampPosition());
        lqw.like(StringUtils.isNotBlank(bo.getGasName()), TiktTiktGasAnalysis::getGasName, bo.getGasName());
        lqw.eq(StringUtils.isNotBlank(bo.getEligibility()), TiktTiktGasAnalysis::getEligibility, bo.getEligibility());
        lqw.eq(StringUtils.isNotBlank(bo.getGasCash()), TiktTiktGasAnalysis::getGasCash, bo.getGasCash());
        lqw.eq(bo.getGasType() != null, TiktTiktGasAnalysis::getGasType, bo.getGasType());
        lqw.eq(bo.getSampTime() != null, TiktTiktGasAnalysis::getSampTime, bo.getSampTime());
        lqw.eq(bo.getAnalyticResult() != null, TiktTiktGasAnalysis::getAnalyticResult, bo.getAnalyticResult());
        lqw.eq(StringUtils.isNotBlank(bo.getAssayer()), TiktTiktGasAnalysis::getAssayer, bo.getAssayer());
        lqw.eq(StringUtils.isNotBlank(bo.getSign()), TiktTiktGasAnalysis::getSign, bo.getSign());
        lqw.eq(StringUtils.isNotBlank(bo.getValue()), TiktTiktGasAnalysis::getValue, bo.getValue());
        lqw.eq(bo.getUnit() != null, TiktTiktGasAnalysis::getUnit, bo.getUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktGasAnalysis::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增气体分析数据
     *
     * @param bo 气体分析数据
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktGasAnalysisBo bo) {
        TiktTiktGasAnalysis add = MapstructUtils.convert(bo, TiktTiktGasAnalysis.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改气体分析数据
     *
     * @param bo 气体分析数据
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktGasAnalysisBo bo) {
        TiktTiktGasAnalysis update = MapstructUtils.convert(bo, TiktTiktGasAnalysis.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktGasAnalysis entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除气体分析数据信息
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

    @Override
    public Boolean batchAdd(List<TiktTiktGasAnalysisBo> bo) {
        List<TiktTiktGasAnalysis> convert = MapstructUtils.convert(bo, TiktTiktGasAnalysis.class);
        baseMapper.insertBatch(convert);
        return true;
    }
}
