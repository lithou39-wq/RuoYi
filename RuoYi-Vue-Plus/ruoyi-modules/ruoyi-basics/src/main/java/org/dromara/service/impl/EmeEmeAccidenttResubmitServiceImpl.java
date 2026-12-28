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
import org.dromara.domain.bo.EmeEmeAccidenttResubmitBo;
import org.dromara.domain.vo.EmeEmeAccidenttResubmitVo;
import org.dromara.domain.EmeEmeAccidenttResubmit;
import org.dromara.mapper.EmeEmeAccidenttResubmitMapper;
import org.dromara.service.IEmeEmeAccidenttResubmitService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 事故续报记录Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-28
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class EmeEmeAccidenttResubmitServiceImpl implements IEmeEmeAccidenttResubmitService {

    private final EmeEmeAccidenttResubmitMapper baseMapper;

    /**
     * 查询事故续报记录
     *
     * @param id 主键
     * @return 事故续报记录
     */
    @Override
    public EmeEmeAccidenttResubmitVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询事故续报记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 事故续报记录分页列表
     */
    @Override
    public TableDataInfo<EmeEmeAccidenttResubmitVo> queryPageList(EmeEmeAccidenttResubmitBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<EmeEmeAccidenttResubmit> lqw = buildQueryWrapper(bo);
        Page<EmeEmeAccidenttResubmitVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的事故续报记录列表
     *
     * @param bo 查询条件
     * @return 事故续报记录列表
     */
    @Override
    public List<EmeEmeAccidenttResubmitVo> queryList(EmeEmeAccidenttResubmitBo bo) {
        LambdaQueryWrapper<EmeEmeAccidenttResubmit> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<EmeEmeAccidenttResubmit> buildQueryWrapper(EmeEmeAccidenttResubmitBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<EmeEmeAccidenttResubmit> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(EmeEmeAccidenttResubmit::getId);
        lqw.eq(bo.getAccidentId() != null, EmeEmeAccidenttResubmit::getAccidentId, bo.getAccidentId());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentPic()), EmeEmeAccidenttResubmit::getAccidentPic, bo.getAccidentPic());
        lqw.eq(StringUtils.isNotBlank(bo.getAccidentLastSituation()), EmeEmeAccidenttResubmit::getAccidentLastSituation, bo.getAccidentLastSituation());
        lqw.eq(bo.getDeathToll() != null, EmeEmeAccidenttResubmit::getDeathToll, bo.getDeathToll());
        lqw.eq(bo.getSeriouslyInjuredNumber() != null, EmeEmeAccidenttResubmit::getSeriouslyInjuredNumber, bo.getSeriouslyInjuredNumber());
        lqw.eq(bo.getMinorInjuriesNumber() != null, EmeEmeAccidenttResubmit::getMinorInjuriesNumber, bo.getMinorInjuriesNumber());
        lqw.eq(bo.getMissingNumber() != null, EmeEmeAccidenttResubmit::getMissingNumber, bo.getMissingNumber());
        lqw.eq(bo.getTrappedNumber() != null, EmeEmeAccidenttResubmit::getTrappedNumber, bo.getTrappedNumber());
        lqw.eq(bo.getRadiusInfluence() != null, EmeEmeAccidenttResubmit::getRadiusInfluence, bo.getRadiusInfluence());
        lqw.eq(bo.getLossEconomic() != null, EmeEmeAccidenttResubmit::getLossEconomic, bo.getLossEconomic());
        lqw.eq(StringUtils.isNotBlank(bo.getLossDegreeDesc()), EmeEmeAccidenttResubmit::getLossDegreeDesc, bo.getLossDegreeDesc());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), EmeEmeAccidenttResubmit::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增事故续报记录
     *
     * @param bo 事故续报记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(EmeEmeAccidenttResubmitBo bo) {
        EmeEmeAccidenttResubmit add = MapstructUtils.convert(bo, EmeEmeAccidenttResubmit.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改事故续报记录
     *
     * @param bo 事故续报记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(EmeEmeAccidenttResubmitBo bo) {
        EmeEmeAccidenttResubmit update = MapstructUtils.convert(bo, EmeEmeAccidenttResubmit.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(EmeEmeAccidenttResubmit entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除事故续报记录信息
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
