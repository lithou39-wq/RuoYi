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
import org.dromara.domain.bo.PrevGovDangerTroubleBo;
import org.dromara.domain.vo.PrevGovDangerTroubleVo;
import org.dromara.domain.PrevGovDangerTrouble;
import org.dromara.mapper.PrevGovDangerTroubleMapper;
import org.dromara.service.IPrevGovDangerTroubleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 专项检查隐患信息Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-29
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PrevGovDangerTroubleServiceImpl implements IPrevGovDangerTroubleService {

    private final PrevGovDangerTroubleMapper baseMapper;

    /**
     * 查询专项检查隐患信息
     *
     * @param id 主键
     * @return 专项检查隐患信息
     */
    @Override
    public PrevGovDangerTroubleVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询专项检查隐患信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 专项检查隐患信息分页列表
     */
    @Override
    public TableDataInfo<PrevGovDangerTroubleVo> queryPageList(PrevGovDangerTroubleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PrevGovDangerTrouble> lqw = buildQueryWrapper(bo);
        Page<PrevGovDangerTroubleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的专项检查隐患信息列表
     *
     * @param bo 查询条件
     * @return 专项检查隐患信息列表
     */
    @Override
    public List<PrevGovDangerTroubleVo> queryList(PrevGovDangerTroubleBo bo) {
        LambdaQueryWrapper<PrevGovDangerTrouble> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PrevGovDangerTrouble> buildQueryWrapper(PrevGovDangerTroubleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PrevGovDangerTrouble> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PrevGovDangerTrouble::getId);
        lqw.eq(bo.getTroubleId() != null, PrevGovDangerTrouble::getTroubleId, bo.getTroubleId());
        lqw.like(StringUtils.isNotBlank(bo.getTroubleName()), PrevGovDangerTrouble::getTroubleName, bo.getTroubleName());
        lqw.eq(StringUtils.isNotBlank(bo.getGovTaskId()), PrevGovDangerTrouble::getGovTaskId, bo.getGovTaskId());
        lqw.like(StringUtils.isNotBlank(bo.getGovTaskName()), PrevGovDangerTrouble::getGovTaskName, bo.getGovTaskName());
        lqw.eq(StringUtils.isNotBlank(bo.getGovCheckItemId()), PrevGovDangerTrouble::getGovCheckItemId, bo.getGovCheckItemId());
        lqw.like(StringUtils.isNotBlank(bo.getGovCheckItemName()), PrevGovDangerTrouble::getGovCheckItemName, bo.getGovCheckItemName());
        lqw.eq(StringUtils.isNotBlank(bo.getGovCheckScoreId()), PrevGovDangerTrouble::getGovCheckScoreId, bo.getGovCheckScoreId());
        lqw.eq(StringUtils.isNotBlank(bo.getGovCheckScore()), PrevGovDangerTrouble::getGovCheckScore, bo.getGovCheckScore());
        lqw.eq(bo.getCheckType() != null, PrevGovDangerTrouble::getCheckType, bo.getCheckType());
        lqw.eq(bo.getCheckDate() != null, PrevGovDangerTrouble::getCheckDate, bo.getCheckDate());
        lqw.eq(bo.getCheckPay() != null, PrevGovDangerTrouble::getCheckPay, bo.getCheckPay());
        lqw.eq(StringUtils.isNotBlank(bo.getHarmType()), PrevGovDangerTrouble::getHarmType, bo.getHarmType());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), PrevGovDangerTrouble::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增专项检查隐患信息
     *
     * @param bo 专项检查隐患信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PrevGovDangerTroubleBo bo) {
        PrevGovDangerTrouble add = MapstructUtils.convert(bo, PrevGovDangerTrouble.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改专项检查隐患信息
     *
     * @param bo 专项检查隐患信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PrevGovDangerTroubleBo bo) {
        PrevGovDangerTrouble update = MapstructUtils.convert(bo, PrevGovDangerTrouble.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PrevGovDangerTrouble entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除专项检查隐患信息信息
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
