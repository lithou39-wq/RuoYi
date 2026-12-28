package org.dromara.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.domain.*;
import org.dromara.mapper.*;
import org.springframework.stereotype.Service;
import org.dromara.domain.bo.TiktTiktSafeMeasureBo;
import org.dromara.domain.vo.TiktTiktSafeMeasureVo;
import org.dromara.domain.TiktTiktSafeMeasure;
import org.dromara.mapper.TiktTiktSafeMeasureMapper;
import org.dromara.service.ITiktTiktSafeMeasureService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 安全措施清单Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-21
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TiktTiktSafeMeasureServiceImpl implements ITiktTiktSafeMeasureService {

    private final TiktTiktSafeMeasureMapper baseMapper;
    private final TiktTitkFireMapper tiktTitkFireMapper;
    private final TiktTitkSpaceMapper tiktTitkSpaceMapper;
    private final TiktTitkBlindMapper tiktTitkBlindMapper;
    private final TiktTitkHighMapper tiktTitkHighMapper;
    private final TiktTitkLiftMapper tiktTitkLiftMapper;
    private final TiktTitkElectricMapper tiktTitkElectricMapper;
    private final TiktTitkGroundMapper tiktTitkGroundMapper;
    private final TiktTitkBreakerMapper tiktTitkBreakerMapper;

    /**
     * 查询安全措施清单
     *
     * @param id 主键
     * @return 安全措施清单
     */
    @Override
    public TiktTiktSafeMeasureVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询安全措施清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 安全措施清单分页列表
     */
    @Override
    public TableDataInfo<TiktTiktSafeMeasureVo> queryPageList(TiktTiktSafeMeasureBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TiktTiktSafeMeasure> lqw = buildQueryWrapper(bo);
        Page<TiktTiktSafeMeasureVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的安全措施清单列表
     *
     * @param bo 查询条件
     * @return 安全措施清单列表
     */
    @Override
    public List<TiktTiktSafeMeasureVo> queryList(TiktTiktSafeMeasureBo bo) {
        LambdaQueryWrapper<TiktTiktSafeMeasure> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TiktTiktSafeMeasure> buildQueryWrapper(TiktTiktSafeMeasureBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TiktTiktSafeMeasure> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TiktTiktSafeMeasure::getId);
        lqw.eq(bo.getTicketType() != null, TiktTiktSafeMeasure::getTicketType, bo.getTicketType());
        lqw.eq(bo.getTicketId() != null, TiktTiktSafeMeasure::getTicketId, bo.getTicketId());
        lqw.eq(bo.getSafeMeasureCode() != null, TiktTiktSafeMeasure::getSafeMeasureCode, bo.getSafeMeasureCode());
        lqw.eq(StringUtils.isNotBlank(bo.getSafeMeasureContent()), TiktTiktSafeMeasure::getSafeMeasureContent, bo.getSafeMeasureContent());
        lqw.eq(bo.getIsInvolve() != null, TiktTiktSafeMeasure::getIsInvolve, bo.getIsInvolve());
        lqw.eq(StringUtils.isNotBlank(bo.getConfirmer()), TiktTiktSafeMeasure::getConfirmer, bo.getConfirmer());
        lqw.eq(StringUtils.isNotBlank(bo.getConfirmerSign()), TiktTiktSafeMeasure::getConfirmerSign, bo.getConfirmerSign());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TiktTiktSafeMeasure::getTenantId, bo.getTenantId());
        return lqw;
    }

    /**
     * 新增安全措施清单
     *
     * @param bo 安全措施清单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TiktTiktSafeMeasureBo bo) {
        TiktTiktSafeMeasure add = MapstructUtils.convert(bo, TiktTiktSafeMeasure.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改安全措施清单
     *
     * @param bo 安全措施清单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TiktTiktSafeMeasureBo bo) {
        TiktTiktSafeMeasure update = MapstructUtils.convert(bo, TiktTiktSafeMeasure.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TiktTiktSafeMeasure entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除安全措施清单信息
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
    public Boolean batchAdd(List<TiktTiktSafeMeasureBo> bo) {
        if (bo == null || bo.isEmpty()) {
            throw new ServiceException("所有安全措施不能为空");
        }
        List<TiktTiktSafeMeasure> convert = MapstructUtils.convert(bo, TiktTiktSafeMeasure.class);
        baseMapper.insertBatch(convert);

        // 获取第一个记录的信息来更新主单状态
        TiktTiktSafeMeasureBo first = bo.get(0);
        Long ticketId = first.getTicketId();
        Long ticketType = first.getTicketType();
        if (ticketId == null || ticketType == null) {
            return true;
        }

        // 修改主单状态为：1=已签发
        Long status = 1L;
        switch (ticketType.intValue()) {
            case 1 -> {
                TiktTitkFire fire = new TiktTitkFire();
                fire.setId(ticketId);
                fire.setTicketStatus(status);
                tiktTitkFireMapper.updateById(fire);
            }
            case 2 -> {
                TiktTitkSpace space = new TiktTitkSpace();
                space.setId(ticketId);
                space.setTicketStatus(status);
                tiktTitkSpaceMapper.updateById(space);
            }
            case 3 -> {
                TiktTitkBlind blind = new TiktTitkBlind();
                blind.setId(ticketId);
                blind.setTicketStatus(status);
                tiktTitkBlindMapper.updateById(blind);
            }
            case 4 -> {
                TiktTitkHigh high = new TiktTitkHigh();
                high.setId(ticketId);
                high.setTicketStatus(status);
                tiktTitkHighMapper.updateById(high);
            }
            case 5 -> {
                TiktTitkLift lift = new TiktTitkLift();
                lift.setId(ticketId);
                lift.setTicketStatus(status);
                tiktTitkLiftMapper.updateById(lift);
            }
            case 6 -> {
                TiktTitkElectric electric = new TiktTitkElectric();
                electric.setId(ticketId);
                electric.setTicketStatus(status);
                tiktTitkElectricMapper.updateById(electric);
            }
            case 7 -> {
                TiktTitkGround ground = new TiktTitkGround();
                ground.setId(ticketId);
                ground.setTicketStatus(status);
                tiktTitkGroundMapper.updateById(ground);
            }
            case 8 -> {
                TiktTitkBreaker breaker = new TiktTitkBreaker();
                breaker.setId(ticketId);
                breaker.setTicketStatus(status);
                tiktTitkBreakerMapper.updateById(breaker);
            }
            default -> log.warn("未知的作业票类型: {}", ticketType);
        }
        return true;
    }
}
